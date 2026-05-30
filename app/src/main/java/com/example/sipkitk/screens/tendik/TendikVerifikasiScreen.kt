package com.example.sipkitk.screens.tendik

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
import com.example.sipkitk.ui.theme.*

@Composable
fun TendikVerifikasiScreen(
    pengajuanId: String,
    onBack: () -> Unit
) {
    val p       = DummyData.pengajuanList.find { it.id == pengajuanId } ?: DummyData.pengajuanList.first()
    var catatan by remember { mutableStateOf("") }
    var showDialogSetuju by remember { mutableStateOf(false) }
    var showDialogTolak  by remember { mutableStateOf(false) }

    if (showDialogSetuju) {
        AlertDialog(
            onDismissRequest = { showDialogSetuju = false },
            title = { Text("Konfirmasi Setuju") },
            text  = { Text("Berkas ${p.namaMahasiswa} akan disetujui dan diteruskan ke Koordinator KP.") },
            confirmButton = {
                Button(onClick = { showDialogSetuju = false; onBack() },
                    colors = ButtonDefaults.buttonColors(containerColor = StatusApproved)) { Text("Setujui") }
            },
            dismissButton = { TextButton(onClick = { showDialogSetuju = false }) { Text("Batal") } }
        )
    }
    if (showDialogTolak) {
        AlertDialog(
            onDismissRequest = { showDialogTolak = false },
            title = { Text("Konfirmasi Tolak") },
            text  = { Text("Pengajuan ${p.namaMahasiswa} akan ditolak. Pastikan catatan sudah diisi.") },
            confirmButton = {
                Button(onClick = { showDialogTolak = false; onBack() },
                    colors = ButtonDefaults.buttonColors(containerColor = StatusRejected)) { Text("Tolak") }
            },
            dismissButton = { TextButton(onClick = { showDialogTolak = false }) { Text("Batal") } }
        )
    }

    Scaffold(
        topBar = { KpTopBar(title = "Verifikasi Berkas", onBackClick = onBack) },
        containerColor = MaterialTheme.colorScheme.background
    ) { padding ->
        Column(
            modifier = Modifier.padding(padding).verticalScroll(rememberScrollState()).padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            // ── Info Mahasiswa ─────────────────────────────────────────────────
            Card(
                shape = RoundedCornerShape(16.dp), elevation = CardDefaults.cardElevation(0.dp),
                colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
                modifier = Modifier.fillMaxWidth().border(1.dp, CardBorder, RoundedCornerShape(16.dp))
            ) {
                Column(modifier = Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
                    Text(p.namaMahasiswa, style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.Bold)
                    Text("NIM ${p.nim}", style = MaterialTheme.typography.bodySmall, color = Gray600)
                    HorizontalDivider(color = CardBorder)
                    DetailRow("Instansi",   p.namaInstansi)
                    DetailRow("Jenis KP",   p.jenisKP)
                    DetailRow("Bidang",     p.jenisBidang)
                    DetailRow("Periode",    "${p.tanggalMulai} – ${p.tanggalSelesai}")
                    DetailRow("SKS Lulus",  "${p.sksLulus} SKS")
                }
            }

            // ── Berkas ────────────────────────────────────────────────────────
            SectionTitle("Berkas Pengajuan")
            DummyData.berkasVerifikasiList.forEach { berkas ->
                FileItem(berkas = berkas, showViewButton = true)
            }

            // ── Catatan ───────────────────────────────────────────────────────
            SectionTitle("Catatan (Opsional)")
            OutlinedTextField(
                value = catatan,
                onValueChange = { catatan = it },
                placeholder = { Text("Tuliskan catatan untuk mahasiswa...") },
                modifier = Modifier.fillMaxWidth().height(120.dp),
                shape = RoundedCornerShape(12.dp)
            )

            Spacer(Modifier.height(8.dp))
            Row(horizontalArrangement = Arrangement.spacedBy(12.dp)) {
                OutlinedButton(
                    onClick = { showDialogTolak = true },
                    modifier = Modifier.weight(1f).height(52.dp),
                    shape = RoundedCornerShape(12.dp),
                    colors = ButtonDefaults.outlinedButtonColors(contentColor = StatusRejected),
                    border = ButtonDefaults.outlinedButtonBorder.copy(
                        brush = androidx.compose.ui.graphics.SolidColor(StatusRejected)
                    )
                ) { Text("TOLAK", fontWeight = FontWeight.Bold) }

                Button(
                    onClick = { showDialogSetuju = true },
                    modifier = Modifier.weight(1f).height(52.dp),
                    shape = RoundedCornerShape(12.dp),
                    colors = ButtonDefaults.buttonColors(containerColor = NearBlack)
                ) { Text("SETUJU", fontWeight = FontWeight.Bold, letterSpacing = 1.sp) }
            }
        }
    }
}
