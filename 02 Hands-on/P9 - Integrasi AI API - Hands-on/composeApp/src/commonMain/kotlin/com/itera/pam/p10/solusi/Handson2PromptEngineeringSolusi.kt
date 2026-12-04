package com.itera.pam.p10.solusi

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.itera.pam.p10.MockAiRepository
import kotlinx.coroutines.launch

// Solusi Hands-on 2: Prompt Engineering — System Instruction.
// Ide inti: gaya jawaban AI dibuat konsisten dengan menempelkan instruksi
// "system" di depan pertanyaan pengguna sebelum dikirim ke model.

fun buildPromptSolusi(userInput: String): String {
    // TODO 1: instruksi sistem yang menentukan peran, gaya, dan bahasa jawaban.
    val systemInstruction =
        "Kamu adalah asisten yang menjawab singkat, maksimal 2 kalimat, dalam Bahasa Indonesia."

    // TODO 2: gabungkan instruksi sistem + input pengguna (dipisah baris kosong).
    return "$systemInstruction\n\nPertanyaan pengguna: $userInput"
}

private val mockRepositorySolusi = MockAiRepository()

@Composable
fun Handson2ScreenSolusi() {
    var input by remember { mutableStateOf("Apa itu Kotlin Multiplatform?") }
    var promptPreview by remember { mutableStateOf("") }
    var answer by remember { mutableStateOf("") }
    var isLoading by remember { mutableStateOf(false) }
    val scope = rememberCoroutineScope()

    Column(modifier = Modifier.padding(16.dp)) {
        Text("Solusi 2: Prompt Engineering (System Instruction)")
        OutlinedTextField(
            value = input,
            onValueChange = { input = it },
            label = { Text("Pertanyaan") }
        )
        Button(
            enabled = !isLoading,
            onClick = {
                promptPreview = buildPromptSolusi(input)
                scope.launch {
                    isLoading = true
                    answer = mockRepositorySolusi.ask(promptPreview)
                        .getOrElse { "Error: ${it.message}" }
                    isLoading = false
                }
            }
        ) {
            Text(if (isLoading) "Menunggu jawaban..." else "Kirim (dengan System Instruction)")
        }

        Text("Prompt yang dikirim ke AI:")
        Text(promptPreview.ifBlank { "(belum dikirim)" })
        Text("Jawaban AI (mock):")
        Text(answer.ifBlank { "(belum ada jawaban)" })
    }
}

// Penjelasan:
// - Prompt engineering: menambahkan instruksi sistem agar gaya jawaban konsisten.
// - buildPromptSolusi menggabungkan instruksi (peran, gaya, bahasa) + pertanyaan pengguna.
// - Instruksi ditaruh di depan agar model mematuhinya sebagai konteks utama.
// - Prompt yang dikirim ditampilkan supaya mudah dicek dan diperbaiki.
// - MockAiRepository dipakai agar latihan bisa jalan tanpa API key.
