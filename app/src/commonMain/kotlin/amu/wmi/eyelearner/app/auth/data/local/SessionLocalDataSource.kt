package amu.wmi.eyelearner.app.auth.data.local

import amu.wmi.eyelearner.app.auth.domain.entities.Session
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.sync.Mutex
import kotlinx.coroutines.sync.withLock

interface SessionLocalDataSource {
    val sessionFlow: Flow<Session?>
    val isRestored: Boolean
    suspend fun awaitRestoration()
    suspend fun getSession(): Session?
    suspend fun saveSession(session: Session)
    suspend fun clearSession()
}

class SessionStorageException(message: String) : Exception(message)

class SessionLocalDataSourceImpl(
    private val storage: SessionStorage = InMemorySessionStorage(),
) : SessionLocalDataSource {
    private val _session = MutableStateFlow<Session?>(null)
    private val restored = MutableStateFlow(false)
    private val restorationMutex = Mutex()
    override val sessionFlow: Flow<Session?> = _session.asStateFlow()
    override val isRestored: Boolean get() = restored.value

    override suspend fun awaitRestoration() {
        restorationMutex.withLock {
            if (!restored.value) {
                _session.value = runCatching { storage.read() }.getOrElse {
                    runCatching { storage.clear() }
                    null
                }
                restored.value = true
            }
        }
    }

    override suspend fun getSession(): Session? {
        awaitRestoration()
        return _session.value
    }

    override suspend fun saveSession(session: Session) {
        try {
            storage.write(session)
            _session.value = session
        } catch (_: Throwable) {
            _session.value = null
            throw SessionStorageException("Could not securely save the session")
        } finally {
            restored.value = true
        }
    }

    override suspend fun clearSession() {
        runCatching { storage.clear() }
        _session.value = null
        restored.value = true
    }
}
