package com.itera.pam.p6.solusi

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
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
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

// Hands-on 2: Repository Pattern & Loading State
// Bungkus fetchUsers() (dari Handson1KtorClient.kt) di balik sebuah Repository,
// lalu buat state holder sederhana yang merepresentasikan status pengambilan
// data: Loading / Success / Error.
//
// Catatan desain: state holder ini sengaja berupa class biasa (bukan
// androidx.lifecycle.ViewModel) supaya hands-on ini tetap fokus ke konsep
// networking/repository — pola ViewModel yang lebih lengkap akan dipelajari
// di Pertemuan 4 (State Management MVVM).

class SolusiUserRepository {
    suspend fun getUsers(): List<SolusiUser> = fetchUsersSolusi()
}

sealed interface SolusiUiState {
    data object Loading : SolusiUiState
    data class Success(val users: List<SolusiUser>) : SolusiUiState
    data class Error(val message: String) : SolusiUiState
}

class SolusiUserListStateHolder(
    private val repository: SolusiUserRepository = SolusiUserRepository()
) {
    private val _state = MutableStateFlow<SolusiUiState>(SolusiUiState.Loading)
    val state: StateFlow<SolusiUiState> = _state.asStateFlow()

    suspend fun load() {
        // TODO 1 (solusi): set state ke Loading sebelum mulai fetch.
        _state.value = SolusiUiState.Loading
        try {
            // TODO 2 (solusi): panggil repository di dalam try-catch.
            val users = repository.getUsers()
            // TODO 3 (solusi): sukses -> Success(users).
            _state.value = SolusiUiState.Success(users)
        } catch (e: Exception) {
            // TODO 4 (solusi): gagal -> Error(message).
            _state.value = SolusiUiState.Error(e.message ?: "Terjadi kesalahan")
        }
    }
}

@Composable
fun Handson2ScreenSolusi() {
    val holder = remember { SolusiUserListStateHolder() }
    val state by holder.state.collectAsState()
    val scope = rememberCoroutineScope()

    // Muat data sekali saat screen pertama kali muncul.
    LaunchedEffect(Unit) { holder.load() }

    Column(
        modifier = Modifier
            .fillMaxWidth()
            .padding(16.dp)
    ) {
        Text(
            "Solusi 2: Repository Pattern & Loading State",
            style = MaterialTheme.typography.titleMedium
        )

        when (val s = state) {
            is SolusiUiState.Loading -> {
                CircularProgressIndicator(modifier = Modifier.padding(vertical = 8.dp))
            }

            is SolusiUiState.Success -> {
                Text("Berhasil memuat ${s.users.size} user:")
                s.users.forEach { user ->
                    Text("• ${user.name}")
                }
                Button(onClick = { scope.launch { holder.load() } }) {
                    Text("Muat Ulang")
                }
            }

            is SolusiUiState.Error -> {
                Text("Gagal memuat data: ${s.message}")
                Button(onClick = { scope.launch { holder.load() } }) {
                    Text("Coba Lagi")
                }
            }
        }
    }
}

// Penjelasan:
// - Repository membungkus akses data; UI tidak perlu tahu cara fetch-nya.
// - sealed interface SolusiUiState membatasi kemungkinan state: Loading, Success, Error.
// - StateFlow menyimpan state terbaru dan bisa diamati UI.
// - load() mengubah state ke Loading, lalu Success/Error sesuai hasil try-catch.
// - when pada sealed wajib menangani semua cabang, jadi UI tidak lupa kasus error.
