package com.example.sipkitk.navigation

import androidx.compose.runtime.Composable
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.sipkitk.screens.LoginScreen

@Composable
fun AppNavHost() {
    val navController = rememberNavController()

    NavHost(
        navController = navController,
        startDestination = "login"
    ) {
        composable("login") {
            LoginScreen(
                onLogin = { role ->
                    navController.navigate(role) {
                        popUpTo("login") { inclusive = true }
                    }
                }
            )
        }
        composable("mahasiswa") {
            MahasiswaNavHost(onLogout = {
                navController.navigate("login") { popUpTo(0) { inclusive = true } }
            })
        }
        composable("tendik") {
            TendikNavHost(onLogout = {
                navController.navigate("login") { popUpTo(0) { inclusive = true } }
            })
        }
        composable("koordinator") {
            KoordinatorNavHost(onLogout = {
                navController.navigate("login") { popUpTo(0) { inclusive = true } }
            })
        }
        composable("admin") {
            AdminNavHost(onLogout = {
                navController.navigate("login") { popUpTo(0) { inclusive = true } }
            })
        }
    }
}
