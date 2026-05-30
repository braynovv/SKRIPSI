package com.example.sipkitk.screens.admin

import androidx.compose.foundation.border
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.example.sipkitk.components.StatusBadgeText
import com.example.sipkitk.dummy.DummyData
import com.example.sipkitk.dummy.UserAkun
import com.example.sipkitk.ui.theme.*

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun AdminListAkunScreen(onTambah: () -> Unit, onEdit: (String) -> Unit) {
    var search      by remember { mutableStateOf("") }
    var selectedTab by remember { mutableIntStateOf(0) }
    val tabs        = listOf("Semua", "Mahasiswa", "Tendik / Koord.")
    val allAkun     = DummyData.userAkunList

    val filtered = allAkun.filter { akun ->
        val roleMatch = when (selectedTab) {
            1    -> akun.role == "Mahasiswa"
            2    -> akun.role != "Mahasiswa"
            else -> true
        }
        roleMatch && (akun.nama.contains(search, ignoreCase = true) || akun.email.contains(search, ignoreCase = true))
    }

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Kelola Akun", style = MaterialTheme.typography.titleLarge, fontWeight = FontWeight.Bold) },
                colors = TopAppBarDefaults.topAppBarColors(containerColor = MaterialTheme.colorScheme.surface)
            )
        },
        floatingActionButton = {
            FloatingActionButton(onClick = onTambah, containerColor = NearBlack) {
                Icon(Icons.Filled.Add, "Tambah Akun", tint = androidx.compose.ui.graphics.Color.White)
            }
        },
        containerColor = MaterialTheme.colorScheme.background
    ) { padding ->
        Column(modifier = Modifier.padding(padding)) {
            OutlinedTextField(
                value = search, onValueChange = { search = it },
                placeholder = { Text("Cari nama atau email...") },
                leadingIcon = { Icon(Icons.Filled.Search, null) },
                modifier = Modifier.fillMaxWidth().padding(16.dp),
                shape = RoundedCornerShape(12.dp), singleLine = true
            )
            TabRow(selectedTabIndex = selectedTab, containerColor = MaterialTheme.colorScheme.surface) {
                tabs.forEachIndexed { i, t ->
                    Tab(selected = selectedTab == i, onClick = { selectedTab = i },
                        text = { Text(t, style = MaterialTheme.typography.labelMedium) })
                }
            }
            LazyColumn(contentPadding = PaddingValues(16.dp), verticalArrangement = Arrangement.spacedBy(10.dp)) {
                items(filtered) { akun -> AkunCard(akun, onEdit = { onEdit(akun.id) }) }
            }
        }
    }
}

@Composable
private fun AkunCard(akun: UserAkun, onEdit: () -> Unit) {
    Card(
        shape = RoundedCornerShape(12.dp), elevation = CardDefaults.cardElevation(0.dp),
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
        modifier = Modifier.fillMaxWidth().border(1.dp, CardBorder, RoundedCornerShape(12.dp))
    ) {
        Row(modifier = Modifier.padding(14.dp), verticalAlignment = Alignment.CenterVertically) {
            Column(modifier = Modifier.weight(1f)) {
                Text(akun.nama, style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.SemiBold)
                Text(akun.email, style = MaterialTheme.typography.bodySmall, color = Gray600)
                Text(akun.nim ?: akun.nip ?: "-", style = MaterialTheme.typography.bodySmall, color = Gray500)
            }
            Column(horizontalAlignment = Alignment.End) {
                StatusBadgeText(akun.role, textColor = NearBlack, bgColor = Gray200)
                Spacer(Modifier.height(6.dp))
                IconButton(onClick = onEdit, modifier = Modifier.size(32.dp)) {
                    Icon(Icons.Filled.Edit, "Edit", tint = Gray600, modifier = Modifier.size(18.dp))
                }
            }
        }
    }
}
