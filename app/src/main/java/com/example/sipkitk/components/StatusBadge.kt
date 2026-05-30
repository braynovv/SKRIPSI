package com.example.sipkitk.components

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.sipkitk.dummy.StatusPengajuan
import com.example.sipkitk.ui.theme.*

data class BadgeConfig(
    val text: String,
    val textColor: Color,
    val bgColor: Color
)

fun statusBadgeConfig(status: StatusPengajuan): BadgeConfig = when (status) {
    StatusPengajuan.DISETUJUI,
    StatusPengajuan.LOLOS_VERIFIKASI -> BadgeConfig("SETUJU",       StatusApproved, StatusApprovedContainer)
    StatusPengajuan.DITOLAK_TENDIK,
    StatusPengajuan.DITOLAK_KOORDINATOR -> BadgeConfig("DITOLAK",   StatusRejected, StatusRejectedContainer)
    StatusPengajuan.REVISI           -> BadgeConfig("REVISI",        StatusRevision, StatusRevisionContainer)
    StatusPengajuan.MENUNGGU,
    StatusPengajuan.VERIFIKASI_TENDIK -> BadgeConfig("MENUNGGU",    StatusPending, StatusPendingContainer)
}

@Composable
fun StatusBadge(
    status: StatusPengajuan,
    modifier: Modifier = Modifier
) {
    val cfg = statusBadgeConfig(status)
    Box(
        modifier = modifier
            .background(cfg.bgColor, RoundedCornerShape(50))
            .padding(horizontal = 12.dp, vertical = 4.dp),
        contentAlignment = Alignment.Center
    ) {
        Text(
            text = cfg.text,
            color = cfg.textColor,
            fontSize = 11.sp,
            fontWeight = FontWeight.SemiBold,
            letterSpacing = 0.5.sp
        )
    }
}

@Composable
fun StatusBadgeText(
    text: String,
    textColor: Color,
    bgColor: Color,
    modifier: Modifier = Modifier
) {
    Box(
        modifier = modifier
            .background(bgColor, RoundedCornerShape(50))
            .padding(horizontal = 12.dp, vertical = 4.dp),
        contentAlignment = Alignment.Center
    ) {
        Text(
            text = text,
            color = textColor,
            fontSize = 11.sp,
            fontWeight = FontWeight.SemiBold
        )
    }
}

@Preview
@Composable
private fun StatusBadgePreview() {
    Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
        StatusBadge(StatusPengajuan.DISETUJUI)
        StatusBadge(StatusPengajuan.DITOLAK_TENDIK)
        StatusBadge(StatusPengajuan.REVISI)
        StatusBadge(StatusPengajuan.MENUNGGU)
    }
}
