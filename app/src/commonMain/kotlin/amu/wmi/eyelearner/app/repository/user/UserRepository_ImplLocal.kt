package amu.wmi.eyelearner.app.repository.user


class UserRepository_ImplLocal(
    private val sessionLocalDataSource: UserLocalDataSource
) : UserRepository {

    override suspend fun getUser(userID : String): User? =
        sessionLocalDataSource.getUser(userID)

    override suspend fun addUser(user: User) =
        sessionLocalDataSource.addUser(user)

}
