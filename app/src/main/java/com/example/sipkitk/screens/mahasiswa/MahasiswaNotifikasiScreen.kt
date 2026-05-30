package com.example.sipkitk.screens.mahasiswa

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.example.sipkitk.components.KpTopBar
import com.example.sipkitk.components.NotificationCard
import com.example.sipkitk.dummy.DummyData

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun MahasiswaNotifikasiScreen(onBack: () -> Unit) {
    val notifs = DummyData.notifikasiList

    Scaffold(
        topBar = { KpTopBar(title = "Notifikasi", onBackClick = onBack) },
        containerColor = MaterialTheme.colorScheme.background
    ) { padding ->
        LazyColumn(
            modifier = Modifier.padding(padding).padding(horizontal = 16.dp),
            contentPadding = PaddingValues(vertical = 16.dp)
        ) {
            items(notifs) { notif ->
                NotificationCard(item = notif)
            }
        }
    }
}
