package com.itera.pam.p4.solusi

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

// Latihan 1: Counter App dengan State (slide P4 hal. 29)
// Tugas: Buat counter dengan increment, decrement, dan reset.
//
// Checklist:
// [ ] State dengan remember
// [ ] mutableStateOf(0)
// [ ] Text untuk display
// [ ] Button increment (+1)
// [ ] Button decrement (-1)
// [ ] Button reset (ke 0)
// [ ] Disable decrement jika 0

@Composable
fun Handson1ScreenSolusi() {
    var count by remember { mutableStateOf(0) }

    Column(
        modifier = Modifier.fillMaxSize().padding(16.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        Text("Solusi 1: Counter App dengan State")
        Text("Count: $count")

        Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
            Button(
                onClick = { count-- },
                enabled = count > 0
            ) {
                Text("-")
            }
            Button(onClick = { count++ }) {
                Text("+")
            }
            Button(onClick = { count = 0 }) {
                Text("Reset")
            }
        }
    }
}

// Penjelasan:
// - count disimpan dengan remember + mutableStateOf, jadi nilainya bertahan dan UI recompose saat berubah.
// - enabled = count > 0 menonaktifkan tombol "-" saat count sudah 0.
// - Tombol Reset mengubah state langsung (count = 0).
// - Column dengan Alignment/Arrangement menempatkan konten di tengah layar.