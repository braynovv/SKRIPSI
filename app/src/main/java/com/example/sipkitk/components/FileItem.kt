package com.example.sipkitk.components

import androidx.compose.foundation.border
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.PictureAsPdf
import androidx.compose.material.icons.filled.Visibility
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.sipkitk.dummy.BerkasItem
import com.example.sipkitk.ui.theme.CardBorder
import com.example.sipkitk.ui.theme.Gray600
import com.example.sipkitk.ui.theme.NearBlack

@Composable
fun FileItem(
    berkas: BerkasItem,
    modifier: Modifier = Modifier,
    showViewButton: Boolean = false,
    onView: () -> Unit = {}
) {
    Card(
        modifier = modifier.border(1.dp, CardBorder, RoundedCornerShape(12.dp)),
        shape = RoundedCornerShape(12.dp),
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
        elevation = CardDefaults.cardElevation(0.dp)
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 16.dp, vertical = 12.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Icon(
                imageVector = Icons.Filled.PictureAsPdf,
                contentDescription = null,
                tint = NearBlack,
                modifier = Modifier.size(28.dp)
            )
            Spacer(Modifier.width(12.dp))
            Column(modifier = Modifier.weight(1f)) {
                Text(
                    text = berkas.nama,
                    style = MaterialTheme.typography.bodyMedium,
                    color = NearBlack
                )
                Text(
                    text = if (berkas.sudahUpload) "Uploaded: ${berkas.tanggalUpload}" else "${berkas.format} (${berkas.ukuran})",
                    style = MaterialTheme.typography.bodySmall,
                    color = Gray600
                )
            }
            if (showViewButton) {
                IconButton(onClick = onView) {
                    Icon(
                        imageVector = Icons.Filled.Visibility,
                        contentDescription = "Lihat",
                        tint = Gray600
                    )
                }
            }
        }
    }
}
