package amu.wmi.eyelearner.app.auth.data.local

import amu.wmi.eyelearner.app.auth.domain.entities.Session

interface SessionStorage {
    suspend fun read(): Session?
    suspend fun write(session: Session)
    suspend fun clear()
}

class InMemorySessionStorage : SessionStorage {
    private var session: Session? = null

    override suspend fun read(): Session? = session

    override suspend fun write(session: Session) {
        this.session = session
    }

    override suspend fun clear() {
        session = null
    }
}
