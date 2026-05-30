package com.example.sipkitk.screens.mahasiswa

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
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
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.sipkitk.dummy.DummyData
import com.example.sipkitk.ui.theme.*

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun MahasiswaAkunScreen(onLogout: () -> Unit) {
    val user = DummyData.currentMahasiswa

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Profil", style = MaterialTheme.typography.titleLarge, fontWeight = FontWeight.Bold) },
                colors = TopAppBarDefaults.topAppBarColors(containerColor = MaterialTheme.colorScheme.surface)
            )
        },
        containerColor = MaterialTheme.colorScheme.background
    ) { padding ->
        Column(
            modifier = Modifier
                .padding(padding)
                .verticalScroll(rememberScrollState())
                .padding(16.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Spacer(Modifier.height(16.dp))
            // ── Avatar ────────────────────────────────────────────────────────
            Box(
                modifier = Modifier
                    .size(90.dp)
                    .clip(CircleShape)
                    .background(Gray200),
                contentAlignment = Alignment.Center
            ) {
                Icon(Icons.Filled.Person, null, tint = Gray500, modifier = Modifier.size(52.dp))
            }
            Spacer(Modifier.height(12.dp))
            Text(user.nama, style = MaterialTheme.typography.headlineSmall, fontWeight = FontWeight.Bold)
            Text(user.nim ?: "-", style = MaterialTheme.typography.bodyMedium, color = Gray600)
            Text(user.prodi ?: "-", style = MaterialTheme.typography.bodySmall, color = Gray500)
            Spacer(Modifier.height(32.dp))

            // ── Menu ──────────────────────────────────────────────────────────
            AkunMenuCard {
                AkunMenuItem(Icons.Filled.Lock,          "Ubah Kata Sandi")
                HorizontalDivider(color = CardBorder, modifier = Modifier.padding(horizontal = 16.dp))
                AkunMenuItem(Icons.Filled.Notifications, "Pengaturan Notifikasi")
                HorizontalDivider(color = CardBorder, modifier = Modifier.padding(horizontal = 16.dp))
                AkunMenuItem(Icons.Filled.Info,          "Tentang Aplikasi")
            }

            Spacer(Modifier.height(24.dp))
            Button(
                onClick = onLogout,
                modifier = Modifier.fillMaxWidth().height(52.dp),
                shape = RoundedCornerShape(12.dp),
                colors = ButtonDefaults.buttonColors(containerColor = NearBlack)
            ) {
                Text("KELUAR", fontWeight = FontWeight.Bold, letterSpacing = 2.sp)
            }
        }
    }
}

@Composable
fun AkunMenuCard(content: @Composable ColumnScope.() -> Unit) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .border(1.dp, CardBorder, RoundedCornerShape(16.dp)),
        shape = RoundedCornerShape(16.dp),
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
        elevation = CardDefaults.cardElevation(0.dp)
    ) {
        Column(content = content)
    }
}

@Composable
fun AkunMenuItem(icon: ImageVector, label: String, onClick: () -> Unit = {}) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .clickable(onClick = onClick)
            .padding(horizontal = 16.dp, vertical = 16.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Box(
            modifier = Modifier
                .size(36.dp)
                .clip(RoundedCornerShape(8.dp))
                .background(Gray100),
            contentAlignment = Alignment.Center
        ) {
            Icon(icon, null, tint = Gray700, modifier = Modifier.size(20.dp))
        }
        Spacer(Modifier.width(14.dp))
        Text(label, style = MaterialTheme.typography.bodyMedium, modifier = Modifier.weight(1f))
        Icon(Icons.Filled.ChevronRight, null, tint = Gray400, modifier = Modifier.size(20.dp))
    }
}
