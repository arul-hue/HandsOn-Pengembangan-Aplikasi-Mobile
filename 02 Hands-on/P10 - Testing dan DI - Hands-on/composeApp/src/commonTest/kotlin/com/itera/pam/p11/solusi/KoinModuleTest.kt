package com.itera.pam.p11.solusi

import com.itera.pam.p11.Counter
import com.itera.pam.p11.SessionLogger
import com.itera.pam.p11.di.appModule
import org.koin.core.context.startKoin
import org.koin.core.context.stopKoin
import org.koin.test.KoinTest
import org.koin.test.inject
import kotlin.test.AfterTest
import kotlin.test.BeforeTest
import kotlin.test.Test
import kotlin.test.assertNotNull

// Solusi Hands-on 3: Koin DI Module
// Memastikan setiap dependency di `appModule` benar-benar bisa di-resolve.

class KoinModuleTest : KoinTest {

    private val counter: Counter by inject()
    private val sessionLogger: SessionLogger by inject()

    @BeforeTest
    fun setup() {
        startKoin { modules(appModule) }
    }

    @AfterTest
    fun tearDown() {
        stopKoin()
    }

    @Test
    fun semuaDependencyDiAppModuleBerhasilDiResolve() {
        assertNotNull(counter)
        assertNotNull(sessionLogger)
    }
}

// Penjelasan:
// - KoinTest + by inject() mengambil dependency dari container Koin.
// - startKoin { modules(appModule) } menyalakan container sebelum test.
// - assertNotNull memastikan dependency benar-benar bisa di-resolve (tidak ada definisi yang hilang).
// - stopKoin() di @AfterTest membersihkan container agar test lain tidak bentrok.