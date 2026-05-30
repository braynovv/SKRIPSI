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
import com.example.sipkitk.screens.koordinator.*

@Composable
fun KoordinatorNavHost(onLogout: () -> Unit) {
    val navController = rememberNavController()
    val navBackStackEntry by navController.currentBackStackEntryAsState()
    val currentRoute = navBackStackEntry?.destination?.route

    val selectedTab = when {
        currentRoute == "koord_dashboard"                                 -> "koord_dashboard"
        currentRoute == "koord_riwayat"                                   -> "koord_riwayat"
        currentRoute == "koord_antrean" || currentRoute?.startsWith("koord_detail") == true -> "koord_antrean"
        currentRoute == "koord_akun"                                      -> "koord_akun"
        else                                                              -> "koord_dashboard"
    }

    Scaffold(
        bottomBar = {
            NavigationBar(containerColor = MaterialTheme.colorScheme.surface) {
                listOf(
                    Triple("koord_dashboard", "Beranda",  if (selectedTab == "koord_dashboard") Icons.Filled.Home       else Icons.Outlined.Home),
                    Triple("koord_riwayat",   "Riwayat",  if (selectedTab == "koord_riwayat")   Icons.Filled.History    else Icons.Outlined.History),
                    Triple("koord_antrean",   "Antrean",  if (selectedTab == "koord_antrean")   Icons.Filled.Assignment else Icons.Outlined.Assignment),
                    Triple("koord_akun",      "Akun",     if (selectedTab == "koord_akun")      Icons.Filled.Person     else Icons.Outlined.Person),
                ).forEach { (route, label, icon) ->
                    NavigationBarItem(
                        selected = selectedTab == route,
                        onClick = {
                            navController.navigate(route) {
                                popUpTo("koord_dashboard") { saveState = true }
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
            startDestination = "koord_dashboard",
            modifier = Modifier.padding(padding)
        ) {
            composable("koord_dashboard") { KoordinatorDashboardScreen(onAntreanClick = { navController.navigate("koord_antrean") }) }
            composable("koord_riwayat")   { KoordinatorRiwayatScreen() }
            composable("koord_antrean")   {
                KoordinatorAntreanScreen(onDetailClick = { id -> navController.navigate("koord_detail/$id") })
            }
            composable("koord_detail/{id}") { backStackEntry ->
                val id = backStackEntry.arguments?.getString("id") ?: ""
                KoordinatorDetailScreen(pengajuanId = id, onBack = { navController.popBackStack() })
            }
            composable("koord_akun") { KoordinatorAkunScreen(onLogout = onLogout) }
        }
    }
}
