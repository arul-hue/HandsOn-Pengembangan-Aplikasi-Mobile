package com.itera.pam.p6.solusi

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Button
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import kotlinx.coroutines.launch

// Hands-on 3: Tampilkan Data di Compose dengan Loading/Error UI
// Tugas: pakai UserListStateHolder (dari Handson2Repository.kt) untuk
// menampilkan:
// - CircularProgressIndicator() selagi UiState.Loading
// - LazyColumn berisi nama & email user selagi UiState.Success
// - Pesan error + tombol "Coba Lagi" (yang memanggil ulang load()) selagi
//   UiState.Error
//
// CATATAN: fungsi ini sengaja belum menampilkan apa-apa selain placeholder —
// lengkapi semua TODO di bawah supaya UI-nya berfungsi.

@Composable
fun Handson3ScreenSolusi() {
    // TODO 1 (solusi): buat state holder.
    val holder = remember { SolusiUserListStateHolder() }
    // TODO 2 (solusi): collect StateFlow-nya menjadi State<UiState>.
    val state by holder.state.collectAsState()
    // TODO 4 (solusi): scope coroutine untuk tombol retry.
    val scope = rememberCoroutineScope()

    // TODO 3 (solusi): muat data sekali saat screen pertama kali muncul.
    LaunchedEffect(Unit) { holder.load() }

    Column(
        modifier = Modifier
            .fillMaxWidth()
            .padding(16.dp)
    ) {
        Text(
            "Solusi 3: User List dengan Loading/Error UI",
            style = MaterialTheme.typography.titleMedium
        )

        // TODO 5 (solusi): tangani ketiga kasus UiState.
        when (val s = state) {
            is SolusiUiState.Loading -> {
                CircularProgressIndicator(modifier = Modifier.padding(vertical = 8.dp))
            }

            is SolusiUiState.Success -> {
                // heightIn dibutuhkan supaya LazyColumn tetap punya tinggi terbatas
                // saat layar solusi ini dirender di dalam container yang scrollable.
                LazyColumn(
                    modifier = Modifier
                        .fillMaxWidth()
                        .heightIn(max = 420.dp)
                        .padding(top = 8.dp)
                ) {
                    items(s.users, key = { it.id }) { user ->
                        Column(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(vertical = 6.dp)
                        ) {
                            Text(
                                user.name,
                                style = MaterialTheme.typography.titleSmall
                            )
                            Text(
                                user.email,
                                style = MaterialTheme.typography.bodySmall
                            )
                        }
                    }
                }
            }

            is SolusiUiState.Error -> {
                Text("Terjadi kesalahan: ${s.message}")
                Button(onClick = { scope.launch { holder.load() } }) {
                    Text("Coba Lagi")
                }
            }
        }
    }
}

// Penjelasan:
// - remember { StateHolder() } membuat holder sekali saja, tidak dibuat ulang tiap recompose.
// - collectAsState() mengubah StateFlow menjadi State yang dibaca Compose.
// - LaunchedEffect(Unit) menjalankan load() sekali saat layar pertama muncul.
// - when(state) merender loading, daftar, atau error + tombol "Coba Lagi".
// - LazyColumn diberi heightIn(max) karena berada di dalam Column scrollable; tanpa batas tinggi bisa error.
