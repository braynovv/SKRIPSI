package com.example.sipkitk.screens.mahasiswa

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material.icons.outlined.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.sipkitk.components.KpTopBar
import com.example.sipkitk.dummy.DummyData
import com.example.sipkitk.dummy.StatusPengajuan
import com.example.sipkitk.ui.theme.*

@Composable
fun MahasiswaDetailPengajuanScreen(
    onBack: () -> Unit,
    onAjukanUlang: () -> Unit     // navigates to mhs_pendaftaran (merged form+upload)
) {
    val p = DummyData.myPengajuan

    Scaffold(
        topBar = { KpTopBar(title = "Detail Pengajuan", onBackClick = onBack) },
        containerColor = MaterialTheme.colorScheme.background
    ) { padding ->
        Column(
            modifier = Modifier
                .padding(padding)
                .verticalScroll(rememberScrollState())
                .padding(horizontal = 16.dp, vertical = 20.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            when (p.status) {

                // ──────────────────────────────────────────────────────────────
                // 4a — DITERIMA / LOLOS VERIFIKASI
                // ──────────────────────────────────────────────────────────────
                StatusPengajuan.DISETUJUI,
                StatusPengajuan.LOLOS_VERIFIKASI -> {
                    val isSetuju = p.status == StatusPengajuan.DISETUJUI

                    // Status card — centered
                    Card(
                        modifier = Modifier
                            .fillMaxWidth()
                            .border(1.dp, CardBorder, RoundedCornerShape(16.dp)),
                        shape = RoundedCornerShape(16.dp),
                        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
                        elevation = CardDefaults.cardElevation(0.dp)
                    ) {
                        Column(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(24.dp),
                            horizontalAlignment = Alignment.CenterHorizontally,
                            verticalArrangement = Arrangement.spacedBy(10.dp)
                        ) {
                            Box(
                                modifier = Modifier
                                    .size(64.dp)
                                    .clip(CircleShape)
                                    .background(NearBlack),
                                contentAlignment = Alignment.Center
                            ) {
                                Icon(
                                    Icons.Filled.Check,
                                    contentDescription = null,
                                    tint = Color.White,
                                    modifier = Modifier.size(36.dp)
                                )
                            }
                            Text(
                                text = if (isSetuju) "Diterima / Lolos Verifikasi"
                                       else "Lolos Verifikasi Tendik",
                                style = MaterialTheme.typography.titleLarge,
                                fontWeight = FontWeight.Bold,
                                color = NearBlack
                            )
                            Text(
                                text = if (isSetuju)
                                    "Pengajuan Kerja Praktik Anda telah disetujui."
                                else
                                    "Berkas Anda lolos verifikasi dan diteruskan ke Koordinator KP.",
                                style = MaterialTheme.typography.bodySmall,
                                color = Gray500
                            )
                        }
                    }

                    // Pesan selamat
                    Card(
                        modifier = Modifier
                            .fillMaxWidth()
                            .border(1.dp, CardBorder, RoundedCornerShape(12.dp)),
                        shape = RoundedCornerShape(12.dp),
                        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
                        elevation = CardDefaults.cardElevation(0.dp)
                    ) {
                        Text(
                            text = if (isSetuju)
                                "Selamat! Pengajuan Kerja Praktik Anda telah disetujui oleh Koordinator KP. " +
                                "Silakan melanjutkan ke tahap berikutnya untuk administrasi."
                            else
                                "Berkas Anda telah lolos verifikasi oleh Tendik. " +
                                "Pengajuan Anda akan segera diproses oleh Koordinator KP.",
                            style = MaterialTheme.typography.bodyMedium,
                            modifier = Modifier.padding(16.dp),
                            color = Gray700,
                            lineHeight = 22.sp
                        )
                    }

                    // Info section label
                    Text(
                        "INFORMASI PENGAJUAN",
                        style = MaterialTheme.typography.labelSmall,
                        color = Gray500,
                        letterSpacing = 1.5.sp,
                        fontWeight = FontWeight.Medium
                    )

                    // Info rows dengan icon di kanan
                    Card(
                        modifier = Modifier
                            .fillMaxWidth()
                            .border(1.dp, CardBorder, RoundedCornerShape(12.dp)),
                        shape = RoundedCornerShape(12.dp),
                        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
                        elevation = CardDefaults.cardElevation(0.dp)
                    ) {
                        Column {
                            InfoRowWithIcon("Instansi", p.namaInstansi,   Icons.Outlined.Apartment)
                            HorizontalDivider(color = CardBorder, modifier = Modifier.padding(horizontal = 16.dp))
                            InfoRowWithIcon(
                                "Jenis KP",
                                p.jenisKP.replace("KP ", ""),
                                Icons.Outlined.School
                            )
                            HorizontalDivider(color = CardBorder, modifier = Modifier.padding(horizontal = 16.dp))
                            InfoRowWithIcon(
                                "Periode",
                                "${p.tanggalMulai} - ${p.tanggalSelesai}",
                                Icons.Outlined.CalendarMonth
                            )
                            if (p.dosenPembimbing != null) {
                                HorizontalDivider(color = CardBorder, modifier = Modifier.padding(horizontal = 16.dp))
                                InfoRowWithIcon("Dosen Pembimbing", p.dosenPembimbing, Icons.Outlined.Person)
                            }
                        }
                    }
                }

                // ──────────────────────────────────────────────────────────────
                // 5a — REVISI
                // ──────────────────────────────────────────────────────────────
                StatusPengajuan.REVISI -> {
                    // Status card horizontal (amber)
                    Card(
                        modifier = Modifier
                            .fillMaxWidth()
                            .border(1.dp, CardBorder, RoundedCornerShape(12.dp)),
                        shape = RoundedCornerShape(12.dp),
                        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
                        elevation = CardDefaults.cardElevation(0.dp)
                    ) {
                        Row(
                            modifier = Modifier.padding(16.dp),
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(12.dp)
                        ) {
                            Box(
                                modifier = Modifier
                                    .size(40.dp)
                                    .clip(CircleShape)
                                    .background(StatusRevisionContainer),
                                contentAlignment = Alignment.Center
                            ) {
                                Icon(
                                    Icons.Filled.Warning,
                                    null,
                                    tint = StatusRevision,
                                    modifier = Modifier.size(22.dp)
                                )
                            }
                            Column {
                                Text(
                                    "STATUS APLIKASI",
                                    style = MaterialTheme.typography.labelSmall,
                                    color = Gray500,
                                    letterSpacing = 1.sp
                                )
                                Text(
                                    "Revisi",
                                    style = MaterialTheme.typography.titleMedium,
                                    fontWeight = FontWeight.Bold,
                                    color = StatusRevision
                                )
                            }
                        }
                    }

                    // Alasan Penolakan
                    Card(
                        modifier = Modifier
                            .fillMaxWidth()
                            .border(1.dp, CardBorder, RoundedCornerShape(12.dp)),
                        shape = RoundedCornerShape(12.dp),
                        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
                        elevation = CardDefaults.cardElevation(0.dp)
                    ) {
                        Column(modifier = Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
                            Row(
                                verticalAlignment = Alignment.CenterVertically,
                                horizontalArrangement = Arrangement.spacedBy(8.dp)
                            ) {
                                Icon(Icons.Outlined.Info, null, tint = Gray600, modifier = Modifier.size(18.dp))
                                Text(
                                    "Alasan Penolakan",
                                    style = MaterialTheme.typography.titleSmall,
                                    fontWeight = FontWeight.SemiBold,
                                    color = NearBlack
                                )
                            }
                            Text(
                                p.catatanTolak ?: "Tidak ada keterangan.",
                                style = MaterialTheme.typography.bodySmall,
                                color = Gray600,
                                lineHeight = 20.sp
                            )
                        }
                    }

                    // Riwayat Pengajuan header
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Text(
                            "Riwayat Pengajuan",
                            style = MaterialTheme.typography.titleMedium,
                            fontWeight = FontWeight.Bold,
                            color = NearBlack
                        )
                        Surface(shape = RoundedCornerShape(20.dp), color = Gray200) {
                            Text(
                                "2025/2026",
                                modifier = Modifier.padding(horizontal = 10.dp, vertical = 4.dp),
                                style = MaterialTheme.typography.labelSmall,
                                color = Gray700
                            )
                        }
                    }

                    // Riwayat card
                    Card(
                        modifier = Modifier
                            .fillMaxWidth()
                            .border(1.dp, CardBorder, RoundedCornerShape(12.dp)),
                        shape = RoundedCornerShape(12.dp),
                        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
                        elevation = CardDefaults.cardElevation(0.dp)
                    ) {
                        Column(
                            modifier = Modifier.padding(16.dp),
                            verticalArrangement = Arrangement.spacedBy(10.dp)
                        ) {
                            Text(
                                p.judulKP.ifEmpty { p.namaInstansi },
                                style = MaterialTheme.typography.titleMedium,
                                fontWeight = FontWeight.Bold,
                                color = NearBlack
                            )
                            Row(
                                verticalAlignment = Alignment.CenterVertically,
                                horizontalArrangement = Arrangement.spacedBy(6.dp)
                            ) {
                                Icon(Icons.Outlined.CalendarToday, null, modifier = Modifier.size(13.dp), tint = Gray500)
                                Text("Diajukan: ${p.tanggalDiajukan}", style = MaterialTheme.typography.bodySmall, color = Gray500)
                            }
                            Row(
                                verticalAlignment = Alignment.CenterVertically,
                                horizontalArrangement = Arrangement.spacedBy(6.dp)
                            ) {
                                Icon(Icons.Outlined.AccessTime, null, modifier = Modifier.size(13.dp), tint = StatusRevision)
                                Text("Status: Revisi", style = MaterialTheme.typography.bodySmall, fontWeight = FontWeight.SemiBold, color = StatusRevision)
                            }

                            // Perbaiki Pendaftaran button — amber
                            Button(
                                onClick = onAjukanUlang,    // navigates to mhs_pendaftaran (upload included)
                                modifier = Modifier.fillMaxWidth().height(48.dp),
                                shape = RoundedCornerShape(10.dp),
                                colors = ButtonDefaults.buttonColors(containerColor = StatusRevision)
                            ) {
                                Icon(Icons.Outlined.EditNote, null, modifier = Modifier.size(18.dp), tint = Color.White)
                                Spacer(Modifier.width(6.dp))
                                Text("Perbaiki Pendaftaran", fontWeight = FontWeight.SemiBold, color = Color.White)
                            }
                        }
                    }
                }

                // ──────────────────────────────────────────────────────────────
                // 5b — DITOLAK (Tendik atau Koordinator)
                // ──────────────────────────────────────────────────────────────
                StatusPengajuan.DITOLAK_TENDIK,
                StatusPengajuan.DITOLAK_KOORDINATOR -> {
                    val oleh = if (p.status == StatusPengajuan.DITOLAK_TENDIK) "Tendik" else "Koordinator KP"

                    // Status card — red border, centered
                    Card(
                        modifier = Modifier
                            .fillMaxWidth()
                            .border(1.5.dp, StatusRejected, RoundedCornerShape(16.dp)),
                        shape = RoundedCornerShape(16.dp),
                        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
                        elevation = CardDefaults.cardElevation(0.dp)
                    ) {
                        Column(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(24.dp),
                            horizontalAlignment = Alignment.CenterHorizontally,
                            verticalArrangement = Arrangement.spacedBy(10.dp)
                        ) {
                            Box(
                                modifier = Modifier
                                    .size(64.dp)
                                    .clip(CircleShape)
                                    .background(StatusRejected),
                                contentAlignment = Alignment.Center
                            ) {
                                Icon(
                                    Icons.Filled.Close,
                                    contentDescription = null,
                                    tint = Color.White,
                                    modifier = Modifier.size(36.dp)
                                )
                            }
                            Text(
                                "Ditolak / Tidak Lolos Verifikasi",
                                style = MaterialTheme.typography.titleLarge,
                                fontWeight = FontWeight.Bold,
                                color = StatusRejected
                            )
                            Text(
                                "Pengajuan Kerja Praktik Anda tidak Diterima",
                                style = MaterialTheme.typography.bodySmall,
                                color = StatusRejected
                            )
                        }
                    }

                    // Alasan Penolakan
                    Card(
                        modifier = Modifier
                            .fillMaxWidth()
                            .border(1.dp, CardBorder, RoundedCornerShape(12.dp)),
                        shape = RoundedCornerShape(12.dp),
                        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
                        elevation = CardDefaults.cardElevation(0.dp)
                    ) {
                        Column(modifier = Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
                            Row(
                                verticalAlignment = Alignment.CenterVertically,
                                horizontalArrangement = Arrangement.spacedBy(8.dp)
                            ) {
                                Icon(Icons.Outlined.Info, null, tint = Gray600, modifier = Modifier.size(18.dp))
                                Text(
                                    "Alasan Penolakan",
                                    style = MaterialTheme.typography.titleSmall,
                                    fontWeight = FontWeight.SemiBold,
                                    color = NearBlack
                                )
                            }
                            Text(
                                p.catatanTolak ?: "Tidak ada keterangan.",
                                style = MaterialTheme.typography.bodySmall,
                                color = Gray600,
                                lineHeight = 20.sp
                            )
                        }
                    }

                    // Info section label
                    Text(
                        "INFORMASI PENGAJUAN",
                        style = MaterialTheme.typography.labelSmall,
                        color = Gray500,
                        letterSpacing = 1.5.sp,
                        fontWeight = FontWeight.Medium
                    )

                    // Info rows dengan icon di kanan
                    Card(
                        modifier = Modifier
                            .fillMaxWidth()
                            .border(1.dp, CardBorder, RoundedCornerShape(12.dp)),
                        shape = RoundedCornerShape(12.dp),
                        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
                        elevation = CardDefaults.cardElevation(0.dp)
                    ) {
                        Column {
                            InfoRowWithIcon("Instansi", p.namaInstansi, Icons.Outlined.Apartment)
                            HorizontalDivider(color = CardBorder, modifier = Modifier.padding(horizontal = 16.dp))
                            InfoRowWithIcon("Jenis KP", p.jenisKP.replace("KP ", ""), Icons.Outlined.School)
                            HorizontalDivider(color = CardBorder, modifier = Modifier.padding(horizontal = 16.dp))
                            InfoRowWithIcon("Periode", "${p.tanggalMulai} - ${p.tanggalSelesai}", Icons.Outlined.CalendarMonth)
                        }
                    }

                    // Ajukan Ulang button — black
                    Button(
                        onClick = onAjukanUlang,
                        modifier = Modifier.fillMaxWidth().height(52.dp),
                        shape = RoundedCornerShape(12.dp),
                        colors = ButtonDefaults.buttonColors(containerColor = NearBlack)
                    ) {
                        Icon(Icons.Outlined.EditNote, null, modifier = Modifier.size(18.dp))
                        Spacer(Modifier.width(8.dp))
                        Text("Ajukan Pendaftaran Ulang", fontWeight = FontWeight.SemiBold, letterSpacing = 0.5.sp)
                    }
                }

                // ──────────────────────────────────────────────────────────────
                // Sedang diproses / MENUNGGU / VERIFIKASI_TENDIK
                // ──────────────────────────────────────────────────────────────
                else -> {
                    Card(
                        modifier = Modifier
                            .fillMaxWidth()
                            .border(1.dp, CardBorder, RoundedCornerShape(16.dp)),
                        shape = RoundedCornerShape(16.dp),
                        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
                        elevation = CardDefaults.cardElevation(0.dp)
                    ) {
                        Column(
                            modifier = Modifier.fillMaxWidth().padding(24.dp),
                            horizontalAlignment = Alignment.CenterHorizontally,
                            verticalArrangement = Arrangement.spacedBy(10.dp)
                        ) {
                            Box(
                                modifier = Modifier
                                    .size(64.dp)
                                    .clip(CircleShape)
                                    .background(StatusPendingContainer),
                                contentAlignment = Alignment.Center
                            ) {
                                Icon(
                                    Icons.Filled.Schedule,
                                    null,
                                    tint = StatusPending,
                                    modifier = Modifier.size(36.dp)
                                )
                            }
                            Text(
                                "Sedang Diproses",
                                style = MaterialTheme.typography.titleLarge,
                                fontWeight = FontWeight.Bold
                            )
                            Text(
                                "Pengajuan Anda sedang dalam tahap verifikasi.",
                                style = MaterialTheme.typography.bodySmall,
                                color = Gray500
                            )
                        }
                    }

                    Text("INFORMASI PENGAJUAN", style = MaterialTheme.typography.labelSmall, color = Gray500, letterSpacing = 1.5.sp)

                    Card(
                        modifier = Modifier.fillMaxWidth().border(1.dp, CardBorder, RoundedCornerShape(12.dp)),
                        shape = RoundedCornerShape(12.dp),
                        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
                        elevation = CardDefaults.cardElevation(0.dp)
                    ) {
                        Column {
                            InfoRowWithIcon("Instansi", p.namaInstansi, Icons.Outlined.Apartment)
                            HorizontalDivider(color = CardBorder, modifier = Modifier.padding(horizontal = 16.dp))
                            InfoRowWithIcon("Jenis KP", p.jenisKP.replace("KP ", ""), Icons.Outlined.School)
                            HorizontalDivider(color = CardBorder, modifier = Modifier.padding(horizontal = 16.dp))
                            InfoRowWithIcon("Periode", "${p.tanggalMulai} - ${p.tanggalSelesai}", Icons.Outlined.CalendarMonth)
                        }
                    }

                    OutlinedButton(
                        onClick = onBack,
                        modifier = Modifier.fillMaxWidth().height(52.dp),
                        shape = RoundedCornerShape(12.dp)
                    ) { Text("KEMBALI") }
                }
            }
        }
    }
}

// ─────────────────────────────────────────────────────────────────────────────
// Info row: label kecil di atas, value bold besar, icon di kanan
// ─────────────────────────────────────────────────────────────────────────────
@Composable
private fun InfoRowWithIcon(label: String, value: String, icon: ImageVector) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 16.dp, vertical = 14.dp),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.CenterVertically
    ) {
        Column(modifier = Modifier.weight(1f)) {
            Text(label, style = MaterialTheme.typography.labelSmall, color = Gray500)
            Spacer(Modifier.height(3.dp))
            Text(value, style = MaterialTheme.typography.bodyMedium, fontWeight = FontWeight.Bold, color = NearBlack)
        }
        Icon(icon, contentDescription = null, modifier = Modifier.size(22.dp), tint = Gray400)
    }
}
