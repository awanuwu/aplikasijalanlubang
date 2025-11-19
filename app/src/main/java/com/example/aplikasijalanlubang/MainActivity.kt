// File: MainActivity.kt
package com.example.aplikasijalanlubang

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import com.example.aplikasijalanlubang.ui.theme.AppBottomNavigationBar
// Semua import ini sekarang sudah benar dan konsisten:
import com.example.aplikasijalanlubang.ui.theme.JalanLubangTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            // Panggilan tema sekarang benar
            JalanLubangTheme {
                Surface(
                    modifier = Modifier.fillMaxSize(),
                    color = MaterialTheme.colorScheme.background
                ) {
                    JalanLubangApp()
                }
            }
        }
    }
}

// Enum untuk mendefinisikan rute/Screen
sealed class Screen(val route: String) {
    object Beranda : Screen("beranda")
    object Laporan : Screen("laporan")
    object Profil : Screen("profil")
    object BuatLaporan : Screen("buat_laporan")
}

@Composable
fun JalanLubangApp() {
    val navController = rememberNavController()
    val navBackStackEntry by navController.currentBackStackEntryAsState()
    val currentRoute = navBackStackEntry?.destination?.route

    // Tentukan apakah Bottom Bar harus ditampilkan
    val showBottomBar = currentRoute in listOf(Screen.Beranda.route, Screen.Laporan.route, Screen.Profil.route)

    Scaffold(
        bottomBar = {
            if (showBottomBar) {
                AppBottomNavigationBar(navController = navController)
            }
        }
    ) { paddingValues ->
        NavHost(
            navController = navController,
            startDestination = Screen.Beranda.route,
            modifier = Modifier.padding(paddingValues)
        ) {
            composable(Screen.Beranda.route) {
                // Pastikan MainDashboardScreen() diimpor atau berada di paket yang sama
                MainDashboardScreen(navController = navController)
            }
            composable(Screen.Laporan.route) {
                Text("Laporan Saya Screen") // Placeholder
            }
            composable(Screen.Profil.route) {
                ProfileScreen() // Pastikan ProfileScreen() diimpor atau berada di paket yang sama
            }
            composable(Screen.BuatLaporan.route) {
                Text("Buat Laporan Baru Screen") // Placeholder
            }
        }
    }
}