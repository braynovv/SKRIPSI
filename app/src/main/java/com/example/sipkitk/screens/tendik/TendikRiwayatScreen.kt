package com.example.sipkitk.screens.tendik

import androidx.compose.foundation.border
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.example.sipkitk.components.StatusBadge
import com.example.sipkitk.dummy.DummyData
import com.example.sipkitk.dummy.RiwayatItem
import com.example.sipkitk.dummy.StatusPengajuan
import com.example.sipkitk.ui.theme.*

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun TendikRiwayatScreen() {
    var selectedTab by remember { mutableIntStateOf(0) }
    val tabs   = listOf("Disetujui", "Ditolak / Revisi")
    val riwayat = DummyData.riwayatTendikList

    val disetujui = riwayat.filter { it.status == StatusPengajuan.LOLOS_VERIFIKASI }
    val ditolak   = riwayat.filter { it.status == StatusPengajuan.DITOLAK_TENDIK || it.status == StatusPengajuan.REVISI }

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Riwayat", style = MaterialTheme.typography.titleLarge, fontWeight = FontWeight.Bold) },
                colors = TopAppBarDefaults.topAppBarColors(containerColor = MaterialTheme.colorScheme.surface)
            )
        },
        containerColor = MaterialTheme.colorScheme.background
    ) { padding ->
        Column(modifier = Modifier.padding(padding)) {
            TabRow(selectedTabIndex = selectedTab, containerColor = MaterialTheme.colorScheme.surface) {
                tabs.forEachIndexed { i, title ->
                    Tab(
                        selected = selectedTab == i,
                        onClick  = { selectedTab = i },
                        text     = { Text(title, style = MaterialTheme.typography.labelMedium) }
                    )
                }
            }
            val list = if (selectedTab == 0) disetujui else ditolak
            LazyColumn(contentPadding = PaddingValues(16.dp), verticalArrangement = Arrangement.spacedBy(12.dp)) {
                items(list) { item -> RiwayatCard(item) }
            }
        }
    }
}

@Composable
private fun RiwayatCard(item: RiwayatItem) {
    Card(
        shape = RoundedCornerShape(14.dp),
        elevation = CardDefaults.cardElevation(0.dp),
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
        modifier = Modifier.fillMaxWidth().border(1.dp, CardBorder, RoundedCornerShape(14.dp))
    ) {
        Column(modifier = Modifier.padding(14.dp), verticalArrangement = Arrangement.spacedBy(6.dp)) {
            Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
                Text(item.namaMahasiswa, style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.SemiBold)
                StatusBadge(item.status)
            }
            Text("NIM ${item.nim} · ${item.instansi}", style = MaterialTheme.typography.bodySmall, color = Gray600)
            Text(item.tanggal, style = MaterialTheme.typography.bodySmall, color = Gray500)
        }
    }
}
