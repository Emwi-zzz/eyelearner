package amu.wmi.eyelearner.app.repository.user

import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.distinctUntilChanged
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.flow.update


interface UserLocalDataSource {
    val usersFlow: Flow<List<User>>
    suspend fun getUser(userID: String): User?
    fun observeUser(userID: String): Flow<User?>   // <-- new, correct signature
    suspend fun addUser(user: User)
    suspend fun updateUser(user: User)
    suspend fun clearUsers()
}


class UserLocalDataSourceImpl : UserLocalDataSource {

    private val _users = MutableStateFlow<List<User>>(emptyList())
    override val usersFlow: Flow<List<User>> = _users.asStateFlow()

    override suspend fun getUser(userID: String): User? =
        _users.value.firstOrNull { it.id == userID }

    override fun observeUser(userID: String): Flow<User?> =
        _users
            .map { users -> users.firstOrNull { it.id == userID } }
            .distinctUntilChanged()

    override suspend fun addUser(user: User) {
        _users.update { it + user }
    }

    override suspend fun updateUser(user: User) {
        _users.update { users ->
            users.map { if (it.id == user.id) user else it }
        }
    }

    override suspend fun clearUsers() {
        _users.value = emptyList()
    }
}



