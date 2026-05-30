package com.example.sipkitk.screens.mahasiswa

import androidx.compose.foundation.background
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
import androidx.compose.ui.draw.clip
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.sipkitk.components.KpTopBar
import com.example.sipkitk.dummy.DummyData
import com.example.sipkitk.ui.theme.*

@Composable
fun MahasiswaUploadBerkasScreen(onBack: () -> Unit) {
    val berkasList = DummyData.berkasUploadList
    val uploadedState = remember { mutableStateListOf(false, false, false) }

    Scaffold(
        topBar = { KpTopBar(title = "Upload Berkas", onBackClick = onBack) },
        containerColor = MaterialTheme.colorScheme.background
    ) { padding ->
        Column(
            modifier = Modifier
                .padding(padding)
                .verticalScroll(rememberScrollState())
                .padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            berkasList.forEachIndexed { index, berkas ->
                Card(
                    shape = RoundedCornerShape(16.dp),
                    colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
                    elevation = CardDefaults.cardElevation(0.dp),
                    modifier = Modifier.border(1.dp, CardBorder, RoundedCornerShape(16.dp))
                ) {
                    Column(modifier = Modifier.padding(16.dp)) {
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.SpaceBetween,
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Column(modifier = Modifier.weight(1f)) {
                                Text(berkas.nama, style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.SemiBold)
                                Text("Format: ${berkas.format} (${berkas.ukuran})", style = MaterialTheme.typography.bodySmall, color = Gray600)
                            }
                            Icon(
                                imageVector = when (index) {
                                    0    -> Icons.Filled.Assignment
                                    1    -> Icons.Filled.School
                                    else -> Icons.Filled.Description
                                },
                                contentDescription = null,
                                tint = Gray500,
                                modifier = Modifier.size(24.dp)
                            )
                        }
                        Spacer(Modifier.height(12.dp))

                        if (uploadedState[index]) {
                            // Already selected
                            Row(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .clip(RoundedCornerShape(8.dp))
                                    .background(StatusApprovedContainer)
                                    .padding(12.dp),
                                verticalAlignment = Alignment.CenterVertically,
                                horizontalArrangement = Arrangement.spacedBy(8.dp)
                            ) {
                                Icon(Icons.Filled.CheckCircle, null, tint = StatusApproved, modifier = Modifier.size(20.dp))
                                Text("File dipilih", style = MaterialTheme.typography.bodySmall, color = StatusApproved)
                                Spacer(Modifier.weight(1f))
                                TextButton(onClick = { uploadedState[index] = false }, contentPadding = PaddingValues(0.dp)) {
                                    Text("Hapus", style = MaterialTheme.typography.labelSmall, color = StatusRejected)
                                }
                            }
                        } else {
                            // Upload area (dashed)
                            Box(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .clip(RoundedCornerShape(10.dp))
                                    .background(Gray100)
                                    .border(1.5.dp, Gray300, RoundedCornerShape(10.dp))
                                    .padding(vertical = 28.dp),
                                contentAlignment = Alignment.Center
                            ) {
                                Column(horizontalAlignment = Alignment.CenterHorizontally, verticalArrangement = Arrangement.spacedBy(6.dp)) {
                                    Icon(Icons.Filled.CloudUpload, null, tint = Gray500, modifier = Modifier.size(32.dp))
                                    Text("Pilih File", style = MaterialTheme.typography.bodyMedium, color = Gray600)
                                }
                            }
                        }

                        Spacer(Modifier.height(10.dp))
                        OutlinedButton(
                            onClick = { uploadedState[index] = !uploadedState[index] },
                            modifier = Modifier.fillMaxWidth(),
                            shape = RoundedCornerShape(10.dp)
                        ) {
                            Icon(if (uploadedState[index]) Icons.Filled.Refresh else Icons.Filled.Upload, null, modifier = Modifier.size(16.dp))
                            Spacer(Modifier.width(6.dp))
                            Text(if (uploadedState[index]) "Ganti File" else "Pilih File")
                        }
                    }
                }
            }

            Spacer(Modifier.height(8.dp))
            Button(
                onClick = onBack,
                modifier = Modifier.fillMaxWidth().height(52.dp),
                shape = RoundedCornerShape(12.dp),
                colors = ButtonDefaults.buttonColors(containerColor = NearBlack)
            ) {
                Text("SIMPAN", fontWeight = FontWeight.Bold, letterSpacing = 1.sp)
            }
        }
    }
}
