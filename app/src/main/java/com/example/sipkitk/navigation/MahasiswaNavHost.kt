package com.example.sipkitk.navigation

import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material.icons.outlined.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import com.example.sipkitk.screens.mahasiswa.*

@Composable
fun MahasiswaNavHost(onLogout: () -> Unit) {
    val navController = rememberNavController()
    val navBackStackEntry by navController.currentBackStackEntryAsState()
    val currentRoute = navBackStackEntry?.destination?.route

    // Map detail routes back to their parent tab
    val selectedTab = when {
        currentRoute == "mhs_dashboard" || currentRoute == "mhs_notifikasi" -> "mhs_dashboard"
        currentRoute == "mhs_pendaftaran"                             -> "mhs_pendaftaran"
        currentRoute == "mhs_status"      || currentRoute == "mhs_detail"   -> "mhs_status"
        currentRoute == "mhs_akun"                                           -> "mhs_akun"
        else                                                                 -> "mhs_dashboard"
    }

    Scaffold(
        bottomBar = {
            NavigationBar(containerColor = MaterialTheme.colorScheme.surface) {
                listOf(
                    Triple("mhs_dashboard",   "Dashboard",    if (selectedTab == "mhs_dashboard")   Icons.Filled.Home        else Icons.Outlined.Home),
                    Triple("mhs_pendaftaran", "Pendaftaran",  if (selectedTab == "mhs_pendaftaran") Icons.Filled.Edit        else Icons.Outlined.Edit),
                    Triple("mhs_status",      "Status",       if (selectedTab == "mhs_status")      Icons.Filled.Description else Icons.Outlined.Description),
                    Triple("mhs_akun",        "Akun",         if (selectedTab == "mhs_akun")        Icons.Filled.Person      else Icons.Outlined.Person),
                ).forEach { (route, label, icon) ->
                    NavigationBarItem(
                        selected = selectedTab == route,
                        onClick = {
                            navController.navigate(route) {
                                popUpTo("mhs_dashboard") { saveState = true }
                                launchSingleTop = true
                                restoreState = true
                            }
                        },
                        icon = { Icon(icon, contentDescription = label) },
                        label = { Text(label, style = MaterialTheme.typography.labelSmall) },
                        colors = NavigationBarItemDefaults.colors(
                            selectedIconColor   = MaterialTheme.colorScheme.onSurface,
                            unselectedIconColor = MaterialTheme.colorScheme.onSurfaceVariant,
                            indicatorColor      = MaterialTheme.colorScheme.primaryContainer
                        )
                    )
                }
            }
        }
    ) { padding ->
        NavHost(
            navController = navController,
            startDestination = "mhs_dashboard",
            modifier = Modifier.padding(padding)
        ) {
            composable("mhs_dashboard")   { MahasiswaDashboardScreen(onNotifClick = { navController.navigate("mhs_notifikasi") }) }
            composable("mhs_pendaftaran") { MahasiswaPendaftaranScreen(onLanjut = { navController.navigate("mhs_status") }) }
            composable("mhs_status")      { MahasiswaStatusScreen(onDetailClick = { navController.navigate("mhs_detail") }) }
            composable("mhs_detail")      {
                MahasiswaDetailPengajuanScreen(
                    onBack = { navController.popBackStack() },
                    onAjukanUlang = {
                        navController.navigate("mhs_pendaftaran") {
                            popUpTo("mhs_dashboard") { saveState = false }
                        }
                    }
                )
            }
            composable("mhs_notifikasi")  { MahasiswaNotifikasiScreen(onBack = { navController.popBackStack() }) }
            composable("mhs_akun")        { MahasiswaAkunScreen(onLogout = onLogout) }
        }
    }
}
