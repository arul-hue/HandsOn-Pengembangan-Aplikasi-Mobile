package com.itera.pam.p11.solusi

import com.itera.pam.p11.ClockProvider
import com.itera.pam.p11.SessionLogger
import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.time.Duration.Companion.seconds
import kotlin.time.TestTimeSource
import kotlin.time.TimeSource

// Solusi Hands-on 2: Test Double — Fake ClockProvider
// FakeClockProvider mendelegasikan seluruh kontrak TimeSource ke TestTimeSource,
// sehingga waktu hanya maju saat kita perintahkan -> test deterministik.

class FakeClockProvider(
    val source: TestTimeSource = TestTimeSource()
) : ClockProvider, TimeSource by source

class SessionLoggerTest {

    @Test
    fun endSessionMengembalikanDurasiYangDimajukanPadaFakeClock() {
        // Arrange
        val fakeClock = FakeClockProvider()
        val logger = SessionLogger(fakeClock)
        logger.startSession()

        // Act — majukan waktu palsu 5 detik
        fakeClock.source += 5.seconds

        // Assert
        assertEquals(5.seconds, logger.endSession())
    }
}

// Penjelasan:
// - ClockProvider adalah abstraksi waktu; di test diganti FakeClockProvider.
// - FakeClockProvider mendelegasikan TimeSource ke TestTimeSource, jadi waktu hanya maju saat diperintahkan.
// - fakeClock.source += 5.seconds memajukan waktu palsu 5 detik.
// - Hasil endSession() jadi deterministik (5 detik), tidak bergantung waktu nyata.
// - Ini contoh test double: mengganti dependency nyata dengan versi palsu yang terkontrol.