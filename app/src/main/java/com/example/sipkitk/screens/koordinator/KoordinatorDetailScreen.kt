package com.example.sipkitk.screens.koordinator

import androidx.compose.foundation.border
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.sipkitk.components.*
import com.example.sipkitk.dummy.DummyData
import com.example.sipkitk.screens.mahasiswa.DetailRow
import com.example.sipkitk.screens.tendik.TendikVerifikasiScreen
import com.example.sipkitk.ui.theme.*

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun KoordinatorDetailScreen(pengajuanId: String, onBack: () -> Unit) {
    val p       = DummyData.pengajuanList.find { it.id == pengajuanId } ?: DummyData.pengajuanList[1]
    val dosenList = DummyData.dosenList
    var selectedDosen by remember { mutableStateOf<String?>(null) }
    var expandedDosen by remember { mutableStateOf(false) }
    var catatan       by remember { mutableStateOf("") }
    var showSetuju    by remember { mutableStateOf(false) }
    var showTolak     by remember { mutableStateOf(false) }

    if (showSetuju) AlertDialog(
        onDismissRequest = { showSetuju = false },
        title = { Text("Setujui Pengajuan") },
        text  = { Text("Pengajuan ${p.namaMahasiswa} akan disetujui dengan dosen: ${selectedDosen ?: "-"}") },
        confirmButton = { Button(onClick = { showSetuju = false; onBack() },
            colors = ButtonDefaults.buttonColors(containerColor = StatusApproved)) { Text("Setujui") } },
        dismissButton = { TextButton(onClick = { showSetuju = false }) { Text("Batal") } }
    )
    if (showTolak) AlertDialog(
        onDismissRequest = { showTolak = false },
        title = { Text("Tolak Pengajuan") },
        text  = { Text("Pengajuan ${p.namaMahasiswa} akan ditolak.") },
        confirmButton = { Button(onClick = { showTolak = false; onBack() },
            colors = ButtonDefaults.buttonColors(containerColor = StatusRejected)) { Text("Tolak") } },
        dismissButton = { TextButton(onClick = { showTolak = false }) { Text("Batal") } }
    )

    Scaffold(
        topBar = { KpTopBar(title = "Detail Seleksi", onBackClick = onBack) },
        containerColor = MaterialTheme.colorScheme.background
    ) { padding ->
        Column(
            modifier = Modifier.padding(padding).verticalScroll(rememberScrollState()).padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            Card(
                shape = RoundedCornerShape(16.dp), elevation = CardDefaults.cardElevation(0.dp),
                colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
                modifier = Modifier.fillMaxWidth().border(1.dp, CardBorder, RoundedCornerShape(16.dp))
            ) {
                Column(modifier = Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
                    Text(p.namaMahasiswa, style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.Bold)
                    Text("NIM ${p.nim}", style = MaterialTheme.typography.bodySmall, color = Gray600)
                    HorizontalDivider(color = CardBorder)
                    DetailRow("Instansi", p.namaInstansi)
                    DetailRow("Jenis KP", p.jenisKP)
                    DetailRow("Bidang",   p.jenisBidang)
                    DetailRow("Periode",  "${p.tanggalMulai} – ${p.tanggalSelesai}")
                    DetailRow("SKS",      "${p.sksLulus} SKS")
                    p.dosenUsulan?.let { DetailRow("Usulan Dosen", it) }
                }
            }

            SectionTitle("Berkas")
            DummyData.berkasVerifikasiList.forEach { FileItem(berkas = it, showViewButton = true) }

            // ── Assign Dosen ──────────────────────────────────────────────────
            SectionTitle("Assign Dosen Pembimbing")
            ExposedDropdownMenuBox(expanded = expandedDosen, onExpandedChange = { expandedDosen = it }) {
                OutlinedTextField(
                    value = selectedDosen ?: "Pilih dosen...",
                    onValueChange = {}, readOnly = true,
                    label = { Text("Dosen Pembimbing") },
                    trailingIcon = { ExposedDropdownMenuDefaults.TrailingIcon(expandedDosen) },
                    modifier = Modifier.fillMaxWidth().menuAnchor(),
                    shape = RoundedCornerShape(12.dp)
                )
                ExposedDropdownMenu(expanded = expandedDosen, onDismissRequest = { expandedDosen = false }) {
                    dosenList.forEach { dosen ->
                        DropdownMenuItem(
                            text = {
                                Column {
                                    Text(dosen.nama, style = MaterialTheme.typography.bodyMedium)
                                    Text("Kuota: ${dosen.kuota} | ${dosen.bidangKeahlian}", style = MaterialTheme.typography.bodySmall, color = Gray600)
                                }
                            },
                            onClick = { selectedDosen = dosen.nama; expandedDosen = false }
                        )
                    }
                }
            }
            OutlinedTextField(
                value = catatan, onValueChange = { catatan = it },
                placeholder = { Text("Catatan untuk mahasiswa (opsional)...") },
                modifier = Modifier.fillMaxWidth().height(100.dp),
                shape = RoundedCornerShape(12.dp)
            )

            Row(horizontalArrangement = Arrangement.spacedBy(12.dp)) {
                OutlinedButton(
                    onClick = { showTolak = true }, modifier = Modifier.weight(1f).height(52.dp),
                    shape = RoundedCornerShape(12.dp),
                    colors = ButtonDefaults.outlinedButtonColors(contentColor = StatusRejected),
                    border = ButtonDefaults.outlinedButtonBorder.copy(brush = androidx.compose.ui.graphics.SolidColor(StatusRejected))
                ) { Text("TOLAK", fontWeight = FontWeight.Bold) }
                Button(
                    onClick = { showSetuju = true }, modifier = Modifier.weight(1f).height(52.dp),
                    shape = RoundedCornerShape(12.dp),
                    colors = ButtonDefaults.buttonColors(containerColor = NearBlack)
                ) { Text("SETUJU", fontWeight = FontWeight.Bold, letterSpacing = 1.sp) }
            }
        }
    }
}
