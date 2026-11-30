package com.example.kampusku // ⚠️ Ganti sesuai package project lu bro!

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.unit.dp

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            MaterialTheme {
                Surface(
                    modifier = Modifier.fillMaxSize(),
                    color = MaterialTheme.colorScheme.background
                ) {
                    MainScreenSwitcher()
                }
            }
        }
    }
}

// =========================================================================
// NAVIGASI UTAMA: Biar lu bisa tes semua soal (1 - 5) dalam 1 aplikasi! 🔥
// =========================================================================
@Composable
fun MainScreenSwitcher() {
    var selectedTab by remember { mutableIntStateOf(0) }
    val tabs = listOf("1. Keranjang", "2. Mahasiswa", "3. Login", "4. Jadwal", "5. Tagihan")

    Column(modifier = Modifier.fillMaxSize()) {
        ScrollableTabRow(selectedTabIndex = selectedTab) {
            tabs.forEachIndexed { index, title ->
                Tab(
                    selected = selectedTab == index,
                    onClick = { selectedTab = index },
                    text = { Text(title) }
                )
            }
        }

        Box(modifier = Modifier.fillMaxSize()) {
            when (selectedTab) {
                0 -> KeranjangScreen()
                1 -> DaftarMahasiswa()
                2 -> LoginForm()
                3 -> JadwalKuliahScreen()
                4 -> TagihanTestScreen()
            }
        }
    }
}

// =========================================================================
// SOAL 1: Analisis State dan Event pada Penghitung Biaya
// =========================================================================
@Composable
fun KeranjangScreen() {
    var qty by rememberSaveable { mutableIntStateOf(1) }
    val harga = 25000

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(8.dp)
    ) {
        Text(text = "Jumlah: $qty", style = MaterialTheme.typography.titleMedium)
        Text(text = "Total: Rp ${qty * harga}", style = MaterialTheme.typography.titleMedium)
        
        Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
            Button(onClick = { qty++ }) {
                Text("Tambah")
            }
            Button(onClick = { if (qty > 1) qty-- }) {
                Text("Kurangi")
            }
        }
    }
}

// =========================================================================
// SOAL 2: Perbaikan Daftar Menggunakan LazyColumn
// =========================================================================
@Composable
fun DaftarMahasiswa() {
    val nama = listOf("Ayu", "Beni", "Citra", "Doni")

    LazyColumn(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(8.dp)
    ) {
        items(
            items = nama,
            key = { it } // Menggunakan nilai string nama sebagai unique key
        ) { item ->
            Text(
                text = item,
                style = MaterialTheme.typography.bodyLarge
            )
        }
    }
}

// =========================================================================
// SOAL 3: Menerapkan Kode untuk Elemen UI Form Login
// =========================================================================
@Composable
fun LoginForm() {
    var email by remember { mutableStateOf("") }
    var password by remember { mutableStateOf("") }

    Column(
        modifier = Modifier
            .fillMaxWidth()
            .padding(16.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text(text = "Masuk KampusKu", style = MaterialTheme.typography.headlineMedium)
        Spacer(modifier = Modifier.height(16.dp))

        // Kolom Input Email (terhubung dengan state)
        OutlinedTextField(
            value = email,
            onValueChange = { email = it },
            label = { Text("Email") },
            modifier = Modifier.fillMaxWidth()
        )
        Spacer(modifier = Modifier.height(8.dp))

        // Kolom Input Password
        OutlinedTextField(
            value = password,
            onValueChange = { password = it },
            label = { Text("Password") },
            visualTransformation = PasswordVisualTransformation(),
            modifier = Modifier.fillMaxWidth()
        )
        Spacer(modifier = Modifier.height(16.dp))

        // Tombol Masuk
        Button(
            onClick = { /* Aksi login */ },
            modifier = Modifier.fillMaxWidth()
        ) {
            Text("Masuk")
        }
    }
}

// =========================================================================
// SOAL 4: Mengubah Rancangan UI Jadwal Menjadi Source Code
// =========================================================================
data class Jadwal(val jam: String, val matkul: String, val ruang: String)

@Composable
fun JadwalKuliahScreen() {
    val hari = listOf("Senin", "Selasa", "Rabu", "Kamis")
    val daftarJadwal = listOf(
        Jadwal("08.00 - 09.40", "Pemrograman Mobile", "Ruang Lab 2"),
        Jadwal("10.00 - 11.40", "Basis Data", "Ruang 304")
    )

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp)
    ) {
        // 1. Header
        Text(
            text = "Jadwal Kuliah",
            style = MaterialTheme.typography.titleLarge,
            modifier = Modifier.align(Alignment.CenterHorizontally)
        )
        Spacer(modifier = Modifier.height(12.dp))

        // 2. Pilihan Hari (Row)
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceEvenly
        ) {
            hari.forEach { h ->
                Button(onClick = { }) {
                    Text(h)
                }
            }
        }
        Spacer(modifier = Modifier.height(16.dp))

        // 3. Daftar Jadwal (LazyColumn & Card)
        LazyColumn(verticalArrangement = Arrangement.spacedBy(12.dp)) {
            items(daftarJadwal) { item ->
                Card(modifier = Modifier.fillMaxWidth()) {
                    Column(modifier = Modifier.padding(16.dp)) {
                        Text(text = item.jam)
                        Text(text = item.matkul, fontWeight = FontWeight.Bold)
                        Text(text = item.ruang)
                    }
                }
            }
        }
    }
}

// =========================================================================
// SOAL 5: Fungsi Logika Tagihan + UI Simulasi Biar Bisa Lu Cek di HP
// =========================================================================
fun hitungStatusTagihan(data: List<Int?>): Pair<Int, Int> {
    var lunas = 0
    var belum = 0
    for (nominal in data) {
        if ((nominal ?: 0) > 0) {
            lunas++
        } else {
            belum++
        }
    }
    return Pair(lunas, belum)
}

@Composable
fun TagihanTestScreen() {
    val sampleData = listOf(150000, 0, null, 250000, null, 0)
    val (lunas, belum) = hitungStatusTagihan(sampleData)

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(8.dp)
    ) {
        Text("Simulasi Fungsi hitungStatusTagihan()", style = MaterialTheme.typography.titleMedium)
        Text("Data Tagihan: $sampleData")
        HorizontalDivider(modifier = Modifier.padding(vertical = 8.dp))
        Text("✅ Tagihan Lunas (> 0): $lunas", fontWeight = FontWeight.Bold)
        Text("❌ Belum Dibayar (0 / null): $belum", fontWeight = FontWeight.Bold)
    }
}
