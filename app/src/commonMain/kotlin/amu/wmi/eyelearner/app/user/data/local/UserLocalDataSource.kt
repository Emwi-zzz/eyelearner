package amu.wmi.eyelearner.app.user.data.local

import amu.wmi.eyelearner.app.user.domain.model.User
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow

interface UserLocalDataSource {
    val userFlow: Flow<User?>
    suspend fun saveUser(user: User?)
}

class InMemoryUserLocalDataSource : UserLocalDataSource {
    private val user = MutableStateFlow<User?>(null)
    override val userFlow: Flow<User?> = user.asStateFlow()

    override suspend fun saveUser(user: User?) {
        this.user.value = user
    }
}
