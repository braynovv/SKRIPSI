package com.example.sipkitk.screens.admin

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.sipkitk.components.KpTopBar
import com.example.sipkitk.dummy.DummyData
import com.example.sipkitk.ui.theme.*

@Composable
fun AdminEditDosenScreen(dosenId: String, onBack: () -> Unit) {
    val existing     = DummyData.dosenList.find { it.id == dosenId }
    var nama         by remember { mutableStateOf(existing?.nama             ?: "") }
    var nip          by remember { mutableStateOf(existing?.nip              ?: "") }
    var bidang       by remember { mutableStateOf(existing?.bidangKeahlian   ?: "") }
    var kuota        by remember { mutableStateOf("${existing?.kuota ?: 5}") }

    Scaffold(
        topBar = { KpTopBar(title = if (dosenId.isEmpty()) "Tambah Dosen" else "Edit Dosen", onBackClick = onBack) },
        containerColor = MaterialTheme.colorScheme.background
    ) { padding ->
        Column(
            modifier = Modifier.padding(padding).verticalScroll(rememberScrollState()).padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(14.dp)
        ) {
            OutlinedTextField(
                value = nama, onValueChange = { nama = it },
                label = { Text("Nama Lengkap + Gelar") }, singleLine = true,
                modifier = Modifier.fillMaxWidth(), shape = RoundedCornerShape(12.dp)
            )
            OutlinedTextField(
                value = nip, onValueChange = { nip = it },
                label = { Text("NIP") }, singleLine = true,
                modifier = Modifier.fillMaxWidth(), shape = RoundedCornerShape(12.dp)
            )
            OutlinedTextField(
                value = bidang, onValueChange = { bidang = it },
                label = { Text("Bidang Keahlian") }, singleLine = true,
                modifier = Modifier.fillMaxWidth(), shape = RoundedCornerShape(12.dp)
            )
            OutlinedTextField(
                value = kuota, onValueChange = { kuota = it },
                label = { Text("Kuota Mahasiswa Bimbingan") }, singleLine = true,
                modifier = Modifier.fillMaxWidth(), shape = RoundedCornerShape(12.dp)
            )
            Spacer(Modifier.height(8.dp))
            Button(
                onClick = onBack,
                modifier = Modifier.fillMaxWidth().height(52.dp),
                shape = RoundedCornerShape(12.dp),
                colors = ButtonDefaults.buttonColors(containerColor = NearBlack)
            ) { Text("SIMPAN", fontWeight = FontWeight.Bold, letterSpacing = 1.sp) }
        }
    }
}
