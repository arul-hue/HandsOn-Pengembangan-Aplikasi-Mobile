package com.itera.pam.p7.solusi

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import app.cash.sqldelight.coroutines.asFlow
import app.cash.sqldelight.coroutines.mapToList
import com.itera.pam.p7.db.AppDatabase
import com.itera.pam.p7.db.Catatan
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.Flow

// Solusi Hands-on 2 — SQLDelight Repository (insert & query).
//
// Repository MANDIRI (didefinisikan di paket `solusi`) sehingga tidak
// bergantung pada berkas latihan yang belum lengkap. Repository ini juga
// dipakai kembali oleh Solusi Hands-on 3.
class CatatanRepositorySolusi(private val database: AppDatabase) {
    // setiap kali tabel Catatan berubah (SQLDelight notifications).
    fun getAll(): Flow<List<Catatan>> =
        database.catatanQueries
            .selectAll()
            .asFlow()
            .mapToList(Dispatchers.Default)

    fun tambah(judul: String, isi: String) {
        database.catatanQueries.insertCatatan(judul, isi)
    }
    
    fun hapus(id: Long) {
        database.catatanQueries.deleteById(id)
    }
}

@Composable
fun Handson2ScreenSolusi(database: AppDatabase) {
    val repository = remember { CatatanRepositorySolusi(database) }
    val catatanFlow = remember { repository.getAll() }
    val catatanList by catatanFlow.collectAsState(initial = emptyList())

    Column(modifier = Modifier.padding(16.dp)) {
        Text("Solusi 2: SQLDelight Repository")
        Text("Jumlah catatan tersimpan: ${catatanList.size}")
        Text(
            "CatatanRepositorySolusi.getAll() mengembalikan Flow<List<Catatan>> " +
                "yang otomatis emit ulang ketika data berubah."
        )
        catatanList.take(3).forEach { catatan ->
            Text("- ${catatan.judul}: ${catatan.isi}")
        }
    }
}

// Penjelasan:
// - Repository memisahkan query database dari UI.
// - asFlow() mengubah query menjadi Flow yang otomatis emit ulang saat tabel berubah.
// - mapToList(Dispatchers.Default) menjalankan mapping di background, bukan main thread.
// - insertCatatan/deleteById adalah query SQLDelight yang type-safe.
// - collectAsState(initial = emptyList()) memberi nilai awal sebelum data pertama datang.
