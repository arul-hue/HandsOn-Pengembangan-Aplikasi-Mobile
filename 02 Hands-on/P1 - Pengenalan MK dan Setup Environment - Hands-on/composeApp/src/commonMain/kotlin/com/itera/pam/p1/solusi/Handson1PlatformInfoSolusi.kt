package com.itera.pam.p1.solusi

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.itera.pam.p1.getPlatformName

// Solusi Hands-on 1: Expect/Actual — Info Platform
// getGreetingMessage() memakai fungsi expect/actual getPlatformName() sehingga
// hasilnya berbeda di tiap platform (Android / Desktop).
fun getGreetingMessageSolusi(): String {
    return "Halo dari ${getPlatformName()}!"
}

@Composable
fun Handson1ScreenSolusi() {
    Column(modifier = Modifier.padding(16.dp)) {
        Text("Solusi 1: Expect/Actual")
        Text(getGreetingMessageSolusi())
    }
}

// Penjelasan:
// - getPlatformName() adalah fungsi expect/actual: deklarasinya di commonMain, isinya beda di androidMain/iosMain/desktopMain.
// - Saat aplikasi jalan, Kotlin otomatis memanggil versi sesuai platform (Android/iOS/Desktop).
// - "Halo dari ${getPlatformName()}!" memakai string template untuk menyisipkan hasil fungsi ke teks.
// - Jadi satu kode commonMain bisa menampilkan nama platform yang berbeda tanpa if-per-platform.