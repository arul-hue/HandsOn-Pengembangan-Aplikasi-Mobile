package com.itera.pam.p4.solusi

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

// Latihan 2: Form dengan State Hoisting (slide P4 hal. 30)
// Tugas: Buat reusable TextField component dengan state hoisting —
// komponennya sendiri STATELESS (tidak punya state internal), state-nya
// dipegang oleh parent (RegistrationForm) dan dikirim turun lewat parameter.
//
// Checklist:
// [ ] Stateless LabeledTextField
// [ ] Parameter: value, onValueChange
// [ ] State hoisted ke parent
// [ ] Name dan Email field
// [ ] Preview yang menampilkan "Hello, [name]!"
// [ ] Gunakan 1 komponen untuk kedua field

@Composable
fun LabeledTextFieldSolusi(
    label: String,
    value: String,
    onValueChange: (String) -> Unit
) {
    OutlinedTextField(
        value = value,
        onValueChange = onValueChange,
        label = { Text(label) },
        modifier = Modifier.fillMaxWidth()
    )
}

@Composable
fun Handson2ScreenSolusi() {
    // State di-hoist ke parent.
    var name by remember { mutableStateOf("") }
    var email by remember { mutableStateOf("") }

    Column(modifier = Modifier.padding(16.dp)) {
        Text("Solusi 2: Form dengan State Hoisting")

        LabeledTextFieldSolusi(
            label = "Name",
            value = name,
            onValueChange = { name = it }
        )

        Spacer(modifier = Modifier.height(8.dp))

        LabeledTextFieldSolusi(
            label = "Email",
            value = email,
            onValueChange = { email = it }
        )

        Spacer(modifier = Modifier.height(16.dp))

        Text("Hello, $name! Email: $email")
    }
}

// Penjelasan:
// - State hoisting: state (name, email) dipegang parent, bukan di dalam text field.
// - LabeledTextFieldSolusi bersifat stateless: menerima value dan mengirim perubahan lewat onValueChange.
// - Karena stateless, komponen yang sama bisa dipakai ulang untuk Name dan Email.
// - Perubahan input naik ke parent, lalu parent menurunkan nilai baru -> UI ikut update.