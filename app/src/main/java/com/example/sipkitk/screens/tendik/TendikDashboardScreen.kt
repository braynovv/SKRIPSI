package com.example.sipkitk.screens.tendik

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
import com.example.sipkitk.dummy.DummyData
import com.example.sipkitk.dummy.StatusPengajuan
import com.example.sipkitk.ui.theme.*

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun TendikDashboardScreen(onAntreanClick: () -> Unit) {
    val user    = DummyData.currentTendik
    val antrean = DummyData.antreanTendik
    val riwayat = DummyData.riwayatTendikList

    val totalPengajuan  = 128
    val totalMenunggu   = antrean.size
    val totalVerifikasi = riwayat.count { it.status == StatusPengajuan.LOLOS_VERIFIKASI }
    val totalDitolak    = riwayat.count {
        it.status == StatusPengajuan.DITOLAK_TENDIK ||
        it.status == StatusPengajuan.DITOLAK_KOORDINATOR
    }

    Scaffold(containerColor = MaterialTheme.colorScheme.background) { padding ->
        Column(
            modifier = Modifier
                .padding(padding)
                .verticalScroll(rememberScrollState())
                .padding(horizontal = 20.dp)
                .padding(top = 20.dp, bottom = 32.dp),
            verticalArrangement = Arrangement.spacedBy(24.dp)
        ) {

            // ── Header ────────────────────────────────────────────────────────
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    Icon(
                        Icons.Filled.Menu,
                        contentDescription = "Menu",
                        tint = NearBlack,
                        modifier = Modifier.size(24.dp)
                    )
                    Text(
                        text = "Halo, ${user.nama.split(" ").take(2).joinToString(" ")}",
                        style = MaterialTheme.typography.headlineSmall,
                        fontWeight = FontWeight.ExtraBold,
                        color = NearBlack
                    )
                }
                IconButton(
                    onClick = {},
                    modifier = Modifier
                        .size(44.dp)
                        .border(1.dp, CardBorder, CircleShape)
                ) {
                    Icon(
                        Icons.Outlined.Notifications,
                        contentDescription = "Notifikasi",
                        tint = NearBlack,
                        modifier = Modifier.size(22.dp)
                    )
                }
            }

            // ── Banner Card ───────────────────────────────────────────────────
            Card(
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(16.dp),
                colors = CardDefaults.cardColors(containerColor = Gray100),
                elevation = CardDefaults.cardElevation(0.dp)
            ) {
                Box(modifier = Modifier.fillMaxWidth()) {
                    Column(
                        modifier = Modifier
                            .padding(start = 20.dp, top = 22.dp, bottom = 22.dp, end = 100.dp)
                    ) {
                        Text(
                            "SISTEM KERJA PRAKTIK",
                            style = MaterialTheme.typography.labelSmall,
                            color = Gray500,
                            letterSpacing = 1.5.sp
                        )
                        Spacer(Modifier.height(6.dp))
                        Text(
                            "Manajemen\nAdministrasi",
                            style = MaterialTheme.typography.titleLarge,
                            fontWeight = FontWeight.ExtraBold,
                            color = NearBlack,
                            lineHeight = 28.sp
                        )
                    }
                    // Decorative icon
                    Icon(
                        Icons.Outlined.AccountBalance,
                        contentDescription = null,
                        modifier = Modifier
                            .size(90.dp)
                            .align(Alignment.CenterEnd)
                            .padding(end = 16.dp),
                        tint = Gray300
                    )
                }
            }

            // ── Statistik Verifikasi ──────────────────────────────────────────
            Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
                Text(
                    "Statistik Verifikasi",
                    style = MaterialTheme.typography.titleMedium,
                    fontWeight = FontWeight.Bold,
                    color = NearBlack
                )

                // Row 1
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    StatCard(
                        icon = Icons.Outlined.ListAlt,
                        label = "Total Pengajuan",
                        value = "$totalPengajuan",
                        iconTint = NearBlack,
                        modifier = Modifier.weight(1f)
                    )
                    StatCard(
                        icon = Icons.Outlined.Schedule,
                        label = "Menunggu",
                        value = "$totalMenunggu",
                        iconTint = NearBlack,
                        modifier = Modifier.weight(1f)
                    )
                }
                // Row 2
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    StatCard(
                        icon = Icons.Outlined.CheckCircle,
                        label = "Terverifikasi",
                        value = "$totalVerifikasi",
                        iconTint = NearBlack,
                        modifier = Modifier.weight(1f)
                    )
                    StatCard(
                        icon = Icons.Outlined.Cancel,
                        label = "Ditolak",
                        value = "$totalDitolak",
                        iconTint = StatusRejected,
                        modifier = Modifier.weight(1f)
                    )
                }
            }

            // ── Menu Cepat ────────────────────────────────────────────────────
            Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    Icon(Icons.Filled.GridView, null, modifier = Modifier.size(18.dp), tint = NearBlack)
                    Text(
                        "Menu Cepat",
                        style = MaterialTheme.typography.titleMedium,
                        fontWeight = FontWeight.Bold,
                        color = NearBlack
                    )
                }
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    QuickMenuCard(
                        icon = Icons.Outlined.FolderOpen,
                        label = "Riwayat",
                        modifier = Modifier.weight(1f),
                        onClick = {}
                    )
                    QuickMenuCard(
                        icon = Icons.Outlined.Description,
                        label = "Antrean",
                        modifier = Modifier.weight(1f),
                        onClick = onAntreanClick
                    )
                }
            }

            // ── Antrean Terbaru ───────────────────────────────────────────────
            Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text(
                        "Antrean Terbaru",
                        style = MaterialTheme.typography.titleMedium,
                        fontWeight = FontWeight.Bold,
                        color = NearBlack
                    )
                    TextButton(
                        onClick = onAntreanClick,
                        contentPadding = PaddingValues(0.dp)
                    ) {
                        Text("Lihat Semua", style = MaterialTheme.typography.bodySmall, color = Gray500)
                    }
                }

                if (antrean.isEmpty()) {
                    Text(
                        "Tidak ada antrean saat ini.",
                        style = MaterialTheme.typography.bodySmall,
                        color = Gray500
                    )
                } else {
                    antrean.take(3).forEach { p ->
                        val initials = p.namaMahasiswa
                            .split(" ")
                            .take(2)
                            .joinToString("") { it.firstOrNull()?.uppercase() ?: "" }

                        Card(
                            modifier = Modifier
                                .fillMaxWidth()
                                .border(1.dp, CardBorder, RoundedCornerShape(14.dp)),
                            shape = RoundedCornerShape(14.dp),
                            colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
                            elevation = CardDefaults.cardElevation(0.dp)
                        ) {
                            Row(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .padding(14.dp),
                                verticalAlignment = Alignment.CenterVertically,
                                horizontalArrangement = Arrangement.spacedBy(12.dp)
                            ) {
                                // Avatar initials
                                Box(
                                    modifier = Modifier
                                        .size(42.dp)
                                        .clip(CircleShape)
                                        .background(Gray200),
                                    contentAlignment = Alignment.Center
                                ) {
                                    Text(
                                        initials,
                                        style = MaterialTheme.typography.titleSmall,
                                        fontWeight = FontWeight.Bold,
                                        color = Gray700
                                    )
                                }

                                // Name & NIM
                                Column(modifier = Modifier.weight(1f)) {
                                    Text(
                                        p.namaMahasiswa,
                                        style = MaterialTheme.typography.bodyMedium,
                                        fontWeight = FontWeight.Bold,
                                        color = NearBlack
                                    )
                                    Text(
                                        "NIM: ${p.nim}",
                                        style = MaterialTheme.typography.bodySmall,
                                        color = Gray500
                                    )
                                }

                                // Timestamp + badge
                                Column(
                                    horizontalAlignment = Alignment.End,
                                    verticalArrangement = Arrangement.spacedBy(6.dp)
                                ) {
                                    Text(
                                        "2 mnt lalu",
                                        style = MaterialTheme.typography.labelSmall,
                                        color = Gray500
                                    )
                                    Surface(
                                        shape = RoundedCornerShape(4.dp),
                                        color = Gray200
                                    ) {
                                        Text(
                                            "BERKAS BARU",
                                            modifier = Modifier.padding(horizontal = 6.dp, vertical = 3.dp),
                                            style = MaterialTheme.typography.labelSmall,
                                            color = Gray700,
                                            letterSpacing = 0.5.sp,
                                            fontWeight = FontWeight.Bold
                                        )
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
    }
}

// ─────────────────────────────────────────────────────────────────────────────
// Sub-composables
// ─────────────────────────────────────────────────────────────────────────────

@Composable
private fun StatCard(
    icon: ImageVector,
    label: String,
    value: String,
    iconTint: Color = NearBlack,
    modifier: Modifier = Modifier
) {
    Card(
        modifier = modifier
            .height(100.dp)
            .border(1.dp, CardBorder, RoundedCornerShape(14.dp)),
        shape = RoundedCornerShape(14.dp),
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
        elevation = CardDefaults.cardElevation(0.dp)
    ) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(14.dp),
            verticalArrangement = Arrangement.SpaceBetween
        ) {
            Icon(icon, contentDescription = null, modifier = Modifier.size(22.dp), tint = iconTint)
            Column {
                Text(label, style = MaterialTheme.typography.labelSmall, color = Gray500)
                Text(
                    value,
                    style = MaterialTheme.typography.headlineMedium,
                    fontWeight = FontWeight.ExtraBold,
                    color = NearBlack
                )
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
            .height(100.dp)
            .border(1.dp, CardBorder, RoundedCornerShape(14.dp)),
        shape = RoundedCornerShape(14.dp),
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
        elevation = CardDefaults.cardElevation(0.dp)
    ) {
        Column(
            modifier = Modifier.fillMaxSize().padding(14.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center
        ) {
            Icon(icon, contentDescription = label, modifier = Modifier.size(28.dp), tint = NearBlack)
            Spacer(Modifier.height(8.dp))
            Text(label, style = MaterialTheme.typography.bodySmall, fontWeight = FontWeight.Medium, color = NearBlack)
        }
    }
}
