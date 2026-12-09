package amu.wmi.eyelearner.app.repository.user


class UserRepository_ImplLocal(
    private val localDataSource: UserLocalDataSource
) : UserRepository {

    override suspend fun getUser(userID : String): User? =
        localDataSource.getUser(userID)

    override suspend fun updateUser(user : User) =
        localDataSource.updateUser(user)

    override suspend fun addUser(user: User) =
        localDataSource.addUser(user)

}
