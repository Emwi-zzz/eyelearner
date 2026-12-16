package amu.wmi.eyelearner.app.repository.resource


class ResourceRepository_ImplLocal(
    private val localDataSource: ResourceLocalDataSource
) : ResourceRepository {

    override suspend fun getResource(storyID : String): Resource? =
        localDataSource.getResource(storyID)

    override suspend fun getResources(): List<Resource> =
        localDataSource.getResources()

    override suspend fun addResource(story: Resource) =
        localDataSource.addResource(story)
}
