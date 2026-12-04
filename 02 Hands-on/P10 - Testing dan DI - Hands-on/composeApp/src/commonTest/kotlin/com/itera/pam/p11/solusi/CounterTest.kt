package com.itera.pam.p11.solusi

import com.itera.pam.p11.Counter
import kotlin.test.Test
import kotlin.test.assertEquals

// Solusi Hands-on 1: Unit Test Dasar — Counter (Arrange-Act-Assert)

class CounterTest {

    @Test
    fun incrementMenambahNilaiCounter() {
        // Arrange
        val counter = Counter()

        // Act
        counter.increment()
        counter.increment()

        // Assert
        assertEquals(2, counter.value.value)
    }

    @Test
    fun decrementTidakBolehMembuatNilaiDiBawahNol() {
        // Arrange
        val counter = Counter()

        // Act
        counter.decrement() // nilai masih 0

        // Assert
        assertEquals(0, counter.value.value)
    }

    @Test
    fun resetMengembalikanNilaiKeNol() {
        // Arrange
        val counter = Counter()
        counter.increment()
        counter.increment()
        counter.increment()

        // Act
        counter.reset()

        // Assert
        assertEquals(0, counter.value.value)
    }
}

// Penjelasan:
// - Setiap test mengikuti Arrange-Act-Assert: siapkan objek, lakukan aksi, cek hasil.
// - assertEquals(expected, actual) membandingkan nilai harapan dengan hasil nyata.
// - decrementTidakBolehMembuatNilaiDiBawahNol menguji batas: dari 0 tetap 0.
// - Setiap @Test mendapat instance Counter baru, jadi test tidak saling memengaruhi.