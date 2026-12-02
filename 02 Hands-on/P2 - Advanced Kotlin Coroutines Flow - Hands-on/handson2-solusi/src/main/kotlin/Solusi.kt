import kotlinx.coroutines.*
import kotlinx.coroutines.flow.*
import kotlin.random.Random

// Solusi Hands-on 2: Flow dengan Operators
// Alur: flow sensor -> filter suhu > 30 -> map jadi pesan warning -> collect.

fun temperatureSensor(): Flow<Int> = flow {
    repeat(10) {
        delay(500)
        val temp = Random.nextInt(20, 40) // Random 20-39°C
        emit(temp)
    }
}

fun main() = runBlocking {
    temperatureSensor()
        .filter { temperature -> temperature > 30 }
        .map { temperature -> "⚠️ WARNING: Suhu tinggi terdeteksi: ${temperature}°C" }
        .collect { warning -> println(warning) }
}

// Penjelasan:
// - flow { emit(...) } menghasilkan banyak nilai secara berurutan (cold stream).
// - filter hanya meneruskan nilai yang lolos syarat (suhu > 30).
// - map mengubah tiap nilai menjadi bentuk lain (Int -> String pesan warning).
// - collect baru menjalankan flow; tanpa collect, flow tidak berjalan.