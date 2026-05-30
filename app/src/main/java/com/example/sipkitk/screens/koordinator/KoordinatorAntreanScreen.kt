package com.example.sipkitk.screens.koordinator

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
import com.example.sipkitk.components.StatusBadge
import com.example.sipkitk.dummy.DummyData
import com.example.sipkitk.dummy.PengajuanKP
import com.example.sipkitk.ui.theme.*

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun KoordinatorAntreanScreen(onDetailClick: (String) -> Unit) {
    val antrean = DummyData.antreanKoordinator
    var search by remember { mutableStateOf("") }
    val filtered = antrean.filter {
        it.namaMahasiswa.contains(search, ignoreCase = true) ||
        it.namaInstansi.contains(search, ignoreCase = true)
    }

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Antrean Seleksi", style = MaterialTheme.typography.titleLarge, fontWeight = FontWeight.Bold) },
                colors = TopAppBarDefaults.topAppBarColors(containerColor = MaterialTheme.colorScheme.surface)
            )
        },
        containerColor = MaterialTheme.colorScheme.background
    ) { padding ->
        Column(modifier = Modifier.padding(padding)) {
            OutlinedTextField(
                value = search, onValueChange = { search = it },
                placeholder = { Text("Cari mahasiswa...") },
                leadingIcon = { Icon(Icons.Filled.Search, null) },
                modifier = Modifier.fillMaxWidth().padding(16.dp),
                shape = RoundedCornerShape(12.dp), singleLine = true
            )
            LazyColumn(contentPadding = PaddingValues(horizontal = 16.dp, vertical = 4.dp)) {
                items(filtered) { p ->
                    AntreanKoordCard(p, onDetail = { onDetailClick(p.id) })
                    Spacer(Modifier.height(12.dp))
                }
                if (filtered.isEmpty()) {
                    item { Box(Modifier.fillParentMaxHeight(0.5f), contentAlignment = Alignment.Center) {
                        Text("Tidak ada data", color = Gray500)
                    }}
                }
            }
        }
    }
}

@Composable
private fun AntreanKoordCard(p: PengajuanKP, onDetail: () -> Unit) {
    Card(
        shape = RoundedCornerShape(14.dp), elevation = CardDefaults.cardElevation(0.dp),
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
        modifier = Modifier.fillMaxWidth().border(1.dp, CardBorder, RoundedCornerShape(14.dp))
    ) {
        Column(modifier = Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
            Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween, verticalAlignment = Alignment.CenterVertically) {
                Column(modifier = Modifier.weight(1f)) {
                    Text(p.namaMahasiswa, style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.SemiBold)
                    Text("NIM ${p.nim}", style = MaterialTheme.typography.bodySmall, color = Gray600)
                }
                StatusBadge(p.status)
            }
            HorizontalDivider(color = CardBorder)
            Row(horizontalArrangement = Arrangement.spacedBy(6.dp), verticalAlignment = Alignment.CenterVertically) {
                Icon(Icons.Filled.Business, null, modifier = Modifier.size(14.dp), tint = Gray600)
                Text(p.namaInstansi, style = MaterialTheme.typography.bodySmall, color = Gray600)
            }
            Button(onClick = onDetail, modifier = Modifier.fillMaxWidth(), shape = RoundedCornerShape(10.dp),
                colors = ButtonDefaults.buttonColors(containerColor = NearBlack)) {
                Text("Lihat & Assign Dosen")
            }
        }
    }
}
