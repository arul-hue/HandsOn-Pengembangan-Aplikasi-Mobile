package com.itera.pam.p1.solusi

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

// Solusi Hands-on 2: State & Recomposition — Counter
// `count` disimpan dengan remember + mutableStateOf sehingga UI otomatis
// recompose setiap kali nilainya berubah.
@Composable
fun Handson2ScreenSolusi() {
    var count by remember { mutableStateOf(0) }

    Column(modifier = Modifier.padding(16.dp)) {
        Text("Solusi 2: Counter")
        Text("Nilai: $count")

        Row {
            Button(onClick = { count++ }) {
                Text("+")
            }
            Button(onClick = { count-- }) {
                Text("-")
            }
        }
    }
}

// Penjelasan:
// - var count by remember { mutableStateOf(0) } menyimpan nilai yang bertahan antar-recompose.
// - mutableStateOf membuat Compose mengawasi perubahan; saat count berubah, UI digambar ulang (recompose).
// - remember mencegah nilai kembali ke 0 setiap kali composable dipanggil ulang.
// - Button(onClick = { count++ }) mengubah state; teks "Nilai: $count" otomatis ikut berubah.