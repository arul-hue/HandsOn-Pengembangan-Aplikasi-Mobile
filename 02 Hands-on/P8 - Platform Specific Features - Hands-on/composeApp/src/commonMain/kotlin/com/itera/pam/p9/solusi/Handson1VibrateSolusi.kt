package com.itera.pam.p9.solusi

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.itera.pam.p9.getPlatformName
import com.itera.pam.p9.vibrate

// Solusi Hands-on 1 — Getar Perangkat (expect/actual).
//
// `vibrate()` dan `getPlatformName()` sudah diimplementasikan lewat
// expect/actual (Platform.kt + actual per-platform). Di sini kita cukup
// memanggilnya dari tombol dan menjelaskan perilaku tiap platform.
@Composable
fun Handson1ScreenSolusi() {
    Column(modifier = Modifier.padding(16.dp)) {
        Text("Solusi 1: Getar Perangkat (expect/actual)")
        Text("Platform aktif: ${getPlatformName()}")
        Button(onClick = { vibrate() }) {
            Text("Getar!")
        }
        Text("Android & iOS bergetar sungguhan; Desktop hanya mencetak log ke console (no-op).")
    }
}

// Penjelasan:
// - vibrate() dan getPlatformName() adalah fungsi expect/actual: beda implementasi per platform.
// - commonMain cukup memanggil fungsinya; Kotlin memilih actual sesuai platform yang berjalan.
// - Android & iOS benar-benar bergetar; Desktop hanya mencetak log (no-op).
// - Pola ini memungkinkan kode UI tetap sama di semua platform.
