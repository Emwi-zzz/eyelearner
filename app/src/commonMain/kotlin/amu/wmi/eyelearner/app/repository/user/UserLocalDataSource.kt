package amu.wmi.eyelearner.app.repository.user

import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow

interface UserLocalDataSource {
    val usersFlow : Flow<MutableList<User>>
    suspend fun getUser(userID : String): User?
    suspend fun addUser(user: User)
    suspend fun updateUser(user: User)
    suspend fun clearUsers()
}

class UserLocalDataSourceImpl : UserLocalDataSource {
    private val _users = MutableStateFlow<MutableList<User>>(mutableListOf())
    override val usersFlow: Flow<MutableList<User>> = _users.asStateFlow()

    override suspend fun getUser(userID : String): User? {
        for (user in _users.value)
            if (user.id == userID)
                return user;

        return null
    }

    override suspend fun addUser(user: User) {
        _users.value.add(user)
    }

    override suspend fun updateUser(user: User){
        for(i in _users.value.indices)
            if(_users.value[i].id == user.id)
                _users.value[i] = user

    }

    override suspend fun clearUsers() {
        _users.value.clear()
    }
}