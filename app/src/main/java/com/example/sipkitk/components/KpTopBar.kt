package com.example.sipkitk.components

import androidx.compose.foundation.layout.*
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.Menu
import androidx.compose.material.icons.filled.Notifications
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material.icons.filled.MoreVert
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun KpTopBar(
    title: String,
    onMenuClick: (() -> Unit)? = null,
    onBackClick: (() -> Unit)? = null,
    onNotifClick: (() -> Unit)? = null,
    onMoreClick: (() -> Unit)? = null,
    onAddClick: (() -> Unit)? = null,
) {
    TopAppBar(
        title = {
            Text(
                text = title,
                style = MaterialTheme.typography.titleLarge,
                fontWeight = FontWeight.Bold
            )
        },
        navigationIcon = {
            when {
                onBackClick != null -> IconButton(onClick = onBackClick) {
                    Icon(Icons.Filled.ArrowBack, contentDescription = "Kembali")
                }
                onMenuClick != null -> IconButton(onClick = onMenuClick) {
                    Icon(Icons.Filled.Menu, contentDescription = "Menu")
                }
            }
        },
        actions = {
            onNotifClick?.let {
                IconButton(onClick = it) {
                    Icon(Icons.Filled.Notifications, contentDescription = "Notifikasi")
                }
            }
            onMoreClick?.let {
                IconButton(onClick = it) {
                    Icon(Icons.Filled.MoreVert, contentDescription = "Opsi")
                }
            }
            onAddClick?.let {
                IconButton(onClick = it) {
                    Icon(
                        imageVector = Icons.Filled.Add,
                        contentDescription = "Tambah"
                    )
                }
            }
        },
        colors = TopAppBarDefaults.topAppBarColors(
            containerColor = MaterialTheme.colorScheme.surface
        )
    )
}
