package com.itera.pam.p6.solusi

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import io.ktor.client.HttpClient
import io.ktor.client.call.body
import io.ktor.client.plugins.contentnegotiation.ContentNegotiation
import io.ktor.client.request.get
import io.ktor.client.request.post
import io.ktor.client.request.setBody
import io.ktor.http.ContentType
import io.ktor.http.contentType
import io.ktor.serialization.kotlinx.json.json
import kotlinx.coroutines.launch
import kotlinx.serialization.Serializable
import kotlinx.serialization.json.Json

// Hands-on 1: Ktor Client Dasar & GET Request
// Endpoint yang dipakai di seluruh hands-on Pertemuan 6:
// https://jsonplaceholder.typicode.com/users (fake REST API gratis untuk belajar,
// mengembalikan array JSON berisi data user).

const val SOLUSI_USERS_URL = "https://jsonplaceholder.typicode.com/users"

@Serializable
data class SolusiUser(
    val id: Int,
    val name: String,
    val email: String,
)

// TODO 1 (solusi): HttpClient dengan plugin ContentNegotiation + json().
val solusiHttpClient: HttpClient = HttpClient {
    install(ContentNegotiation) {
        json(
            Json {
                ignoreUnknownKeys = true
            }
        )
    }
}

// TODO 2 (solusi): GET request, lalu decode body menjadi List<SolusiUser>.
suspend fun fetchUsersSolusi(): List<SolusiUser> =
    solusiHttpClient.get(SOLUSI_USERS_URL).body<List<SolusiUser>>()

@Composable
fun Handson1ScreenSolusi() {
    var users by remember { mutableStateOf<List<SolusiUser>>(emptyList()) }
    var status by remember { mutableStateOf("Tekan tombol untuk memuat data...") }
    var loading by remember { mutableStateOf(false) }
    val scope = rememberCoroutineScope()

    Column(
        modifier = Modifier
            .fillMaxWidth()
            .padding(16.dp)
    ) {
        Text(
            "Solusi 1: Ktor Client Dasar & GET Request",
            style = MaterialTheme.typography.titleMedium
        )

        Button(
            enabled = !loading,
            onClick = {
                loading = true
                status = "Memuat..."
                scope.launch {
                    try {
                        users = fetchUsersSolusi()
                        status = "Berhasil memuat ${users.size} user."
                    } catch (e: Exception) {
                        status = "Error: ${e.message ?: "terjadi kesalahan"}"
                    } finally {
                        loading = false
                    }
                }
            }
        ) {
            Text("GET /users")
        }

        if (loading) {
            CircularProgressIndicator(modifier = Modifier.padding(vertical = 8.dp))
        }

        Text(status)
        users.forEach { user ->
            Text("• ${user.name} (${user.email})")
        }
    }
}

// Penjelasan:
// - @Serializable membuat class bisa diubah ke/dari JSON otomatis oleh kotlinx.serialization.
// - ContentNegotiation + json() memasang konverter JSON di HttpClient.
// - ignoreUnknownKeys = true agar field tambahan dari server tidak bikin error.
// - get(url).body<List<...>>() mengirim GET lalu mengubah respons JSON menjadi list objek.
// - post + setBody mengirim JSON; contentType memberi tahu server format body.
// - try/catch + loading state membuat UI tetap aman saat jaringan gagal.
