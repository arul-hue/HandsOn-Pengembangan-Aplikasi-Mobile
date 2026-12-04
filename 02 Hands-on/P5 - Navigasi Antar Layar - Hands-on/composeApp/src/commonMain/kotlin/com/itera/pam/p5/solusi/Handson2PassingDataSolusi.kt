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
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument

// Hands-on 2: Passing Data via Arguments
// Tugas: dari daftar item di Home, kirim `itemId` sebagai argumen route ke
// Detail, lalu tampilkan item yang sesuai.

private data class SolusiItem(val id: Int, val nama: String)

private val daftarItemSolusi = listOf(
    SolusiItem(1, "Buku Kotlin"),
    SolusiItem(2, "Laptop"),
    SolusiItem(3, "Headphone"),
)

@Composable
fun Handson2ScreenSolusi() {
    val navController = rememberNavController()

    NavHost(
        navController = navController,
        startDestination = "home"
    ) {
        composable("home") { HomeListSolusi2Screen(navController) }

        composable(
            route = "detail/{itemId}",
            arguments = listOf(navArgument("itemId") { type = NavType.IntType })
        ) { backStackEntry ->
            val itemId = backStackEntry.arguments?.getInt("itemId") ?: -1
            DetailItemSolusi2Screen(navController, itemId)
        }
    }
}

@Composable
private fun HomeListSolusi2Screen(navController: NavHostController) {
    Column(
        modifier = Modifier
            .fillMaxWidth()
            .padding(16.dp)
    ) {
        Text(
            "Solusi 2: Passing Data via Arguments",
            style = MaterialTheme.typography.titleMedium
        )
        Text("Daftar Item")
        daftarItemSolusi.forEach { item ->
            Button(onClick = {
                // Sisipkan id ke dalam route, lalu baca lagi di composable("detail/{itemId}").
                navController.navigate("detail/${item.id}")
            }) {
                Text(item.nama)
            }
        }
    }
}

@Composable
private fun DetailItemSolusi2Screen(navController: NavHostController, itemId: Int) {
    val item = daftarItemSolusi.find { it.id == itemId }
    Column(
        modifier = Modifier
            .fillMaxWidth()
            .padding(16.dp)
    ) {
        Text("Detail Item")
        Text("ID: $itemId")
        Text("Nama: ${item?.nama ?: "(tidak ditemukan)"}")
        Button(onClick = { navController.popBackStack() }) {
            Text("< Kembali")
        }
    }
}

// Penjelasan:
// - Route "detail/{itemId}" punya placeholder; nilainya dikirim lewat navigate("detail/${item.id}").
// - navArgument("itemId") { type = NavType.IntType } memberi tahu tipe argumen agar otomatis dikonversi.
// - backStackEntry.arguments?.getInt("itemId") membaca nilai yang dikirim.
// - find { it.id == itemId } mencari data asli berdasarkan id; elvis ?: memberi fallback bila tidak ketemu.
