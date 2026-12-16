package amu.wmi.eyelearner.app.auth.data.local

import amu.wmi.eyelearner.app.auth.domain.entities.Session
import kotlinx.browser.window
import kotlinx.coroutines.test.runTest
import kotlin.test.AfterTest
import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertFalse
import kotlin.test.assertNull
import kotlin.test.assertTrue

class BrowserSessionStorageTest {
    private val storage = BrowserSessionStorage()

    @AfterTest
    fun tearDown() = runTest {
        storage.clear()
    }

    @Test
    fun `encrypts session and restores it in a new storage instance`() = runTest {
        val session = Session("secret-access-token", "secret-refresh-token", "user-1")

        storage.write(session)

        val encrypted = window.localStorage.getItem("eyelearner.auth.session.v1")
        assertTrue(encrypted?.contains('.') == true)
        assertFalse(encrypted?.contains("secret-access-token") == true)
        assertFalse(encrypted?.contains("secret-refresh-token") == true)
        assertTrue(window.localStorage.getItem("eyelearner.auth.key.v1")?.isNotBlank() == true)
        assertEquals(session, BrowserSessionStorage().read())
    }

    @Test
    fun `corrupted encrypted session is discarded`() = runTest {
        window.localStorage.setItem("eyelearner.auth.session.v1", "invalid.ciphertext")
        window.localStorage.setItem("eyelearner.auth.key.v1", "invalid-key")

        assertNull(storage.read())
        assertNull(window.localStorage.getItem("eyelearner.auth.session.v1"))
        assertNull(window.localStorage.getItem("eyelearner.auth.key.v1"))
    }

    @Test
    fun `clear removes encrypted session and key`() = runTest {
        storage.write(Session("access", "refresh"))

        storage.clear()

        assertNull(window.localStorage.getItem("eyelearner.auth.session.v1"))
        assertNull(window.localStorage.getItem("eyelearner.auth.key.v1"))
    }
}
