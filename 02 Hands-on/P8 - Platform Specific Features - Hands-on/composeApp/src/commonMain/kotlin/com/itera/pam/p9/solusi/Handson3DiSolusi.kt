package com.itera.pam.p9.solusi

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.itera.pam.p9.di.GreetingRepository
import org.koin.compose.koinInject

// Solusi Hands-on 3 — Dependency Injection dengan Koin.
//
// Modul Koin (`appModule`) dan `initKoin()` sudah dipanggil dari
// MainActivity / MainViewController / main.kt sebelum UI dijalankan, jadi
// di sini kita tinggal mengambil instance lewat `koinInject()`.
@Composable
fun Handson3ScreenSolusi() {
    val repository: GreetingRepository = koinInject()

    Column(modifier = Modifier.padding(16.dp)) {
        Text("Solusi 3: Dependency Injection dengan Koin")
        Text(repository.greeting())
    }
}

// Penjelasan:
// - Koin adalah DI container: objek dibuat dan disediakan otomatis, tidak di-`new` manual.
// - appModule mendaftarkan dependency; initKoin() dijalankan sebelum UI (di MainActivity/main).
// - koinInject() mengambil instance GreetingRepository dari container.
// - Keuntungan: UI tidak tahu cara membuat repository, mudah diganti saat testing.
