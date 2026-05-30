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
import com.example.sipkitk.screens.tendik.*

@Composable
fun TendikNavHost(onLogout: () -> Unit) {
    val navController = rememberNavController()
    val navBackStackEntry by navController.currentBackStackEntryAsState()
    val currentRoute = navBackStackEntry?.destination?.route

    val selectedTab = when {
        currentRoute == "tendik_dashboard"                             -> "tendik_dashboard"
        currentRoute == "tendik_riwayat"                               -> "tendik_riwayat"
        currentRoute == "tendik_antrean" || currentRoute?.startsWith("tendik_verifikasi") == true -> "tendik_antrean"
        currentRoute == "tendik_akun"                                  -> "tendik_akun"
        else                                                           -> "tendik_dashboard"
    }

    Scaffold(
        bottomBar = {
            NavigationBar(containerColor = MaterialTheme.colorScheme.surface) {
                listOf(
                    Triple("tendik_dashboard", "Dashboard", if (selectedTab == "tendik_dashboard") Icons.Filled.Home       else Icons.Outlined.Home),
                    Triple("tendik_riwayat",   "Riwayat",  if (selectedTab == "tendik_riwayat")   Icons.Filled.History    else Icons.Outlined.History),
                    Triple("tendik_antrean",   "Antrean",  if (selectedTab == "tendik_antrean")   Icons.Filled.Assignment else Icons.Outlined.Assignment),
                    Triple("tendik_akun",      "Akun",     if (selectedTab == "tendik_akun")      Icons.Filled.Person     else Icons.Outlined.Person),
                ).forEach { (route, label, icon) ->
                    NavigationBarItem(
                        selected = selectedTab == route,
                        onClick = {
                            navController.navigate(route) {
                                popUpTo("tendik_dashboard") { saveState = true }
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
            startDestination = "tendik_dashboard",
            modifier = Modifier.padding(padding)
        ) {
            composable("tendik_dashboard") { TendikDashboardScreen(onAntreanClick = { navController.navigate("tendik_antrean") }) }
            composable("tendik_riwayat")   { TendikRiwayatScreen() }
            composable("tendik_antrean")   {
                TendikAntreanScreen(onVerifikasiClick = { id -> navController.navigate("tendik_verifikasi/$id") })
            }
            composable("tendik_verifikasi/{id}") { backStackEntry ->
                val id = backStackEntry.arguments?.getString("id") ?: ""
                TendikVerifikasiScreen(pengajuanId = id, onBack = { navController.popBackStack() })
            }
            composable("tendik_akun") { TendikAkunScreen(onLogout = onLogout) }
        }
    }
}
