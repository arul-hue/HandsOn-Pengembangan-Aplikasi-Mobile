package com.itera.pam.p1.solusi

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Card
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.itera.pam.p1.getPlatformName

// Solusi Hands-on 3: Layout Dasar — Profile Card
// Kartu profil memakai Card + Column + Row + Modifier.
@Composable
fun Handson3ScreenSolusi() {
    Card(modifier = Modifier.fillMaxWidth().padding(16.dp)) {
        Column(modifier = Modifier.padding(16.dp)) {
            Text("Nama: Syahrul Afwan")
            Text("NIM: 124140096")
            Row {
                Text("Platform: ")
                Text(getPlatformName())
            }
        }
    }
}

// Penjelasan:
// - Card membungkus konten jadi kartu; Modifier.fillMaxWidth().padding() mengatur lebar dan jarak luar.
// - Column menyusun anak secara vertikal, Row menyusun secara horizontal.
// - Modifier bersifat chainable: setiap .foo() menambah pengaturan tanpa mengubah objek asli.
// - getPlatformName() dipanggil di dalam Row supaya nama platform ikut tampil di kartu.