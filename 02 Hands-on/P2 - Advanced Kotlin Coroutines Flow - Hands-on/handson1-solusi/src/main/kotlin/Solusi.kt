import kotlinx.coroutines.*

// Solusi Hands-on 1: Coroutines Dasar
// Kedua request dijalankan paralel dengan async, lalu ditunggu dengan await().
// Karena delay terpanjang hanya 1000ms, total eksekusi mendekati 1000ms
// (bukan ~1800ms jika dijalankan berurutan).

suspend fun fetchUserProfile(userId: String): String {
    delay(1000) // Simulasi network delay
    return "User: John Doe"
}

suspend fun fetchUserPosts(userId: String): List<String> {
    delay(800) // Simulasi network delay
    return listOf("Post 1", "Post 2", "Post 3")
}

fun main() = runBlocking {
    val startTime = System.currentTimeMillis()

    val profileDeferred = async { fetchUserProfile("42") }
    val postsDeferred = async { fetchUserPosts("42") }

    val profile = profileDeferred.await()
    val posts = postsDeferred.await()

    println(profile)
    println(posts)

    val endTime = System.currentTimeMillis()
    println("Waktu: ${endTime - startTime}ms")
}

// Penjelasan:
// - suspend fun boleh memakai delay() tanpa memblokir thread.
// - async memulai pekerjaan di background dan mengembalikan Deferred (hasil yang belum selesai).
// - await() menunggu hasil; karena kedua async dimulai dulu, total waktu ~1000ms (paralel), bukan ~1800ms.
// - runBlocking dipakai di main() agar program console menunggu semua coroutine selesai.