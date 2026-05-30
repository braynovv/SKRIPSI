package com.example.sipkitk.screens.mahasiswa

import androidx.compose.foundation.border
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material.icons.outlined.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.sipkitk.components.*
import com.example.sipkitk.dummy.DummyData
import com.example.sipkitk.dummy.StatusPengajuan
import com.example.sipkitk.ui.theme.*

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun MahasiswaStatusScreen(onDetailClick: () -> Unit) {
    val pengajuan = DummyData.myPengajuan

    val statusColor = when (pengajuan.status) {
        StatusPengajuan.REVISI                          -> StatusRevision
        StatusPengajuan.DITOLAK_TENDIK,
        StatusPengajuan.DITOLAK_KOORDINATOR             -> StatusRejected
        StatusPengajuan.DISETUJUI                       -> StatusApproved
        StatusPengajuan.LOLOS_VERIFIKASI                -> StatusApproved
        else                                            -> Gray500
    }

    val statusLabel = when (pengajuan.status) {
        StatusPengajuan.MENUNGGU            -> "Menunggu"
        StatusPengajuan.VERIFIKASI_TENDIK   -> "Verifikasi Tendik"
        StatusPengajuan.REVISI              -> "Revisi"
        StatusPengajuan.DITOLAK_TENDIK      -> "Ditolak Tendik"
        StatusPengajuan.LOLOS_VERIFIKASI    -> "Lolos Verifikasi"
        StatusPengajuan.DISETUJUI           -> "Disetujui"
        StatusPengajuan.DITOLAK_KOORDINATOR -> "Ditolak Koordinator"
    }

    val statusIcon = when (pengajuan.status) {
        StatusPengajuan.REVISI              -> Icons.Outlined.AccessTime
        StatusPengajuan.DITOLAK_TENDIK,
        StatusPengajuan.DITOLAK_KOORDINATOR -> Icons.Outlined.Cancel
        StatusPengajuan.DISETUJUI,
        StatusPengajuan.LOLOS_VERIFIKASI    -> Icons.Outlined.CheckCircle
        else                                -> Icons.Outlined.Schedule
    }

    Scaffold(
        topBar = {
            TopAppBar(
                title = {
                    Text(
                        "Status Pendaftaran KP",
                        style = MaterialTheme.typography.titleLarge,
                        fontWeight = FontWeight.Bold
                    )
                },
                colors = TopAppBarDefaults.topAppBarColors(containerColor = MaterialTheme.colorScheme.surface)
            )
        },
        containerColor = MaterialTheme.colorScheme.background
    ) { padding ->
        Column(
            modifier = Modifier
                .padding(padding)
                .verticalScroll(rememberScrollState())
                .padding(horizontal = 16.dp, vertical = 12.dp),
            verticalArrangement = Arrangement.spacedBy(20.dp)
        ) {
            // Subtitle
            Text(
                "Pantau progres pengajuan Kerja Praktik Anda secara real-time.",
                style = MaterialTheme.typography.bodyMedium,
                color = Gray500
            )

            // ── Riwayat Pengajuan Header ──────────────────────────────────────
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
                Surface(
                    shape = RoundedCornerShape(20.dp),
                    color = Gray200
                ) {
                    Text(
                        "2025/2026",
                        modifier = Modifier.padding(horizontal = 10.dp, vertical = 4.dp),
                        style = MaterialTheme.typography.labelSmall,
                        color = Gray700
                    )
                }
            }

            // ── Pengajuan Card ────────────────────────────────────────────────
            Card(
                shape = RoundedCornerShape(16.dp),
                colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
                elevation = CardDefaults.cardElevation(0.dp),
                modifier = Modifier
                    .fillMaxWidth()
                    .border(1.dp, CardBorder, RoundedCornerShape(16.dp))
            ) {
                Column(
                    modifier = Modifier.padding(16.dp),
                    verticalArrangement = Arrangement.spacedBy(10.dp)
                ) {
                    // Judul KP
                    Text(
                        text = pengajuan.judulKP.ifEmpty { pengajuan.namaInstansi },
                        style = MaterialTheme.typography.titleMedium,
                        fontWeight = FontWeight.Bold,
                        color = NearBlack
                    )

                    // Tanggal diajukan
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(6.dp)
                    ) {
                        Icon(
                            Icons.Outlined.CalendarToday,
                            null,
                            modifier = Modifier.size(14.dp),
                            tint = Gray500
                        )
                        Text(
                            "Diajukan: ${pengajuan.tanggalDiajukan}",
                            style = MaterialTheme.typography.bodySmall,
                            color = Gray500
                        )
                    }

                    // Status berwarna
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(6.dp)
                    ) {
                        Icon(
                            statusIcon,
                            null,
                            modifier = Modifier.size(14.dp),
                            tint = statusColor
                        )
                        Text(
                            "Status: $statusLabel",
                            style = MaterialTheme.typography.bodySmall,
                            fontWeight = FontWeight.SemiBold,
                            color = statusColor
                        )
                    }

                    // Tombol Detail (pill/chip style)
                    Surface(
                        onClick = onDetailClick,
                        shape = RoundedCornerShape(20.dp),
                        color = Gray100,
                        modifier = Modifier.wrapContentWidth()
                    ) {
                        Text(
                            "Detail",
                            modifier = Modifier.padding(horizontal = 16.dp, vertical = 6.dp),
                            style = MaterialTheme.typography.labelMedium,
                            color = NearBlack,
                            fontWeight = FontWeight.Medium
                        )
                    }
                }
            }

            // ── Ajukan Pendaftaran Ulang ──────────────────────────────────────
            Spacer(Modifier.height(4.dp))
            Button(
                onClick = onDetailClick,
                modifier = Modifier.fillMaxWidth().height(52.dp),
                shape = RoundedCornerShape(12.dp),
                colors = ButtonDefaults.buttonColors(containerColor = NearBlack)
            ) {
                Icon(Icons.Outlined.EditNote, null, modifier = Modifier.size(18.dp))
                Spacer(Modifier.width(8.dp))
                Text(
                    "Ajukan Pendaftaran Ulang",
                    fontWeight = FontWeight.SemiBold,
                    letterSpacing = 0.5.sp
                )
            }
        }
    }
}

@Composable
fun DetailRow(label: String, value: String) {
    Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.CenterVertically
    ) {
        Text(label, style = MaterialTheme.typography.bodySmall, color = Gray600)
        Text(value, style = MaterialTheme.typography.bodySmall, fontWeight = FontWeight.Medium)
    }
}
