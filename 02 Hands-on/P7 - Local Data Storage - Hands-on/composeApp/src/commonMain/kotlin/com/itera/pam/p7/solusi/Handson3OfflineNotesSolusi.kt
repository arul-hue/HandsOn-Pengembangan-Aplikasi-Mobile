package com.itera.pam.p7.solusi

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Button
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.itera.pam.p7.db.AppDatabase

// Solusi Hands-on 3 — Offline-First: tampilkan, tambah, dan hapus catatan.
//
// Memakai CatatanRepositorySolusi (Solusi Hands-on 2). Data tersimpan di
// SQLite sehingga tetap ada setelah aplikasi ditutup dan dibuka kembali.
@Composable
fun Handson3ScreenSolusi(database: AppDatabase) {
    val repository = remember { CatatanRepositorySolusi(database) }
    val catatanFlow = remember { repository.getAll() }
    val catatanList by catatanFlow.collectAsState(initial = emptyList())
    var judul by remember { mutableStateOf("") }
    var isi by remember { mutableStateOf("") }
    Column(modifier = Modifier.padding(16.dp)) {
        Text("Solusi 3: Offline Notes")

        OutlinedTextField(
            value = judul,
            onValueChange = { judul = it },
            label = { Text("Judul") },
            modifier = Modifier.fillMaxWidth()
        )
        OutlinedTextField(
            value = isi,
            onValueChange = { isi = it },
            label = { Text("Isi") },
            modifier = Modifier.fillMaxWidth()
        )
        Button(
            onClick = {
                if (judul.isNotBlank()) {
                    repository.tambah(judul.trim(), isi.trim())
                    judul = ""
                    isi = ""
                }
            }
        ) {
            Text("Tambah")
        }

        // LazyColumn dibatasi tingginya (heightIn max) karena layar ini
        // dirender di dalam Column(verticalScroll) milik App.kt — LazyColumn
        // memerlukan tinggi maksimum yang terbatas agar tidak error saat diukur.
        LazyColumn(modifier = Modifier.fillMaxWidth().heightIn(max = 320.dp)) {
            items(catatanList, key = { it.id }) { catatan ->
                Column(modifier = Modifier.fillMaxWidth().padding(vertical = 8.dp)) {
                    Text(catatan.judul)
                    Text(catatan.isi)
                    Button(onClick = { repository.hapus(catatan.id) }) {
                        Text("Hapus")
                    }
                }
            }
        }
    }
}

// Penjelasan:
// - Data dibaca dari repository sebagai Flow, lalu di-collect jadi state Compose.
// - Form judul/isi memakai remember + mutableStateOf; tombol Tambah memanggil repository.tambah().
// - Setelah insert, SQLDelight memberi notifikasi sehingga Flow emit ulang dan daftar otomatis update.
// - Tombol Hapus memanggil repository.hapus(id).
// - LazyColumn dibatasi heightIn karena berada di dalam Column scrollable milik App.kt.
