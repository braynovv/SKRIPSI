package com.example.sipkitk.components

import androidx.compose.foundation.layout.*
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material.icons.filled.Cancel
import androidx.compose.material.icons.filled.Pending
import androidx.compose.material.icons.filled.Schedule
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.example.sipkitk.dummy.NotifikasiItem
import com.example.sipkitk.dummy.TipeNotifikasi
import com.example.sipkitk.ui.theme.*

@Composable
fun NotificationCard(
    item: NotifikasiItem,
    modifier: Modifier = Modifier
) {
    val (icon, tint) = when (item.tipe) {
        TipeNotifikasi.DISETUJUI -> Icons.Filled.CheckCircle to StatusApproved
        TipeNotifikasi.DITOLAK   -> Icons.Filled.Cancel      to StatusRejected
        TipeNotifikasi.REVISI    -> Icons.Filled.Pending     to StatusRevision
        TipeNotifikasi.PROSES    -> Icons.Filled.Schedule    to StatusPending
    }
    Row(
        modifier = modifier
            .fillMaxWidth()
            .padding(vertical = 12.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Icon(
            imageVector = icon,
            contentDescription = null,
            tint = tint,
            modifier = Modifier.size(32.dp)
        )
        Spacer(Modifier.width(14.dp))
        Column(modifier = Modifier.weight(1f)) {
            Text(
                text = item.judul,
                style = MaterialTheme.typography.bodyMedium,
                fontWeight = FontWeight.SemiBold
            )
            Text(
                text = item.waktu,
                style = MaterialTheme.typography.bodySmall,
                color = Gray600
            )
        }
    }
    HorizontalDivider(color = CardBorder)
}

@Composable
fun NotificationCardCompact(
    title: String,
    subtitle: String,
    icon: ImageVector,
    iconTint: androidx.compose.ui.graphics.Color,
    modifier: Modifier = Modifier
) {
    Row(
        modifier = modifier
            .fillMaxWidth()
            .padding(vertical = 8.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Icon(imageVector = icon, contentDescription = null, tint = iconTint, modifier = Modifier.size(28.dp))
        Spacer(Modifier.width(12.dp))
        Column {
            Text(text = title,    style = MaterialTheme.typography.bodyMedium, fontWeight = FontWeight.Medium)
            Text(text = subtitle, style = MaterialTheme.typography.bodySmall,  color = Gray600)
        }
    }
}
