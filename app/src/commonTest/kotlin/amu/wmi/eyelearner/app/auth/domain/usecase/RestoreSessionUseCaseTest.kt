package amu.wmi.eyelearner.app.auth.domain.usecase

import amu.wmi.eyelearner.app.auth.data.local.InMemorySessionStorage
import amu.wmi.eyelearner.app.auth.data.local.SessionLocalDataSourceImpl
import amu.wmi.eyelearner.app.auth.data.remote.AuthRemoteDataSource
import amu.wmi.eyelearner.app.auth.data.repository.SessionRepositoryImpl
import amu.wmi.eyelearner.app.auth.domain.entities.Session
import amu.wmi.eyelearner.auth.dto.AuthSessionResponse
import amu.wmi.eyelearner.auth.dto.InitLoginResponse
import amu.wmi.eyelearner.auth.dto.LogoutResponse
import kotlinx.coroutines.test.runTest
import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertNull

class RestoreSessionUseCaseTest {
    @Test
    fun `restores and refreshes persisted session`() = runTest {
        val remote = FakeAuthRemoteDataSource(AuthSessionResponse.Success("new-access", "new-refresh", 900, "user-1"))
        val repository = SessionRepositoryImpl(remote, SessionLocalDataSourceImpl(InMemorySessionStorage()))
        repository.saveSession(Session("old-access", "old-refresh", "user-1"))

        val restored = RestoreSessionUseCase(repository)().getOrThrow()

        assertEquals("new-access", restored?.accessToken)
        assertEquals("old-refresh", remote.lastRefreshToken)
    }

    @Test
    fun `expired session is removed and requires login`() = runTest {
        val storage = InMemorySessionStorage()
        val repository = SessionRepositoryImpl(
            FakeAuthRemoteDataSource(AuthSessionResponse.InvalidOrExpiredToken),
            SessionLocalDataSourceImpl(storage),
        )
        repository.saveSession(Session("old-access", "expired-refresh", "user-1"))

        assertNull(RestoreSessionUseCase(repository)().getOrThrow())
        assertNull(storage.read())
    }

    @Test
    fun `missing session requires login without remote request`() = runTest {
        val remote = FakeAuthRemoteDataSource(AuthSessionResponse.InvalidOrExpiredToken)
        val repository = SessionRepositoryImpl(remote, SessionLocalDataSourceImpl(InMemorySessionStorage()))

        assertNull(RestoreSessionUseCase(repository)().getOrThrow())
        assertNull(remote.lastRefreshToken)
    }

    private class FakeAuthRemoteDataSource(
        private val refreshResponse: AuthSessionResponse,
    ) : AuthRemoteDataSource {
        var lastRefreshToken: String? = null
        override suspend fun initiateLogin(callbackUrl: String): InitLoginResponse = error("Not used")
        override suspend fun finalizeLogin(oauthToken: String, oauthVerifier: String): AuthSessionResponse = error("Not used")
        override suspend fun refreshSession(refreshToken: String): AuthSessionResponse {
            lastRefreshToken = refreshToken
            return refreshResponse
        }
        override suspend fun logout(refreshToken: String): LogoutResponse = LogoutResponse.Success
    }
}
