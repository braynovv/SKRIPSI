package com.example.sipkitk.screens.koordinator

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
fun KoordinatorDashboardScreen(onAntreanClick: () -> Unit) {
    val user    = DummyData.currentKoordinator
    val antrean = DummyData.antreanKoordinator
    val riwayat = DummyData.riwayatKoordinatorList

    val totalMenunggu   = antrean.size
    val totalDisetujui  = riwayat.count { it.status == StatusPengajuan.DISETUJUI }
    val totalDitolak    = riwayat.count { it.status == StatusPengajuan.DITOLAK_KOORDINATOR }
    val totalKpAktif    = 63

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
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    text = "Halo, ${user.nama}",
                    style = MaterialTheme.typography.headlineSmall,
                    fontWeight = FontWeight.ExtraBold,
                    color = NearBlack
                )
                IconButton(onClick = {}) {
                    Icon(
                        Icons.Outlined.Notifications,
                        contentDescription = "Notifikasi",
                        tint = NearBlack,
                        modifier = Modifier.size(24.dp)
                    )
                }
            }

            // ── Ringkasan Persetujuan ─────────────────────────────────────────
            Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
                Text(
                    "Ringkasan Persetujuan",
                    style = MaterialTheme.typography.titleMedium,
                    fontWeight = FontWeight.Bold,
                    color = NearBlack
                )

                // Row 1
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    RingkasanCard(
                        label = "MENUNGGU\nPERSETUJUAN",
                        value = "$totalMenunggu",
                        isDark = false,
                        modifier = Modifier.weight(1f)
                    )
                    RingkasanCard(
                        label = "DISETUJUI",
                        value = "$totalDisetujui",
                        isDark = false,
                        modifier = Modifier.weight(1f)
                    )
                }

                // Row 2
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    RingkasanCard(
                        label = "DITOLAK",
                        value = "$totalDitolak",
                        isDark = false,
                        modifier = Modifier.weight(1f)
                    )
                    RingkasanCard(
                        label = "TOTAL KP AKTIF",
                        value = "$totalKpAktif",
                        isDark = true,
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
                        icon = Icons.Outlined.Description,
                        label = "List Persetujuan",
                        modifier = Modifier.weight(1f),
                        onClick = onAntreanClick
                    )
                    QuickMenuCard(
                        icon = Icons.Outlined.History,
                        label = "Riwayat",
                        modifier = Modifier.weight(1f),
                        onClick = {}
                    )
                }
            }

            // ── Pembaruan Status ──────────────────────────────────────────────
            Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text(
                        "Pembaruan Status",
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
                        "Belum ada pembaruan status.",
                        style = MaterialTheme.typography.bodySmall,
                        color = Gray500
                    )
                } else {
                    antrean.take(3).forEach { p ->
                        Card(
                            onClick = onAntreanClick,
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
                                // Person icon in rounded square
                                Box(
                                    modifier = Modifier
                                        .size(44.dp)
                                        .clip(RoundedCornerShape(10.dp))
                                        .background(Gray100),
                                    contentAlignment = Alignment.Center
                                ) {
                                    Icon(
                                        Icons.Outlined.Person,
                                        contentDescription = null,
                                        modifier = Modifier.size(24.dp),
                                        tint = Gray500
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

                                // Status + chevron
                                Row(
                                    verticalAlignment = Alignment.CenterVertically,
                                    horizontalArrangement = Arrangement.spacedBy(4.dp)
                                ) {
                                    Text(
                                        "Lulus Tendik",
                                        style = MaterialTheme.typography.labelSmall,
                                        color = Gray600,
                                        fontWeight = FontWeight.Medium
                                    )
                                    Icon(
                                        Icons.Filled.ChevronRight,
                                        contentDescription = null,
                                        modifier = Modifier.size(18.dp),
                                        tint = Gray400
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

// ─────────────────────────────────────────────────────────────────────────────
// Sub-composables
// ─────────────────────────────────────────────────────────────────────────────

@Composable
private fun RingkasanCard(
    label: String,
    value: String,
    isDark: Boolean,
    modifier: Modifier = Modifier
) {
    val bgColor   = if (isDark) NearBlack else MaterialTheme.colorScheme.surface
    val labelColor = if (isDark) Gray400 else Gray500
    val valueColor = if (isDark) Color.White else NearBlack
    val borderMod  = if (isDark) Modifier
    else Modifier.border(1.dp, CardBorder, RoundedCornerShape(14.dp))

    Card(
        modifier = modifier
            .height(120.dp)
            .then(borderMod),
        shape = RoundedCornerShape(14.dp),
        colors = CardDefaults.cardColors(containerColor = bgColor),
        elevation = CardDefaults.cardElevation(0.dp)
    ) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(16.dp),
            verticalArrangement = Arrangement.SpaceBetween
        ) {
            Text(
                text = label,
                style = MaterialTheme.typography.labelSmall,
                color = labelColor,
                letterSpacing = 0.5.sp,
                lineHeight = 16.sp
            )
            Text(
                text = value,
                style = MaterialTheme.typography.headlineLarge,
                fontWeight = FontWeight.ExtraBold,
                color = valueColor
            )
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
            Text(
                label,
                style = MaterialTheme.typography.bodySmall,
                fontWeight = FontWeight.Medium,
                color = NearBlack
            )
        }
    }
}
