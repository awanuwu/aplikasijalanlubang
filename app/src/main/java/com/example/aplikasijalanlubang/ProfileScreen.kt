// File: com.example.aplikasijalanlubang/ProfileScreen.kt

package com.example.aplikasijalanlubang

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Person
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.aplikasijalanlubang.ui.theme.JalanLubangTheme

// UPDATE: Menambahkan parameter onLogout
@Composable
fun ProfileScreen(onLogout: () -> Unit) {
    // Menggunakan LazyColumn agar konten bisa digulir
    LazyColumn(
        modifier = Modifier.fillMaxSize(),
        horizontalAlignment = Alignment.CenterHorizontally,
        contentPadding = PaddingValues(24.dp)
    ) {
        // --- 1. Foto Profil dan Nama (Item Statis) ---
        item {
            Column(horizontalAlignment = Alignment.CenterHorizontally) {
                // Placeholder Avatar/Icon
                Box(
                    modifier = Modifier
                        .size(100.dp)
                        .clip(CircleShape)
                        .background(MaterialTheme.colorScheme.primary.copy(alpha = 0.8f)),
                    contentAlignment = Alignment.Center
                ) {
                    Icon(
                        Icons.Default.Person,
                        contentDescription = "Profil",
                        tint = Color.White,
                        modifier = Modifier.size(60.dp)
                    )
                }

                Spacer(modifier = Modifier.height(16.dp))
                Text(
                    text = "Pengguna Demo",
                    style = MaterialTheme.typography.titleLarge,
                    fontWeight = FontWeight.Bold
                )
                Text(
                    text = "demo@laporin.id",
                    style = MaterialTheme.typography.bodyMedium,
                    color = Color.Gray
                )
                Spacer(modifier = Modifier.height(32.dp))
            }
        }

        // --- 2. Kartu Informasi Statistik (Item Statis) ---
        item {
            Card(
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(12.dp),
                elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
            ) {
                Column(modifier = Modifier.padding(20.dp)) {
                    ProfileInfoRow(label = "Total Laporan", value = "4", valueColor = MaterialTheme.colorScheme.primary)
                    Divider(modifier = Modifier.padding(vertical = 12.dp))
                    ProfileInfoRow(label = "Laporan Selesai", value = "1", valueColor = Color(0xFF00C853))
                    Divider(modifier = Modifier.padding(vertical = 12.dp))
                    ProfileInfoRow(label = "Bergabung Sejak", value = "Nov 2025", valueColor = Color.Black)
                }
            }
        }

        item { Spacer(modifier = Modifier.height(32.dp)) }

        // --- 3. Tombol Keluar (Item Statis) ---
        item {
            Button(
                onClick = onLogout, // UPDATE: Memanggil callback onLogout
                modifier = Modifier.fillMaxWidth(),
                colors = ButtonDefaults.buttonColors(
                    containerColor = Color(0xFFEF5350),
                    contentColor = Color.White
                ),
                contentPadding = PaddingValues(vertical = 14.dp)
            ) {
                Text("Keluar", style = MaterialTheme.typography.titleMedium)
            }
        }
    }
}

@Composable
fun ProfileInfoRow(label: String, value: String, valueColor: Color) {
    Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.CenterVertically
    ) {
        Text(label, style = MaterialTheme.typography.bodyLarge)
        Text(
            value,
            style = MaterialTheme.typography.bodyLarge,
            fontWeight = FontWeight.Bold,
            color = valueColor
        )
    }
}

@Preview(showBackground = true)
@Composable
private fun PreviewProfileScreen() {
    JalanLubangTheme {
        ProfileScreen(onLogout = {}) // Dummy callback untuk preview
    }
}