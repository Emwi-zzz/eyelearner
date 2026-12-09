package amu.wmi.eyelearner.app.repository.user

import kotlinx.coroutines.flow.Flow

interface UserRepository {
    // In UserRepository
    fun observeUser(userId: String): Flow<User?>

    suspend fun getUser(userID : String): User?

    suspend fun updateUser(user : User)

    suspend fun addUser(user: User)

}