package com.itera.pam.p5.solusi

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.navigation.NavGraph.Companion.findStartDestination
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController

// Hands-on 3: Bottom Navigation
// Tugas: buat 3 tab (Home/Search/Profil) dengan NavigationBar yang terhubung
// ke NavHost.
//
// CATATAN PENTING: kode navigasi tab DI BAWAH INI SUDAH BISA JALAN, tapi
// PERILAKUNYA SALAH — coba jalankan, buka tab Home > Search > Home > Search
// berkali-kali, lalu tekan tombol Back: kamu akan melihat back stack menumpuk
// dan tidak balik ke tab awal. Ini karena `navigate(route)` di bawah TIDAK
// menyertakan opsi popUpTo/launchSingleTop/restoreState. Lengkapi TODO untuk
// memperbaikinya.

private data class SolusiTab(val route: String, val label: String)

private val solusiTabs = listOf(
    SolusiTab("home", "Home"),
    SolusiTab("search", "Search"),
    SolusiTab("profil", "Profil"),
)

@Composable
fun Handson3ScreenSolusi() {
    val navController = rememberNavController()

    Scaffold(
        bottomBar = {
            NavigationBar {
                val backStackEntry by navController.currentBackStackEntryAsState()
                val currentRoute = backStackEntry?.destination?.route

                solusiTabs.forEach { tab ->
                    NavigationBarItem(
                        selected = currentRoute == tab.route,
                        onClick = {
                            navController.navigate(tab.route) {
                                // Selalu kembali ke start destination sebelum
                                // berpindah tab, supaya back stack tidak menumpuk.
                                popUpTo(navController.graph.findStartDestination().id) {
                                    saveState = true
                                }
                                // Hindari membuat banyak salinan tab yang sama.
                                launchSingleTop = true
                                // Pulihkan state tab yang pernah dibuka.
                                restoreState = true
                            }
                        },
                        icon = { Text(tab.label.take(1)) },
                        label = { Text(tab.label) }
                    )
                }
            }
        }
    ) { paddingValues ->
        NavHost(
            navController = navController,
            startDestination = "home",
            modifier = Modifier.padding(paddingValues)
        ) {
            composable("home") { TabContentSolusi3("Halaman Home") }
            composable("search") { TabContentSolusi3("Halaman Search") }
            composable("profil") { TabContentSolusi3("Halaman Profil") }
        }
    }
}

@Composable
private fun TabContentSolusi3(judul: String) {
    Column(
        modifier = Modifier
            .fillMaxWidth()
            .padding(16.dp)
    ) {
        Text(
            "Solusi 3: Bottom Navigation",
            style = MaterialTheme.typography.titleMedium
        )
        Text(judul)
    }
}

// Penjelasan:
// - NavigationBar + NavigationBarItem membuat tab bawah; selected dihitung dari route aktif.
// - currentBackStackEntryAsState() memantau layar yang sedang aktif.
// - popUpTo(startDestination) { saveState = true } membersihkan back stack dan menyimpan state tab.
// - launchSingleTop mencegah tab yang sama ditumpuk; restoreState mengembalikan state tab saat dibuka lagi.
// - Scaffold menyediakan padding untuk konten agar tidak tertutup bottom bar.
