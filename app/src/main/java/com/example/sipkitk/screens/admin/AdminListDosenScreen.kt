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
import com.example.sipkitk.dummy.DummyData
import com.example.sipkitk.dummy.Dosen
import com.example.sipkitk.ui.theme.*

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun AdminListDosenScreen(onEdit: (String) -> Unit) {
    val dosenList = DummyData.dosenList
    var search by remember { mutableStateOf("") }
    val filtered = dosenList.filter {
        it.nama.contains(search, ignoreCase = true) || it.bidangKeahlian.contains(search, ignoreCase = true)
    }

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Kelola Dosen", style = MaterialTheme.typography.titleLarge, fontWeight = FontWeight.Bold) },
                colors = TopAppBarDefaults.topAppBarColors(containerColor = MaterialTheme.colorScheme.surface)
            )
        },
        floatingActionButton = {
            FloatingActionButton(onClick = {}, containerColor = NearBlack) {
                Icon(Icons.Filled.Add, "Tambah Dosen", tint = androidx.compose.ui.graphics.Color.White)
            }
        },
        containerColor = MaterialTheme.colorScheme.background
    ) { padding ->
        Column(modifier = Modifier.padding(padding)) {
            OutlinedTextField(
                value = search, onValueChange = { search = it },
                placeholder = { Text("Cari nama atau bidang keahlian...") },
                leadingIcon = { Icon(Icons.Filled.Search, null) },
                modifier = Modifier.fillMaxWidth().padding(16.dp),
                shape = RoundedCornerShape(12.dp), singleLine = true
            )
            LazyColumn(contentPadding = PaddingValues(horizontal = 16.dp), verticalArrangement = Arrangement.spacedBy(10.dp)) {
                items(filtered) { dosen -> DosenCard(dosen, onEdit = { onEdit(dosen.id) }) }
            }
        }
    }
}

@Composable
private fun DosenCard(dosen: Dosen, onEdit: () -> Unit) {
    Card(
        shape = RoundedCornerShape(12.dp), elevation = CardDefaults.cardElevation(0.dp),
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
        modifier = Modifier.fillMaxWidth().border(1.dp, CardBorder, RoundedCornerShape(12.dp))
    ) {
        Row(modifier = Modifier.padding(14.dp), verticalAlignment = Alignment.CenterVertically) {
            Column(modifier = Modifier.weight(1f), verticalArrangement = Arrangement.spacedBy(3.dp)) {
                Text(dosen.nama, style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.SemiBold)
                Text(dosen.nip, style = MaterialTheme.typography.bodySmall, color = Gray600)
                Text(dosen.bidangKeahlian, style = MaterialTheme.typography.bodySmall, color = Gray500)
                Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(4.dp)) {
                    Icon(Icons.Filled.Group, null, modifier = Modifier.size(12.dp), tint = Gray500)
                    Text("Kuota: ${dosen.kuota}", style = MaterialTheme.typography.labelSmall, color = Gray500)
                }
            }
            IconButton(onClick = onEdit) {
                Icon(Icons.Filled.Edit, "Edit", tint = Gray600)
            }
        }
    }
}
