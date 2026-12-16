package amu.wmi.eyelearner.app.auth.data.local

import amu.wmi.eyelearner.app.auth.domain.entities.Session
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.test.runTest
import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertNull
import kotlin.test.assertTrue
import kotlin.test.assertFailsWith

class SessionLocalDataSourceImplTest {
    @Test
    fun `restores saved session once and notifies observers`() = runTest {
        val session = Session("access", "refresh", "user-1")
        val storage = CountingSessionStorage(session)
        val source = SessionLocalDataSourceImpl(storage)

        assertEquals(session, source.getSession())
        assertEquals(session, source.sessionFlow.first())
        source.getSession()
        assertEquals(1, storage.readCount)
        assertTrue(source.isRestored)
    }

    @Test
    fun `logout removes persisted session`() = runTest {
        val storage = CountingSessionStorage(Session("access", "refresh"))
        val source = SessionLocalDataSourceImpl(storage)
        source.getSession()

        source.clearSession()

        assertNull(source.getSession())
        assertNull(storage.read())
        assertEquals(1, storage.clearCount)
    }

    @Test
    fun `new source restores the same saved session after reload`() = runTest {
        val storage = InMemorySessionStorage()
        val session = Session("access", "refresh", "user-1")
        SessionLocalDataSourceImpl(storage).saveSession(session)

        val recreated = SessionLocalDataSourceImpl(storage)

        assertEquals(session, recreated.getSession())
    }

    @Test
    fun `failed secure write does not authenticate user`() = runTest {
        val source = SessionLocalDataSourceImpl(object : SessionStorage {
            override suspend fun read(): Session? = null
            override suspend fun write(session: Session) = error("Storage unavailable")
            override suspend fun clear() = Unit
        })

        assertFailsWith<SessionStorageException> {
            source.saveSession(Session("access", "refresh"))
        }
        assertNull(source.getSession())
        assertTrue(source.isRestored)
    }

    private class CountingSessionStorage(private var session: Session?) : SessionStorage {
        var readCount = 0
        var clearCount = 0

        override suspend fun read(): Session? {
            readCount++
            return session
        }

        override suspend fun write(session: Session) {
            this.session = session
        }

        override suspend fun clear() {
            clearCount++
            session = null
        }
    }
}
