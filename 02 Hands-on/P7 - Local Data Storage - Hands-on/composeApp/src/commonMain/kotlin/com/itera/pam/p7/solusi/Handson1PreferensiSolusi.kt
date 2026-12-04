package com.itera.pam.p7.solusi

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.itera.pam.p7.db.AppDatabase

// Solusi Hands-on 1 — "DataStore Preferences Sederhana" (disimulasikan).
//
// Menyimpan satu nilai key-value yang tetap ada lintas restart aplikasi
// memakai tabel `Preferensi` pada database SQLDelight yang sama (lihat
// Preferensi.sq). Pola read-modify-write-nya identik dengan DataStore:
// baca nilai lama -> hitung nilai baru -> simpan (upsert) -> update state.
private const val KEY_JUMLAH_DIBUKA = "jumlah_dibuka"

@Composable
fun Handson1ScreenSolusi(database: AppDatabase) {
    var jumlah by remember { mutableStateOf(0L) }

    LaunchedEffect(Unit) {
        val q = database.preferensiQueries
        val lama = q.selectByKey(KEY_JUMLAH_DIBUKA)
            .executeAsOneOrNull()?.toLongOrNull() ?: 0L
        val baru = lama + 1
        q.upsert(KEY_JUMLAH_DIBUKA, baru.toString())
        jumlah = baru
    }

    Column(modifier = Modifier.padding(16.dp)) {
        Text("Solusi 1: Preferensi Sederhana")
        Text("Aplikasi ini sudah dibuka: $jumlah kali")
    }
}

// Penjelasan:
// - Nilai disimpan sebagai key-value di tabel Preferensi (pola mirip DataStore).
// - LaunchedEffect(Unit) menjalankan baca-hitung-simpan sekali saat layar dibuka.
// - executeAsOneOrNull() mengembalikan null bila belum ada data; ?: 0L memberi nilai awal.
// - Alur read-modify-write: baca lama -> +1 -> upsert -> update state.
// - Karena tersimpan di database, nilai tetap ada setelah aplikasi restart.
