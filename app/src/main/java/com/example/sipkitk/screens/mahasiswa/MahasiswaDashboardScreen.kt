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
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.sipkitk.dummy.DummyData
import com.example.sipkitk.dummy.StatusPengajuan
import com.example.sipkitk.ui.theme.*

@Composable
fun MahasiswaDashboardScreen(onNotifClick: () -> Unit) {
    val user      = DummyData.currentMahasiswa
    val pengajuan = DummyData.myPengajuan

    // Map StatusPengajuan enum to step index (0=Diajukan, 1=VerTendik, 2=PersetKoord, 3=Selesai)
    val currentStep = when (pengajuan.status) {
        StatusPengajuan.MENUNGGU            -> 0
        StatusPengajuan.VERIFIKASI_TENDIK   -> 1
        StatusPengajuan.REVISI              -> 1
        StatusPengajuan.DITOLAK_TENDIK      -> 1
        StatusPengajuan.LOLOS_VERIFIKASI    -> 2
        StatusPengajuan.DISETUJUI           -> 3
        StatusPengajuan.DITOLAK_KOORDINATOR -> 2
    }
    val statusLabel = when (pengajuan.status) {
        StatusPengajuan.MENUNGGU            -> "MENUNGGU VERIFIKASI"
        StatusPengajuan.VERIFIKASI_TENDIK   -> "VERIFIKASI TENDIK"
        StatusPengajuan.REVISI              -> "PERLU REVISI"
        StatusPengajuan.DITOLAK_TENDIK      -> "DITOLAK TENDIK"
        StatusPengajuan.LOLOS_VERIFIKASI    -> "MENUNGGU KOORDINATOR"
        StatusPengajuan.DISETUJUI           -> "DISETUJUI"
        StatusPengajuan.DITOLAK_KOORDINATOR -> "DITOLAK KOORDINATOR"
    }
    val statusSub = when (pengajuan.status) {
        StatusPengajuan.MENUNGGU            -> "Berkas menunggu diperiksa oleh Tendik"
        StatusPengajuan.VERIFIKASI_TENDIK   -> "Dokumen sedang diperiksa oleh Tendik"
        StatusPengajuan.REVISI              -> "Silakan perbaiki berkas sesuai catatan"
        StatusPengajuan.DITOLAK_TENDIK      -> "Pengajuan ditolak Tendik, ajukan ulang"
        StatusPengajuan.LOLOS_VERIFIKASI    -> "Berkas diteruskan ke Koordinator KP"
        StatusPengajuan.DISETUJUI           -> "Selamat! Pengajuan KP kamu disetujui"
        StatusPengajuan.DITOLAK_KOORDINATOR -> "Pengajuan ditolak Koordinator"
    }

    Scaffold(containerColor = MaterialTheme.colorScheme.background) { padding ->
        Column(
            modifier = Modifier
                .padding(padding)
                .verticalScroll(rememberScrollState())
                .padding(horizontal = 20.dp)
                .padding(top = 24.dp, bottom = 32.dp),
            verticalArrangement = Arrangement.spacedBy(24.dp)
        ) {

            // ── Header ────────────────────────────────────────────────────────
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.Top
            ) {
                Column {
                    Text(
                        text = "Halo,",
                        style = MaterialTheme.typography.bodyMedium,
                        color = Gray500
                    )
                    Text(
                        text = user.nama.split(" ").first(),
                        style = MaterialTheme.typography.headlineMedium,
                        fontWeight = FontWeight.ExtraBold,
                        color = NearBlack
                    )
                }
                IconButton(
                    onClick = onNotifClick,
                    modifier = Modifier
                        .size(44.dp)
                        .border(1.dp, CardBorder, CircleShape)
                ) {
                    Icon(
                        imageVector = Icons.Outlined.Notifications,
                        contentDescription = "Notifikasi",
                        tint = NearBlack,
                        modifier = Modifier.size(22.dp)
                    )
                }
            }

            // ── Status Pengajuan ──────────────────────────────────────────────
            Card(
                modifier = Modifier
                    .fillMaxWidth()
                    .border(1.dp, Gray300, RoundedCornerShape(16.dp)),
                shape = RoundedCornerShape(16.dp),
                colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
                elevation = CardDefaults.cardElevation(0.dp)
            ) {
                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = 24.dp, vertical = 28.dp),
                    horizontalAlignment = Alignment.CenterHorizontally,
                    verticalArrangement = Arrangement.spacedBy(6.dp)
                ) {
                    Text(
                        text = "STATUS PENGAJUAN",
                        style = MaterialTheme.typography.labelSmall,
                        color = Gray500,
                        letterSpacing = 2.sp,
                        fontWeight = FontWeight.Medium
                    )
                    Text(
                        text = statusLabel,
                        style = MaterialTheme.typography.headlineSmall,
                        fontWeight = FontWeight.ExtraBold,
                        color = NearBlack,
                        letterSpacing = 0.5.sp,
                        textAlign = TextAlign.Center
                    )
                    Text(
                        text = statusSub,
                        style = MaterialTheme.typography.bodySmall,
                        color = Gray500,
                        textAlign = TextAlign.Center
                    )
                }
            }

            // ── Progress Pengajuan ────────────────────────────────────────────
            DashboardSection(
                icon = Icons.Filled.GridView,
                title = "Progress Pengajuan"
            ) {
                ProgressStepper(currentStep = currentStep)
            }

            // ── Menu Cepat ────────────────────────────────────────────────────
            DashboardSection(
                icon = Icons.Filled.GridView,
                title = "Menu Cepat"
            ) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    QuickMenuCard(
                        icon = Icons.Outlined.Edit,
                        label = "Pendaftaran",
                        modifier = Modifier.weight(1f),
                        onClick = {}
                    )
                    QuickMenuCard(
                        icon = Icons.Outlined.Description,
                        label = "Status",
                        modifier = Modifier.weight(1f),
                        onClick = {}
                    )
                }
            }

            // ── Pembaruan Terakhir ────────────────────────────────────────────
            DashboardSection(
                icon = Icons.Outlined.AccessTime,
                title = "Pembaruan Terakhir",
                trailingLabel = "Lihat Semua",
                onTrailingClick = onNotifClick
            ) {
                Card(
                    modifier = Modifier
                        .fillMaxWidth()
                        .border(1.dp, CardBorder, RoundedCornerShape(12.dp)),
                    shape = RoundedCornerShape(12.dp),
                    colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
                    elevation = CardDefaults.cardElevation(0.dp)
                ) {
                    Column {
                        UpdateItem(
                            icon = Icons.Outlined.CheckCircle,
                            title = "Berkas disetujui Tendik",
                            subtitle = "Dokumen persyaratan telah divalidasi oleh Bagian Akademik.",
                            time = "2 JAM YANG LALU",
                            showDivider = true
                        )
                        UpdateItem(
                            icon = Icons.Outlined.Info,
                            title = "Periode Pendaftaran Dibuka",
                            subtitle = "Segera lengkapi berkas pendaftaran sebelum deadline.",
                            time = "KEMARIN",
                            showDivider = false
                        )
                    }
                }
            }

            // ── Panduan KP ────────────────────────────────────────────────────
            Card(
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(16.dp),
                colors = CardDefaults.cardColors(containerColor = NearBlack),
                elevation = CardDefaults.cardElevation(0.dp)
            ) {
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = 20.dp, vertical = 22.dp),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.SpaceBetween
                ) {
                    Column(modifier = Modifier.weight(1f)) {
                        Text(
                            text = "Panduan Pelaksanaan\nKerja Praktik 2024",
                            style = MaterialTheme.typography.titleMedium,
                            fontWeight = FontWeight.Bold,
                            color = Color.White,
                            lineHeight = 22.sp
                        )
                        Spacer(Modifier.height(4.dp))
                        Text(
                            text = "Unduh buku panduan pelaksanaan KP",
                            style = MaterialTheme.typography.bodySmall,
                            color = Gray400
                        )
                        Spacer(Modifier.height(16.dp))
                        OutlinedButton(
                            onClick = {},
                            shape = RoundedCornerShape(24.dp),
                            colors = ButtonDefaults.outlinedButtonColors(contentColor = Color.White),
                            border = androidx.compose.foundation.BorderStroke(1.dp, Color.White),
                            contentPadding = PaddingValues(horizontal = 16.dp, vertical = 0.dp),
                            modifier = Modifier.height(36.dp)
                        ) {
                            Icon(
                                Icons.Filled.Download,
                                contentDescription = null,
                                modifier = Modifier.size(14.dp),
                                tint = Color.White
                            )
                            Spacer(Modifier.width(6.dp))
                            Text(
                                "Download PDF",
                                style = MaterialTheme.typography.labelMedium,
                                color = Color.White
                            )
                        }
                    }
                    Spacer(Modifier.width(12.dp))
                    Icon(
                        imageVector = Icons.Outlined.MenuBook,
                        contentDescription = null,
                        modifier = Modifier.size(56.dp),
                        tint = Gray700
                    )
                }
            }
        }
    }
}

// ─────────────────────────────────────────────────────────────────────────────
// Sub-composables
// ─────────────────────────────────────────────────────────────────────────────

@Composable
private fun DashboardSection(
    icon: ImageVector,
    title: String,
    trailingLabel: String? = null,
    onTrailingClick: (() -> Unit)? = null,
    content: @Composable ColumnScope.() -> Unit
) {
    Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                Icon(
                    imageVector = icon,
                    contentDescription = null,
                    modifier = Modifier.size(18.dp),
                    tint = NearBlack
                )
                Text(
                    text = title,
                    style = MaterialTheme.typography.titleMedium,
                    fontWeight = FontWeight.Bold,
                    color = NearBlack
                )
            }
            if (trailingLabel != null) {
                TextButton(
                    onClick = { onTrailingClick?.invoke() },
                    contentPadding = PaddingValues(0.dp)
                ) {
                    Text(
                        text = trailingLabel,
                        style = MaterialTheme.typography.bodySmall,
                        color = Gray500
                    )
                }
            }
        }
        content()
    }
}

@Composable
private fun ProgressStepper(currentStep: Int) {
    val steps = listOf(
        "Diajukan",
        "Verifikasi\nTendik",
        "Persetujuan\nKoordinator",
        "Selesai"
    )

    Row(
        modifier = Modifier.fillMaxWidth(),
        verticalAlignment = Alignment.Top
    ) {
        steps.forEachIndexed { index, label ->
            val isDone   = index <= currentStep
            val isActive = index == currentStep

            // Step column (dot + label)
            Column(
                horizontalAlignment = Alignment.CenterHorizontally,
                modifier = Modifier.width(IntrinsicSize.Min)
            ) {
                // Row for dot + line
                Row(verticalAlignment = Alignment.CenterVertically) {
                    // If not first step, draw left connector
                    if (index > 0) {
                        Box(
                            modifier = Modifier
                                .weight(1f)
                                .height(1.5.dp)
                                .background(if (index <= currentStep) NearBlack else Gray300)
                        )
                    }

                    // Dot
                    Box(
                        modifier = Modifier
                            .size(if (isActive) 16.dp else 10.dp)
                            .clip(CircleShape)
                            .background(if (isDone) NearBlack else Gray300)
                    )

                    // If not last step, draw right connector
                    if (index < steps.size - 1) {
                        Box(
                            modifier = Modifier
                                .weight(1f)
                                .height(1.5.dp)
                                .background(if (index < currentStep) NearBlack else Gray300)
                        )
                    }
                }

                Spacer(Modifier.height(6.dp))

                Text(
                    text = label,
                    style = MaterialTheme.typography.labelSmall.copy(fontSize = 9.sp),
                    color = if (isDone) NearBlack else Gray400,
                    fontWeight = if (isActive) FontWeight.Bold else FontWeight.Normal,
                    textAlign = TextAlign.Center,
                    lineHeight = 13.sp
                )
            }

            // Flexible space between step columns (connector logic handled inside)
            if (index < steps.size - 1) {
                Spacer(modifier = Modifier.weight(1f))
            }
        }
    }
}

@Composable
private fun QuickMenuCard(
    icon: ImageVector,
    label: String,
    modifier: Modifier = Modifier,
    onClick: () -> Unit
) {
    Card(
        onClick = onClick,
        modifier = modifier
            .height(110.dp)
            .border(1.dp, CardBorder, RoundedCornerShape(16.dp)),
        shape = RoundedCornerShape(16.dp),
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
        elevation = CardDefaults.cardElevation(0.dp)
    ) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(16.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center
        ) {
            Icon(
                imageVector = icon,
                contentDescription = label,
                modifier = Modifier.size(28.dp),
                tint = NearBlack
            )
            Spacer(Modifier.height(10.dp))
            Text(
                text = label,
                style = MaterialTheme.typography.bodySmall,
                fontWeight = FontWeight.Medium,
                color = NearBlack
            )
        }
    }
}

@Composable
private fun UpdateItem(
    icon: ImageVector,
    title: String,
    subtitle: String,
    time: String,
    showDivider: Boolean
) {
    Column {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 16.dp, vertical = 14.dp),
            horizontalArrangement = Arrangement.spacedBy(12.dp),
            verticalAlignment = Alignment.Top
        ) {
            Icon(
                imageVector = icon,
                contentDescription = null,
                modifier = Modifier
                    .size(18.dp)
                    .padding(top = 2.dp),
                tint = Gray600
            )
            Column(verticalArrangement = Arrangement.spacedBy(3.dp)) {
                Text(
                    text = title,
                    style = MaterialTheme.typography.bodyMedium,
                    fontWeight = FontWeight.SemiBold,
                    color = NearBlack
                )
                Text(
                    text = subtitle,
                    style = MaterialTheme.typography.bodySmall,
                    color = Gray600,
                    maxLines = 2,
                    overflow = TextOverflow.Ellipsis
                )
                Text(
                    text = time,
                    style = MaterialTheme.typography.labelSmall,
                    color = Gray500,
                    fontWeight = FontWeight.Bold,
                    letterSpacing = 0.5.sp
                )
            }
        }
        if (showDivider) {
            HorizontalDivider(
                color = CardBorder,
                modifier = Modifier.padding(horizontal = 16.dp)
            )
        }
    }
}
