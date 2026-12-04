package com.itera.pam.p10.solusi

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Button
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.itera.pam.p10.MockAiRepository
import kotlinx.coroutines.launch

// Solusi Hands-on 3: AI-Powered Chat UI.
// Daftar bubble pesan yang bisa di-scroll (user vs AI), input + tombol Kirim,
// dan indikator loading selama menunggu AiRepository.ask().
//
// CATATAN: layar ini dirender di dalam Column ber-`verticalScroll` milik App.kt,
// sehingga LazyColumn diberi tinggi terbatas (height) agar tidak berbenturan
// dengan scroll induk (menghindari error constraint tinggi tak terbatas).

data class SolusiChatMessage(val isUser: Boolean, val text: String)

@Composable
fun Handson3ScreenSolusi() {
    // TODO 1: daftar pesan.
    var messages by remember { mutableStateOf(listOf<SolusiChatMessage>()) }
    // TODO 2: state input & indikator loading.
    var input by remember { mutableStateOf("") }
    var isLoading by remember { mutableStateOf(false) }
    val scope = rememberCoroutineScope()
    val repository = remember { MockAiRepository() }

    // TODO 3: susunan UI chat.
    Column(modifier = Modifier.padding(16.dp)) {
        Text("Solusi 3: AI-Powered Chat UI")

        LazyColumn(
            modifier = Modifier.fillMaxWidth().height(300.dp),
            verticalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            items(messages) { message ->
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = if (message.isUser) Arrangement.End else Arrangement.Start
                ) {
                    Surface(
                        color = if (message.isUser) {
                            MaterialTheme.colorScheme.primaryContainer
                        } else {
                            MaterialTheme.colorScheme.secondaryContainer
                        },
                        shape = MaterialTheme.shapes.medium
                    ) {
                        Text(
                            text = message.text,
                            modifier = Modifier.padding(horizontal = 12.dp, vertical = 8.dp)
                        )
                    }
                }
            }
        }

        if (isLoading) {
            CircularProgressIndicator(modifier = Modifier.padding(8.dp))
        }

        Row(verticalAlignment = Alignment.CenterVertically) {
            OutlinedTextField(
                value = input,
                onValueChange = { input = it },
                modifier = Modifier.fillMaxWidth(0.75f),
                label = { Text("Pesan") }
            )
            Button(
                enabled = !isLoading,
                onClick = {
                    val question = input.trim()
                    if (question.isEmpty()) return@Button

                    // TODO 4: tampilkan pesan user, lalu panggil AI secara async.
                    messages = messages + SolusiChatMessage(isUser = true, text = question)
                    input = ""
                    isLoading = true
                    scope.launch {
                        val reply = repository.ask(question)
                            .getOrElse { "Error: ${it.message}" }
                        messages = messages + SolusiChatMessage(isUser = false, text = reply)
                        isLoading = false
                    }
                }
            ) {
                Text("Kirim")
            }
        }
    }
}

// Penjelasan:
// - messages menyimpan daftar bubble; tiap pesan punya isUser untuk membedakan pengirim.
// - Menambah pesan = membuat list baru (messages + pesan), bukan mengubah list lama.
// - Row dengan Arrangement.End/Start membuat bubble user di kanan, AI di kiri.
// - isLoading menonaktifkan tombol dan menampilkan indikator selama menunggu AI.
// - LazyColumn diberi height tetap karena berada di dalam Column scrollable milik App.kt.
// - scope.launch menjalankan panggilan AI async agar UI tidak freeze.
