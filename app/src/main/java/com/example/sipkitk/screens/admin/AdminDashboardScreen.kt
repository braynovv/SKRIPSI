package com.example.sipkitk.screens.admin

import androidx.compose.foundation.border
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.example.sipkitk.components.*
import com.example.sipkitk.dummy.DummyData
import com.example.sipkitk.ui.theme.*

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun AdminDashboardScreen() {
    val totalAkun  = DummyData.userAkunList.size
    val mahasiswa  = DummyData.userAkunList.count { it.role == "Mahasiswa" }
    val tenaga     = DummyData.userAkunList.count { it.role != "Mahasiswa" }
    val totalDosen = DummyData.dosenList.size

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Dashboard Admin", style = MaterialTheme.typography.titleLarge, fontWeight = FontWeight.Bold) },
                colors = TopAppBarDefaults.topAppBarColors(containerColor = MaterialTheme.colorScheme.surface)
            )
        },
        containerColor = MaterialTheme.colorScheme.background
    ) { padding ->
        Column(
            modifier = Modifier.padding(padding).verticalScroll(rememberScrollState()).padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            // ── Stats ─────────────────────────────────────────────────────────
            Card(
                shape = RoundedCornerShape(16.dp),
                colors = CardDefaults.cardColors(containerColor = NearBlack),
                elevation = CardDefaults.cardElevation(0.dp)
            ) {
                Column(modifier = Modifier.padding(20.dp)) {
                    Text("Ringkasan Sistem", style = MaterialTheme.typography.titleMedium, color = Gray300, fontWeight = FontWeight.Medium)
                    Spacer(Modifier.height(16.dp))
                    Row(horizontalArrangement = Arrangement.SpaceBetween, modifier = Modifier.fillMaxWidth()) {
                        StatItem("Total Akun",    "$totalAkun",  Color.White)
                        StatItem("Mahasiswa",     "$mahasiswa",  Color.White)
                        StatItem("Tenaga Kep.",   "$tenaga",     Color.White)
                        StatItem("Dosen",         "$totalDosen", Color.White)
                    }
                }
            }

            SectionTitle("Aksi Cepat")
            MenuGrid(
                items = listOf(
                    MenuGridItem(Icons.Filled.PersonAdd,  "Tambah Akun"),
                    MenuGridItem(Icons.Filled.Group,      "Kelola Akun"),
                    MenuGridItem(Icons.Filled.School,     "Kelola Dosen"),
                    MenuGridItem(Icons.Filled.Analytics,  "Laporan"),
                )
            )

            // ── Recent ────────────────────────────────────────────────────────
            SectionTitle("Akun Terbaru")
            DummyData.userAkunList.take(3).forEach { akun ->
                Card(
                    shape = RoundedCornerShape(12.dp), elevation = CardDefaults.cardElevation(0.dp),
                    colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
                    modifier = Modifier.fillMaxWidth().border(1.dp, CardBorder, RoundedCornerShape(12.dp))
                ) {
                    Row(modifier = Modifier.padding(14.dp), verticalAlignment = Alignment.CenterVertically) {
                        Column(modifier = Modifier.weight(1f)) {
                            Text(akun.nama, style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.SemiBold)
                            Text(akun.email, style = MaterialTheme.typography.bodySmall, color = Gray600)
                        }
                        StatusBadgeText(text = akun.role, textColor = NearBlack, bgColor = Gray200)
                    }
                }
            }
        }
    }
}

@Composable
private fun StatItem(label: String, value: String, color: androidx.compose.ui.graphics.Color) {
    Column(horizontalAlignment = Alignment.CenterHorizontally) {
        Text(value, style = MaterialTheme.typography.headlineMedium, fontWeight = FontWeight.Bold, color = color)
        Text(label, style = MaterialTheme.typography.labelSmall, color = Gray400)
    }
}
