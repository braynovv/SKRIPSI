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
import com.example.sipkitk.screens.admin.*

@Composable
fun AdminNavHost(onLogout: () -> Unit) {
    val navController = rememberNavController()
    val navBackStackEntry by navController.currentBackStackEntryAsState()
    val currentRoute = navBackStackEntry?.destination?.route

    val selectedTab = when {
        currentRoute == "admin_dashboard"                                     -> "admin_dashboard"
        currentRoute == "admin_list_akun"  || currentRoute == "admin_tambah_akun"
                || currentRoute?.startsWith("admin_edit_akun") == true       -> "admin_list_akun"
        currentRoute == "admin_list_dosen" || currentRoute?.startsWith("admin_edit_dosen") == true -> "admin_list_dosen"
        currentRoute == "admin_akun"                                         -> "admin_akun"
        else                                                                  -> "admin_dashboard"
    }

    Scaffold(
        bottomBar = {
            NavigationBar(containerColor = MaterialTheme.colorScheme.surface) {
                listOf(
                    Triple("admin_dashboard",  "Dashboard",   if (selectedTab == "admin_dashboard")  Icons.Filled.Home      else Icons.Outlined.Home),
                    Triple("admin_list_akun",  "List Akun",   if (selectedTab == "admin_list_akun")  Icons.Filled.Group     else Icons.Outlined.Group),
                    Triple("admin_list_dosen", "List Dosen",  if (selectedTab == "admin_list_dosen") Icons.Filled.School    else Icons.Outlined.School),
                    Triple("admin_akun",       "Akun",        if (selectedTab == "admin_akun")       Icons.Filled.Person    else Icons.Outlined.Person),
                ).forEach { (route, label, icon) ->
                    NavigationBarItem(
                        selected = selectedTab == route,
                        onClick = {
                            navController.navigate(route) {
                                popUpTo("admin_dashboard") { saveState = true }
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
            startDestination = "admin_dashboard",
            modifier = Modifier.padding(padding)
        ) {
            composable("admin_dashboard")   { AdminDashboardScreen() }
            composable("admin_list_akun")   {
                AdminListAkunScreen(
                    onTambah   = { navController.navigate("admin_tambah_akun") },
                    onEdit     = { id -> navController.navigate("admin_edit_akun/$id") }
                )
            }
            composable("admin_tambah_akun") { AdminTambahAkunScreen(onBack = { navController.popBackStack() }) }
            composable("admin_edit_akun/{id}") { backStack ->
                AdminEditAkunScreen(userId = backStack.arguments?.getString("id") ?: "", onBack = { navController.popBackStack() })
            }
            composable("admin_list_dosen")  {
                AdminListDosenScreen(
                    onEdit = { id -> navController.navigate("admin_edit_dosen/$id") }
                )
            }
            composable("admin_edit_dosen/{id}") { backStack ->
                AdminEditDosenScreen(dosenId = backStack.arguments?.getString("id") ?: "", onBack = { navController.popBackStack() })
            }
            composable("admin_akun") { AdminAkunScreen(onLogout = onLogout) }
        }
    }
}
