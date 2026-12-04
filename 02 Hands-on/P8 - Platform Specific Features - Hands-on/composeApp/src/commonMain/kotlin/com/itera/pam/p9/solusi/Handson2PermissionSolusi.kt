package com.itera.pam.p9.solusi

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.itera.pam.p9.hasCameraPermission

// Solusi Hands-on 2 — Permission Check (platform-aware).
//
// `hasCameraPermission()` cek ASLI di Android (ContextCompat.checkSelfPermission)
// dan stub `true` di iOS/Desktop. Di sini kita tampilkan status beserta pesan
// yang berbeda sesuai hasilnya.
@Composable
fun Handson2ScreenSolusi() {
    val granted = remember { hasCameraPermission() }

    Column(modifier = Modifier.padding(16.dp)) {
        Text("Solusi 2: Permission Check")
        Text("Status izin kamera: ${if (granted) "DIBERIKAN" else "BELUM DIBERIKAN"}")
        Text(
            if (granted) {
                "Aplikasi boleh mengakses kamera."
            } else {
                "Aplikasi belum boleh mengakses kamera — minta izin terlebih dahulu."
            }
        )
        Button(onClick = { /* simulasi minta izin — di luar cakupan hands-on ini */ }) {
            Text("Simulasikan Minta Izin")
        }
    }
}

// Penjelasan:
// - hasCameraPermission() juga expect/actual: cek asli di Android, stub true di iOS/Desktop.
// - remember menyimpan hasil pengecekan agar tidak diulang tiap recompose.
// - Status izin ditampilkan dengan pesan berbeda sesuai hasil.
// - Tombol hanya simulasi; meminta izin sungguhan butuh API platform (di luar cakupan hands-on).
