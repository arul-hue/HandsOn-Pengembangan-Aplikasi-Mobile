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
import com.itera.pam.p10.AiRepository
import com.itera.pam.p10.GEMINI_API_KEY
import com.itera.pam.p10.GEMINI_BASE_URL
import com.itera.pam.p10.GEMINI_MODEL
import io.ktor.client.HttpClient
import io.ktor.client.call.body
import io.ktor.client.plugins.contentnegotiation.ContentNegotiation
import io.ktor.client.request.post
import io.ktor.client.request.setBody
import io.ktor.http.ContentType
import io.ktor.http.contentType
import io.ktor.serialization.kotlinx.json.json
import kotlinx.coroutines.launch
import kotlinx.serialization.Serializable
import kotlinx.serialization.json.Json

// Solusi Hands-on 1: Panggil AI API Dasar (Gemini) lewat Ktor Client.
// Berkas ini MANDIRI: model serialisasi & repository didefinisikan di sini
// supaya tidak bergantung pada berkas latihan yang belum lengkap.
//
// Bentuk request Gemini (POST, JSON):
//   { "contents": [ { "parts": [ { "text": "<prompt>" } ] } ] }
// Bentuk response (disederhanakan):
//   { "candidates": [ { "content": { "parts": [ { "text": "<jawaban>" } ] } } ] }

@Serializable
data class SolusiGeminiPart(val text: String)

@Serializable
data class SolusiGeminiContent(val parts: List<SolusiGeminiPart>)

@Serializable
data class SolusiGeminiRequest(val contents: List<SolusiGeminiContent>)

@Serializable
data class SolusiGeminiCandidate(val content: SolusiGeminiContent? = null)

@Serializable
data class SolusiGeminiResponse(val candidates: List<SolusiGeminiCandidate>? = null)

// Repository Pattern: UI hanya kenal interface AiRepository, jadi bisa
// ditukar antara MockAiRepository (simulasi) dan implementasi real ini.
class SolusiRealAiRepository(
    private val client: HttpClient = HttpClient {
        install(ContentNegotiation) {
            json(Json { ignoreUnknownKeys = true })
        }
    }
) : AiRepository {

    override suspend fun ask(prompt: String): Result<String> {
        return try {
            // TODO 1: susun request body sesuai skema Gemini.
            val requestBody = SolusiGeminiRequest(
                contents = listOf(
                    SolusiGeminiContent(parts = listOf(SolusiGeminiPart(text = prompt)))
                )
            )

            // TODO 2: POST ke endpoint generateContent beserta API key.
            val url = "$GEMINI_BASE_URL/$GEMINI_MODEL:generateContent?key=$GEMINI_API_KEY"
            val response = client.post(url) {
                contentType(ContentType.Application.Json)
                setBody(requestBody)
            }

            // TODO 3: parsing body respons JSON menjadi objek.
            val geminiResponse = response.body<SolusiGeminiResponse>()

            // TODO 4: ambil teks jawaban; null berarti kemungkinan kena safety filter.
            val text = geminiResponse.candidates
                ?.firstOrNull()
                ?.content
                ?.parts
                ?.firstOrNull()
                ?.text
                ?: return Result.failure(
                    Exception("Tidak ada jawaban dari Gemini (mungkin kena safety filter)")
                )

            Result.success(text)
        } catch (e: Exception) {
            // TODO 5: bungkus dengan try/catch agar HTTP/network error jadi Result.failure.
            Result.failure(e)
        }
    }
}

@Composable
fun Handson1ScreenSolusi() {
    var input by remember { mutableStateOf("Apa itu Kotlin Multiplatform? Jawab singkat.") }
    var result by remember { mutableStateOf("(belum ada jawaban)") }
    var isLoading by remember { mutableStateOf(false) }
    val scope = rememberCoroutineScope()
    val repository = remember { SolusiRealAiRepository() }

    Column(modifier = Modifier.padding(16.dp)) {
        Text("Solusi 1: Panggil Gemini API")
        Text(
            "Membutuhkan GEMINI_API_KEY asli di ApiConfig.kt. Selama key belum diisi, " +
                "tombol ini akan menampilkan pesan error (itu wajar — lihat README bagian Troubleshooting)."
        )
        OutlinedTextField(
            value = input,
            onValueChange = { input = it },
            label = { Text("Pertanyaan") }
        )
        Button(
            enabled = !isLoading,
            onClick = {
                scope.launch {
                    isLoading = true
                    result = repository.ask(input).fold(
                        onSuccess = { it },
                        onFailure = { "Error: ${it.message}" }
                    )
                    isLoading = false
                }
            }
        ) {
            Text(if (isLoading) "Menunggu jawaban..." else "Tanya AI (Real)")
        }
        Text(result)
    }
}

// Penjelasan:
// - Request Gemini berbentuk JSON: contents -> parts -> text.
// - @Serializable + ContentNegotiation membuat objek otomatis jadi JSON dan sebaliknya.
// - Repository mengimplementasikan AiRepository, jadi UI bisa pakai mock atau real tanpa berubah.
// - Alur: susun request -> POST ke endpoint + API key -> parsing response -> ambil teks.
// - candidates null/kosong bisa berarti kena safety filter; hasil dibungkus Result.success/failure.
// - try/catch mengubah error jaringan/HTTP menjadi Result.failure agar UI tidak crash.
