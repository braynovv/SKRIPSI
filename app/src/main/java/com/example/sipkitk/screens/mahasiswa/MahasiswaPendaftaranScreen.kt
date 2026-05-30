package com.example.sipkitk.screens.mahasiswa

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material.icons.outlined.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.sipkitk.components.KpTopBar
import com.example.sipkitk.dummy.DummyData
import com.example.sipkitk.ui.theme.*
import java.text.SimpleDateFormat
import java.util.*

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun MahasiswaPendaftaranScreen(onLanjut: () -> Unit) {

    // ── Form State ────────────────────────────────────────────────────────────
    var jenisKP      by remember { mutableStateOf("KP Reguler") }
    var namaInstansi by remember { mutableStateOf("") }
    var alamat       by remember { mutableStateOf("") }
    var bidang       by remember { mutableStateOf("") }
    var tanggalMulai by remember { mutableStateOf("") }
    var tanggalAkhir by remember { mutableStateOf("") }
    var sksDitempuh  by remember { mutableStateOf("") }
    var dosenUsulan  by remember { mutableStateOf("") }

    val jenisOptions = listOf("KP Reguler", "KP Konversi")
    var expandedJenis by remember { mutableStateOf(false) }

    // ── Date Picker State ─────────────────────────────────────────────────────
    var showDatePickerMulai  by remember { mutableStateOf(false) }
    var showDatePickerAkhir  by remember { mutableStateOf(false) }
    val datePickerStateMulai = rememberDatePickerState()
    val datePickerStateAkhir = rememberDatePickerState()
    val sdf = remember { SimpleDateFormat("dd/MM/yyyy", Locale.getDefault()) }

    // Helper: millis → formatted string
    fun Long?.toDateStr() = if (this != null) sdf.format(Date(this)) else ""

    // ── Upload State ──────────────────────────────────────────────────────────
    val berkasList   = DummyData.berkasUploadList
    val uploadedState = remember { mutableStateListOf(false, false, false) }

    // ── Date Picker Dialogs ───────────────────────────────────────────────────
    if (showDatePickerMulai) {
        DatePickerDialog(
            onDismissRequest = { showDatePickerMulai = false },
            confirmButton = {
                TextButton(onClick = {
                    tanggalMulai = datePickerStateMulai.selectedDateMillis.toDateStr()
                    showDatePickerMulai = false
                }) { Text("Pilih") }
            },
            dismissButton = {
                TextButton(onClick = { showDatePickerMulai = false }) { Text("Batal") }
            }
        ) {
            DatePicker(
                state = datePickerStateMulai,
                title = { Text("Tanggal Mulai KP", modifier = Modifier.padding(start = 24.dp, top = 24.dp)) },
                headline = null,
                showModeToggle = false
            )
        }
    }

    if (showDatePickerAkhir) {
        DatePickerDialog(
            onDismissRequest = { showDatePickerAkhir = false },
            confirmButton = {
                TextButton(onClick = {
                    tanggalAkhir = datePickerStateAkhir.selectedDateMillis.toDateStr()
                    showDatePickerAkhir = false
                }) { Text("Pilih") }
            },
            dismissButton = {
                TextButton(onClick = { showDatePickerAkhir = false }) { Text("Batal") }
            }
        ) {
            DatePicker(
                state = datePickerStateAkhir,
                title = { Text("Tanggal Selesai KP", modifier = Modifier.padding(start = 24.dp, top = 24.dp)) },
                headline = null,
                showModeToggle = false
            )
        }
    }

    // ── UI ────────────────────────────────────────────────────────────────────
    Scaffold(
        topBar = { KpTopBar(title = "Pendaftaran KP") },
        containerColor = MaterialTheme.colorScheme.background
    ) { padding ->
        Column(
            modifier = Modifier
                .padding(padding)
                .verticalScroll(rememberScrollState())
                .padding(horizontal = 16.dp, vertical = 20.dp),
            verticalArrangement = Arrangement.spacedBy(20.dp)
        ) {

            // ─────────────────────────────────────────────────────────────────
            // SECTION 1 — Data Instansi
            // ─────────────────────────────────────────────────────────────────
            SectionHeader(icon = Icons.Outlined.Business, title = "Data Instansi")

            // Jenis KP dropdown
            ExposedDropdownMenuBox(
                expanded = expandedJenis,
                onExpandedChange = { expandedJenis = it }
            ) {
                OutlinedTextField(
                    value = jenisKP,
                    onValueChange = {},
                    readOnly = true,
                    label = { Text("Jenis KP") },
                    trailingIcon = { ExposedDropdownMenuDefaults.TrailingIcon(expandedJenis) },
                    modifier = Modifier.fillMaxWidth().menuAnchor(),
                    shape = RoundedCornerShape(12.dp)
                )
                ExposedDropdownMenu(expanded = expandedJenis, onDismissRequest = { expandedJenis = false }) {
                    jenisOptions.forEach { opt ->
                        DropdownMenuItem(text = { Text(opt) }, onClick = { jenisKP = opt; expandedJenis = false })
                    }
                }
            }

            LabeledField("Nama Instansi / Perusahaan", namaInstansi, "Contoh: PT. Teknologi Indonesia") { namaInstansi = it }
            LabeledField("Alamat Instansi", alamat, "Jalan, Kota, Provinsi") { alamat = it }
            LabeledField("Bidang Kerja Praktik", bidang, "Contoh: IT, Migas, Elektro, Sipil") { bidang = it }

            // ─────────────────────────────────────────────────────────────────
            // SECTION 2 — Periode & SKS
            // ─────────────────────────────────────────────────────────────────
            SectionHeader(icon = Icons.Outlined.CalendarMonth, title = "Periode & Syarat")

            // Tanggal Mulai — calendar picker
            OutlinedTextField(
                value = tanggalMulai,
                onValueChange = {},
                readOnly = true,
                label = { Text("Tanggal Mulai") },
                placeholder = { Text("Pilih tanggal", color = Gray400) },
                trailingIcon = {
                    IconButton(onClick = { showDatePickerMulai = true }) {
                        Icon(Icons.Outlined.CalendarToday, contentDescription = "Pilih tanggal mulai", tint = Gray600)
                    }
                },
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(12.dp)
            )

            // Tanggal Selesai — calendar picker
            OutlinedTextField(
                value = tanggalAkhir,
                onValueChange = {},
                readOnly = true,
                label = { Text("Tanggal Selesai") },
                placeholder = { Text("Pilih tanggal", color = Gray400) },
                trailingIcon = {
                    IconButton(onClick = { showDatePickerAkhir = true }) {
                        Icon(Icons.Outlined.CalendarToday, contentDescription = "Pilih tanggal selesai", tint = Gray600)
                    }
                },
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(12.dp)
            )

            LabeledField("SKS Lulus", sksDitempuh, "Minimal 21 SKS (angka saja)") { sksDitempuh = it }
            LabeledField("Usulan Dosen Pembimbing (Opsional)", dosenUsulan, "Nama dosen pembimbing") { dosenUsulan = it }

            // ─────────────────────────────────────────────────────────────────
            // SECTION 3 — Upload Berkas
            // ─────────────────────────────────────────────────────────────────
            SectionHeader(icon = Icons.Outlined.UploadFile, title = "Upload Berkas Persyaratan")

            Text(
                text = "Pastikan semua berkas dalam format PDF dan ukuran maks. 2MB per file.",
                style = MaterialTheme.typography.bodySmall,
                color = Gray500,
                modifier = Modifier.padding(bottom = 4.dp)
            )

            berkasList.forEachIndexed { index, berkas ->
                Card(
                    shape = RoundedCornerShape(16.dp),
                    colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
                    elevation = CardDefaults.cardElevation(0.dp),
                    modifier = Modifier.fillMaxWidth().border(1.dp, CardBorder, RoundedCornerShape(16.dp))
                ) {
                    Column(modifier = Modifier.padding(16.dp)) {
                        // Header berkas
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.SpaceBetween,
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Column(modifier = Modifier.weight(1f)) {
                                Text(
                                    berkas.nama,
                                    style = MaterialTheme.typography.titleSmall,
                                    fontWeight = FontWeight.SemiBold
                                )
                                Text(
                                    "Format: ${berkas.format} · Maks. ${berkas.ukuran}",
                                    style = MaterialTheme.typography.bodySmall,
                                    color = Gray500
                                )
                            }
                            Icon(
                                imageVector = when (index) {
                                    0    -> Icons.Outlined.Description
                                    1    -> Icons.Outlined.School
                                    else -> Icons.Outlined.Folder
                                },
                                contentDescription = null,
                                tint = Gray400,
                                modifier = Modifier.size(22.dp)
                            )
                        }

                        Spacer(Modifier.height(12.dp))

                        if (uploadedState.getOrElse(index) { false }) {
                            // File sudah dipilih — tampilkan status hijau
                            Row(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .clip(RoundedCornerShape(8.dp))
                                    .background(StatusApprovedContainer)
                                    .padding(horizontal = 12.dp, vertical = 10.dp),
                                verticalAlignment = Alignment.CenterVertically,
                                horizontalArrangement = Arrangement.spacedBy(8.dp)
                            ) {
                                Icon(Icons.Filled.CheckCircle, null, tint = StatusApproved, modifier = Modifier.size(18.dp))
                                Text("File dipilih", style = MaterialTheme.typography.bodySmall, color = StatusApproved, modifier = Modifier.weight(1f))
                                TextButton(
                                    onClick = { uploadedState[index] = false },
                                    contentPadding = PaddingValues(0.dp)
                                ) {
                                    Text("Hapus", style = MaterialTheme.typography.labelSmall, color = StatusRejected)
                                }
                            }
                        } else {
                            // Drop zone
                            Box(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .clip(RoundedCornerShape(10.dp))
                                    .background(Gray100)
                                    .border(1.dp, Gray300, RoundedCornerShape(10.dp))
                                    .padding(vertical = 24.dp),
                                contentAlignment = Alignment.Center
                            ) {
                                Column(
                                    horizontalAlignment = Alignment.CenterHorizontally,
                                    verticalArrangement = Arrangement.spacedBy(6.dp)
                                ) {
                                    Icon(Icons.Outlined.CloudUpload, null, tint = Gray400, modifier = Modifier.size(28.dp))
                                    Text("Belum ada file dipilih", style = MaterialTheme.typography.bodySmall, color = Gray500)
                                }
                            }
                        }

                        Spacer(Modifier.height(10.dp))
                        OutlinedButton(
                            onClick = {
                                if (index < uploadedState.size) uploadedState[index] = !uploadedState[index]
                                else uploadedState.add(true)
                            },
                            modifier = Modifier.fillMaxWidth(),
                            shape = RoundedCornerShape(10.dp)
                        ) {
                            Icon(
                                if (uploadedState.getOrElse(index) { false }) Icons.Filled.Refresh else Icons.Filled.Upload,
                                null,
                                modifier = Modifier.size(16.dp)
                            )
                            Spacer(Modifier.width(6.dp))
                            Text(if (uploadedState.getOrElse(index) { false }) "Ganti File" else "Pilih File")
                        }
                    }
                }
            }

            // ─────────────────────────────────────────────────────────────────
            // SUBMIT BUTTON
            // ─────────────────────────────────────────────────────────────────
            Spacer(Modifier.height(8.dp))
            Button(
                onClick = onLanjut,
                modifier = Modifier.fillMaxWidth().height(54.dp),
                shape = RoundedCornerShape(12.dp),
                colors = ButtonDefaults.buttonColors(containerColor = NearBlack)
            ) {
                Icon(Icons.Filled.Send, null, modifier = Modifier.size(18.dp), tint = Color.White)
                Spacer(Modifier.width(8.dp))
                Text("KIRIM PENDAFTARAN", fontWeight = FontWeight.Bold, letterSpacing = 1.sp)
            }

            Spacer(Modifier.height(8.dp))
        }
    }
}

// ─────────────────────────────────────────────────────────────────────────────
// Reusable sub-composables (private)
// ─────────────────────────────────────────────────────────────────────────────

@Composable
private fun SectionHeader(
    icon: androidx.compose.ui.graphics.vector.ImageVector,
    title: String
) {
    Row(
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.spacedBy(8.dp),
        modifier = Modifier.padding(top = 4.dp)
    ) {
        Icon(icon, contentDescription = null, modifier = Modifier.size(18.dp), tint = NearBlack)
        Text(title, style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.Bold, color = NearBlack)
    }
    HorizontalDivider(color = CardBorder)
}

@Composable
private fun LabeledField(
    label: String,
    value: String,
    placeholder: String,
    onValueChange: (String) -> Unit
) {
    OutlinedTextField(
        value = value,
        onValueChange = onValueChange,
        label = { Text(label) },
        placeholder = { Text(placeholder, color = Gray400) },
        singleLine = true,
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(12.dp)
    )
}
