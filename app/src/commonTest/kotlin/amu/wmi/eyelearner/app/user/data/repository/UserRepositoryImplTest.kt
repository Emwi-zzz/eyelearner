package amu.wmi.eyelearner.app.user.data.repository

import amu.wmi.eyelearner.app.auth.data.local.SessionLocalDataSourceImpl
import amu.wmi.eyelearner.app.auth.data.repository.SessionRepositoryImpl
import amu.wmi.eyelearner.app.auth.domain.entities.Session
import amu.wmi.eyelearner.app.user.data.local.InMemoryUserLocalDataSource
import amu.wmi.eyelearner.app.user.data.remote.UserRemoteDataSource
import amu.wmi.eyelearner.app.user.data.remote.UserUnauthorizedException
import amu.wmi.eyelearner.app.user.domain.model.User
import amu.wmi.eyelearner.auth.dto.AuthSessionResponse
import amu.wmi.eyelearner.auth.dto.InitLoginResponse
import amu.wmi.eyelearner.auth.dto.LogoutResponse
import amu.wmi.eyelearner.user.dto.UpdateUserRequest
import amu.wmi.eyelearner.user.dto.UserResponse
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.test.runTest
import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertTrue

class UserRepositoryImplTest {
    @Test
    fun `refresh and update use current session and publish cached user`() = runTest {
        val sessionLocalDataSource = SessionLocalDataSourceImpl()
        sessionLocalDataSource.saveSession(Session("access-token", "refresh-token", "user-1"))
        val sessionRepository = SessionRepositoryImpl(UnusedAuthRemoteDataSource, sessionLocalDataSource)
        val remote = FakeUserRemoteDataSource()
        val repository = UserRepositoryImpl(remote, InMemoryUserLocalDataSource(), sessionRepository)

        assertEquals(User("user-1", "Jan Kowalski"), repository.refreshCurrentUser().getOrThrow())
        assertEquals(User("user-1", "Jan Kowalski"), repository.observeCurrentUser().first())

        val updated = repository.updateCurrentUser("Student", null).getOrThrow()
        assertEquals(User("user-1", "Student"), updated)
        assertEquals(updated, repository.observeCurrentUser().first())
        assertEquals("access-token", remote.lastAccessToken)
        assertEquals(UpdateUserRequest("Student", null), remote.lastUpdate)
    }

    @Test
    fun `refresh fails without an active session`() = runTest {
        val repository = UserRepositoryImpl(
            FakeUserRemoteDataSource(),
            InMemoryUserLocalDataSource(),
            SessionRepositoryImpl(UnusedAuthRemoteDataSource, SessionLocalDataSourceImpl()),
        )

        assertTrue(repository.refreshCurrentUser().isFailure)
    }

    @Test
    fun `refreshes session and retries request when access token expires`() = runTest {
        val sessionLocalDataSource = SessionLocalDataSourceImpl()
        sessionLocalDataSource.saveSession(Session("expired-token", "refresh-token", "user-1"))
        val authRemote = object : amu.wmi.eyelearner.app.auth.data.remote.AuthRemoteDataSource by UnusedAuthRemoteDataSource {
            override suspend fun refreshSession(refreshToken: String) = AuthSessionResponse.Success(
                "new-token", "new-refresh-token", 900, "user-1",
            )
        }
        val remote = object : UserRemoteDataSource by FakeUserRemoteDataSource() {
            override suspend fun getCurrentUser(accessToken: String): UserResponse {
                if (accessToken == "expired-token") throw UserUnauthorizedException()
                return UserResponse("user-1", "Student")
            }
        }
        val repository = UserRepositoryImpl(
            remote,
            InMemoryUserLocalDataSource(),
            SessionRepositoryImpl(authRemote, sessionLocalDataSource),
        )

        assertEquals("Student", repository.refreshCurrentUser().getOrThrow().name)
        assertEquals("new-token", sessionLocalDataSource.getSession()?.accessToken)
    }

    private class FakeUserRemoteDataSource : UserRemoteDataSource {
        var lastAccessToken: String? = null
        var lastUpdate: UpdateUserRequest? = null

        override suspend fun getCurrentUser(accessToken: String): UserResponse {
            lastAccessToken = accessToken
            return UserResponse("user-1", "Jan Kowalski")
        }

        override suspend fun updateCurrentUser(accessToken: String, request: UpdateUserRequest): UserResponse {
            lastAccessToken = accessToken
            lastUpdate = request
            return UserResponse("user-1", request.name, request.avatarUrl)
        }
    }

    private object UnusedAuthRemoteDataSource : amu.wmi.eyelearner.app.auth.data.remote.AuthRemoteDataSource {
        override suspend fun initiateLogin(callbackUrl: String): InitLoginResponse = error("Not used")
        override suspend fun finalizeLogin(oauthToken: String, oauthVerifier: String): AuthSessionResponse = error("Not used")
        override suspend fun refreshSession(refreshToken: String): AuthSessionResponse = error("Not used")
        override suspend fun logout(refreshToken: String): LogoutResponse = error("Not used")
    }
}
