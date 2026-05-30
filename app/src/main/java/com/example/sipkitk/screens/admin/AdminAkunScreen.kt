package com.example.sipkitk.screens.admin

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.sipkitk.dummy.DummyData
import com.example.sipkitk.screens.mahasiswa.AkunMenuCard
import com.example.sipkitk.screens.mahasiswa.AkunMenuItem
import com.example.sipkitk.ui.theme.*

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun AdminAkunScreen(onLogout: () -> Unit) {
    val user = DummyData.currentAdmin
    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Profil Admin", style = MaterialTheme.typography.titleLarge, fontWeight = FontWeight.Bold) },
                colors = TopAppBarDefaults.topAppBarColors(containerColor = MaterialTheme.colorScheme.surface)
            )
        },
        containerColor = MaterialTheme.colorScheme.background
    ) { padding ->
        Column(
            modifier = Modifier.padding(padding).verticalScroll(rememberScrollState()).padding(16.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Spacer(Modifier.height(16.dp))
            Box(
                modifier = Modifier.size(90.dp).clip(CircleShape).background(NearBlack),
                contentAlignment = Alignment.Center
            ) {
                Icon(Icons.Filled.AdminPanelSettings, null, tint = androidx.compose.ui.graphics.Color.White, modifier = Modifier.size(48.dp))
            }
            Spacer(Modifier.height(12.dp))
            Text(user.nama, style = MaterialTheme.typography.headlineSmall, fontWeight = FontWeight.Bold)
            Text("Administrator Sistem", style = MaterialTheme.typography.bodyMedium, color = Gray600)
            Spacer(Modifier.height(32.dp))
            AkunMenuCard {
                AkunMenuItem(Icons.Filled.Lock, "Ubah Kata Sandi")
                HorizontalDivider(color = CardBorder, modifier = Modifier.padding(horizontal = 16.dp))
                AkunMenuItem(Icons.Filled.Notifications, "Pengaturan Notifikasi")
                HorizontalDivider(color = CardBorder, modifier = Modifier.padding(horizontal = 16.dp))
                AkunMenuItem(Icons.Filled.Info, "Tentang Aplikasi")
                HorizontalDivider(color = CardBorder, modifier = Modifier.padding(horizontal = 16.dp))
                AkunMenuItem(Icons.Filled.Backup, "Backup Data")
            }
            Spacer(Modifier.height(24.dp))
            Button(
                onClick = onLogout,
                modifier = Modifier.fillMaxWidth().height(52.dp),
                shape = RoundedCornerShape(12.dp),
                colors = ButtonDefaults.buttonColors(containerColor = NearBlack)
            ) { Text("KELUAR", fontWeight = FontWeight.Bold, letterSpacing = 2.sp) }
        }
    }
}
