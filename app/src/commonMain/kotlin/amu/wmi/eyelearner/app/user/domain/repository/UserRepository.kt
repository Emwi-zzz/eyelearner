package amu.wmi.eyelearner.app.user.domain.repository

import amu.wmi.eyelearner.app.user.domain.model.User
import kotlinx.coroutines.flow.Flow

interface UserRepository {
    fun observeCurrentUser(): Flow<User?>

    suspend fun refreshCurrentUser(): Result<User>

    suspend fun updateCurrentUser(name: String, avatarUrl: String?): Result<User>
}
