package amu.wmi.eyelearner.app.repository.user

interface UserRepository {
    suspend fun getUser(userID : String): User?

    suspend fun updateUser(user : User)

    suspend fun addUser(user: User)

}