package com.example.aplikasijalanlubang

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.List
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import androidx.navigation.compose.rememberNavController
import com.example.aplikasijalanlubang.ui.theme.JalanLubangTheme

@Composable
fun MainDashboardScreen(navController: NavController) {
    // Menggunakan LazyColumn untuk layout yang bisa digulir
    LazyColumn(
        modifier = Modifier.fillMaxSize(),
        contentPadding = PaddingValues(16.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        // --- 1. Header Aplikasi (Item Statis) ---
        item {
            Column(modifier = Modifier.fillMaxWidth()) {
                Text(
                    text = "Laporin Aja!",
                    style = MaterialTheme.typography.headlineLarge,
                    fontWeight = FontWeight.Bold
                )
                Text(
                    text = "Laporkan masalah infrastruktur di sekitar Anda",
                    style = MaterialTheme.typography.bodyMedium,
                    color = Color.Gray
                )
            }
        }

        // --- 2. Kartu Aksi Utama (Item Statis) ---
        item {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(16.dp)
            ) {
                // Kartu Buat Laporan
                ActionCard(
                    title = "Buat Laporan",
                    subtitle = "Laporkan masalah baru",
                    icon = Icons.Default.Add,
                    color = MaterialTheme.colorScheme.primary,
                    modifier = Modifier.weight(1f),
                    onClick = { navController.navigate(Screen.BuatLaporan.route) } // Navigasi ke Buat Laporan
                )

                // Kartu Laporan Saya
                ActionCard(
                    title = "Laporan Saya",
                    subtitle = "3 laporan aktif",
                    icon = Icons.Default.List,
                    color = Color(0xFF9C27B0),
                    modifier = Modifier.weight(1f),
                    onClick = { navController.navigate(Screen.Laporan.route) } // Navigasi ke Laporan Saya
                )
            }
        }

        // --- 3. Kartu Statistik Laporan (Item Statis) ---
        item {
            ReportStatisticCard()
        }

        // Bagian "Laporan Terbaru" dan daftar dummy dihapus dari sini.
        // Anda bisa tambahkan kembali nanti jika sudah ada data laporan sungguhan.
    }
}

// Komponen pendukung ActionCard, ReportStatisticCard, StatisticItem, dan Preview tetap sama
@Composable
fun ActionCard(
    title: String,
    subtitle: String,
    icon: androidx.compose.ui.graphics.vector.ImageVector,
    color: Color,
    modifier: Modifier = Modifier,
    onClick: () -> Unit
) {
    Card(
        modifier = modifier
            .height(130.dp)
            .clickable(onClick = onClick),
        shape = RoundedCornerShape(12.dp),
        colors = CardDefaults.cardColors(containerColor = color)
    ) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(16.dp),
            verticalArrangement = Arrangement.SpaceBetween
        ) {
            Icon(
                icon,
                contentDescription = null,
                tint = Color.White,
                modifier = Modifier.size(32.dp)
            )
            Column {
                Text(title, color = Color.White, style = MaterialTheme.typography.titleMedium)
                Text(subtitle, color = Color.White.copy(alpha = 0.8f), style = MaterialTheme.typography.bodySmall)
            }
        }
    }
}

@Composable
fun ReportStatisticCard() {
    Card(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(12.dp),
        elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
    ) {
        Column(modifier = Modifier.padding(16.dp)) {
            Text(
                text = "Statistik Laporan Anda",
                style = MaterialTheme.typography.titleMedium,
                modifier = Modifier.padding(bottom = 12.dp)
            )
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                StatisticItem(label = "Menunggu", count = 1, color = Color.Gray)
                StatisticItem(label = "Dikerjakan", count = 1, color = Color(0xFF00C853))
                StatisticItem(label = "Selesai", count = 1, color = MaterialTheme.colorScheme.primary)
            }
        }
    }
}

@Composable
fun StatisticItem(label: String, count: Int, color: Color) {
    Column(horizontalAlignment = Alignment.CenterHorizontally) {
        Text(
            text = count.toString(),
            color = color,
            style = MaterialTheme.typography.headlineLarge,
            fontWeight = FontWeight.Bold
        )
        Text(
            text = label,
            style = MaterialTheme.typography.bodySmall,
            color = Color.Gray
        )
    }
}

@Preview(showBackground = true)
@Composable
private fun PreviewDashboard() {
    JalanLubangTheme {
        MainDashboardScreen(navController = rememberNavController())
    }
}