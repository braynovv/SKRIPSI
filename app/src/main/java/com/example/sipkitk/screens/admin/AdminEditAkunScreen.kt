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

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun AdminEditAkunScreen(userId: String, onBack: () -> Unit) {
    val existingUser = DummyData.userAkunList.find { it.id == userId }
    var nama     by remember { mutableStateOf(existingUser?.nama    ?: "") }
    var email    by remember { mutableStateOf(existingUser?.email   ?: "") }
    var nimNip   by remember { mutableStateOf(existingUser?.nim ?: existingUser?.nip ?: "") }
    var role     by remember { mutableStateOf(existingUser?.role    ?: "Mahasiswa") }
    var expanded by remember { mutableStateOf(false) }
    val roles    = listOf("Mahasiswa", "Tenaga Kependidikan", "Koordinator KP")

    Scaffold(
        topBar = { KpTopBar(title = "Edit Akun", onBackClick = onBack) },
        containerColor = MaterialTheme.colorScheme.background
    ) { padding ->
        Column(
            modifier = Modifier.padding(padding).verticalScroll(rememberScrollState()).padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(14.dp)
        ) {
            OutlinedTextField(
                value = nama, onValueChange = { nama = it },
                label = { Text("Nama Lengkap") }, singleLine = true,
                modifier = Modifier.fillMaxWidth(), shape = RoundedCornerShape(12.dp)
            )
            OutlinedTextField(
                value = email, onValueChange = { email = it },
                label = { Text("Email") }, singleLine = true,
                modifier = Modifier.fillMaxWidth(), shape = RoundedCornerShape(12.dp)
            )
            ExposedDropdownMenuBox(expanded = expanded, onExpandedChange = { expanded = it }) {
                OutlinedTextField(
                    value = role, onValueChange = {}, readOnly = true,
                    label = { Text("Role") },
                    trailingIcon = { ExposedDropdownMenuDefaults.TrailingIcon(expanded) },
                    modifier = Modifier.fillMaxWidth().menuAnchor(),
                    shape = RoundedCornerShape(12.dp)
                )
                ExposedDropdownMenu(expanded = expanded, onDismissRequest = { expanded = false }) {
                    roles.forEach { r ->
                        DropdownMenuItem(text = { Text(r) }, onClick = { role = r; expanded = false })
                    }
                }
            }
            OutlinedTextField(
                value = nimNip, onValueChange = { nimNip = it },
                label = { Text(if (role == "Mahasiswa") "NIM" else "NIP") },
                singleLine = true, modifier = Modifier.fillMaxWidth(), shape = RoundedCornerShape(12.dp)
            )
            Spacer(Modifier.height(8.dp))
            Button(
                onClick = onBack,
                modifier = Modifier.fillMaxWidth().height(52.dp),
                shape = RoundedCornerShape(12.dp),
                colors = ButtonDefaults.buttonColors(containerColor = NearBlack)
            ) { Text("SIMPAN PERUBAHAN", fontWeight = FontWeight.Bold, letterSpacing = 1.sp) }
            OutlinedButton(
                onClick = onBack,
                modifier = Modifier.fillMaxWidth().height(52.dp),
                shape = RoundedCornerShape(12.dp),
                colors = ButtonDefaults.outlinedButtonColors(contentColor = StatusRejected),
                border = ButtonDefaults.outlinedButtonBorder.copy(brush = androidx.compose.ui.graphics.SolidColor(StatusRejected))
            ) { Text("HAPUS AKUN", fontWeight = FontWeight.SemiBold) }
        }
    }
}
