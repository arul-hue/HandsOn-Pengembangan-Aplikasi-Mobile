import kotlinx.coroutines.*
import kotlinx.coroutines.flow.*

// Solusi Hands-on 3: StateFlow untuk Counter
// _count bersifat mutable & privat; count diekspos sebagai StateFlow read-only
// lewat asStateFlow(). decrement() tidak boleh turun di bawah 0.

class CounterManager {
    private val _count = MutableStateFlow(0)
    val count: StateFlow<Int> = _count.asStateFlow()

    fun increment() { _count.value++ }
    fun decrement() { if (_count.value > 0) _count.value-- }
    fun reset() { _count.value = 0 }
}

fun main() = runBlocking {
    val counter = CounterManager()

    // Collect di background
    val job = launch {
        counter.count.collect { println("Count: $it") }
    }

    delay(100)
    counter.increment() // Count: 1
    delay(100)
    counter.increment() // Count: 2
    delay(100)
    counter.decrement() // Count: 1
    delay(100)
    counter.reset()     // Count: 0
    delay(100)

    job.cancel()
}

// Penjelasan:
// - MutableStateFlow menyimpan satu nilai terbaru; _count privat agar hanya class ini yang boleh mengubah.
// - asStateFlow() mengekspos versi read-only supaya luar hanya bisa membaca, bukan mengubah.
// - decrement() memeriksa dulu supaya nilai tidak turun di bawah 0.
// - collect di launch terus mendengarkan perubahan sampai job.cancel().
