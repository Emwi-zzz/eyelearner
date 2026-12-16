package amu.wmi.eyelearner.app.user.data.repository

import amu.wmi.eyelearner.app.auth.domain.repository.SessionRepository
import amu.wmi.eyelearner.app.user.data.local.UserLocalDataSource
import amu.wmi.eyelearner.app.user.data.remote.UserRemoteDataSource
import amu.wmi.eyelearner.app.user.data.remote.UserUnauthorizedException
import amu.wmi.eyelearner.app.user.domain.model.User
import amu.wmi.eyelearner.app.user.domain.repository.UserRepository
import amu.wmi.eyelearner.auth.dto.AuthSessionResponse
import amu.wmi.eyelearner.user.dto.UpdateUserRequest
import amu.wmi.eyelearner.user.dto.UserResponse
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.sync.Mutex
import kotlinx.coroutines.sync.withLock

class UserRepositoryImpl(
    private val remoteDataSource: UserRemoteDataSource,
    private val localDataSource: UserLocalDataSource,
    private val sessionRepository: SessionRepository,
) : UserRepository {
    private val requestMutex = Mutex()

    override fun observeCurrentUser(): Flow<User?> = localDataSource.userFlow

    override suspend fun refreshCurrentUser(): Result<User> = requestMutex.withLock {
        runCatching {
            executeWithSession { token -> remoteDataSource.getCurrentUser(token) }
        }
    }

    override suspend fun updateCurrentUser(name: String, avatarUrl: String?): Result<User> = requestMutex.withLock {
        runCatching {
            executeWithSession { token ->
                remoteDataSource.updateCurrentUser(token, UpdateUserRequest(name, avatarUrl))
            }
        }
    }

    private suspend fun executeWithSession(request: suspend (String) -> UserResponse): User {
        val session = sessionRepository.getSession() ?: error("No active session")
        val response = try {
            request(session.accessToken)
        } catch (_: UserUnauthorizedException) {
            when (sessionRepository.refreshSession()) {
                is AuthSessionResponse.Success -> request(
                    sessionRepository.getSession()?.accessToken ?: error("No active session")
                )
                else -> error("Session expired")
            }
        }
        return response.toDomain().also { localDataSource.saveUser(it) }
    }
}

private fun UserResponse.toDomain() = User(id = id, name = name, avatarUrl = avatarUrl)
