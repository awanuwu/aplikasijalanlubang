package com.example.aplikasijalanlubang

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import com.example.aplikasijalanlubang.ui.theme.AppBottomNavigationBar
import com.example.aplikasijalanlubang.ui.theme.JalanLubangTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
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
    object Login : Screen("login")
    object SignUp : Screen("signup")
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

    // Bottom Bar tidak ditampilkan di halaman Login dan SignUp
    val showBottomBar = currentRoute !in listOf(Screen.Login.route, Screen.SignUp.route)

    Scaffold(
        bottomBar = {
            if (showBottomBar) {
                AppBottomNavigationBar(navController = navController)
            }
        }
    ) { paddingValues ->
        NavHost(
            navController = navController,
            startDestination = Screen.Login.route, // Mulai dari Login
            modifier = Modifier.padding(paddingValues)
        ) {
            // Halaman Login
            composable(Screen.Login.route) {
                LoginScreen(
                    onLoginSuccess = {
                        navController.navigate(Screen.Beranda.route) {
                            popUpTo(Screen.Login.route) { inclusive = true }
                        }
                    },
                    onNavigateToSignUp = {
                        navController.navigate(Screen.SignUp.route)
                    }
                )
            }

            // Halaman Daftar (Sign Up)
            composable(Screen.SignUp.route) {
                SignUpScreen(
                    onSignUpSuccess = {
                        // Setelah daftar sukses, masuk ke beranda
                        navController.navigate(Screen.Beranda.route) {
                            popUpTo(Screen.SignUp.route) { inclusive = true }
                            popUpTo(Screen.Login.route) { inclusive = true }
                        }
                    },
                    onNavigateToLogin = {
                        navController.popBackStack() // Kembali ke login
                    }
                )
            }

            composable(Screen.Beranda.route) {
                MainDashboardScreen(navController = navController)
            }
            composable(Screen.Laporan.route) {
                MyReportScreen(navController = navController)
            }
            composable(Screen.Profil.route) {
                ProfileScreen(onLogout = {
                    navController.navigate(Screen.Login.route) {
                        // Menghapus semua tumpukan navigasi sebelumnya agar tombol back keluar dari app
                        popUpTo(0) { inclusive = true }
                    }
                })
            }
            composable(Screen.BuatLaporan.route) {
                CreateReportScreen(
                    onNavigateBack = { navController.popBackStack() },
                    onReportSubmitted = {
                        // Kembali ke beranda atau daftar laporan setelah kirim
                        navController.popBackStack()
                    }
                )
            }
        }
    }
}