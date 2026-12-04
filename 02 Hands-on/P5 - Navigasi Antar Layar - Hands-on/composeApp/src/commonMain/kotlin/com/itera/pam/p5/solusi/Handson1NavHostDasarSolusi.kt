package com.itera.pam.p5.solusi

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController

// Hands-on 1: NavHost & NavController Dasar
// Tugas: buat 2 layar ("home" dan "detail") yang dihubungkan dengan
// NavHost + NavController — dari Home klik tombol untuk pindah ke Detail,
// dari Detail klik tombol untuk kembali (back stack).

@Composable
fun Handson1ScreenSolusi() {
    // NavController adalah "otak" navigasi: menyimpan back stack.
    val navController = rememberNavController()

    // NavHost adalah wadah yang menampilkan destination yang aktif.
    NavHost(
        navController = navController,
        startDestination = "home"
    ) {
        composable("home") { HomeSolusi1Screen(navController) }
        composable("detail") { DetailSolusi1Screen(navController) }
    }
}

@Composable
private fun HomeSolusi1Screen(navController: NavHostController) {
    Column(
        modifier = Modifier
            .fillMaxWidth()
            .padding(16.dp)
    ) {
        Text(
            "Solusi 1: NavHost & NavController Dasar",
            style = MaterialTheme.typography.titleMedium
        )
        Text("Home Screen")
        Button(onClick = {
            // Pindah ke layar "detail" (menambah entry baru ke back stack).
            navController.navigate("detail")
        }) {
            Text("Buka Detail")
        }
    }
}

@Composable
private fun DetailSolusi1Screen(navController: NavHostController) {
    Column(
        modifier = Modifier
            .fillMaxWidth()
            .padding(16.dp)
    ) {
        Text("Detail Screen")
        Button(onClick = {
            // Kembali ke layar sebelumnya (melepas entry teratas back stack).
            navController.popBackStack()
        }) {
            Text("< Kembali")
        }
    }
}

// Penjelasan:
// - rememberNavController() menyimpan NavController (otak navigasi + back stack) antar-recompose.
// - NavHost adalah wadah yang menampilkan destination sesuai route aktif.
// - composable("home") mendaftarkan layar dengan route "home"; startDestination menentukan layar awal.
// - navigate("detail") menambah entry baru ke back stack; popBackStack() melepas entry teratas.
