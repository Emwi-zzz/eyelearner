package amu.wmi.eyelearner.app.repository.resource

import amu.wmi.eyelearner.app.repository.resource.Resource
import amu.wmi.eyelearner.app.repository.resource.ResourceLocalDataSource
import amu.wmi.eyelearner.app.repository.resource.ResourceRepository


class ResourceRepository_ImplLocal(
    private val localDataSource: ResourceLocalDataSource
) : ResourceRepository {

    override suspend fun getResource(storyID : String): Resource? =
        localDataSource.getResource(storyID)

    override suspend fun getResources(): MutableList<Resource> =
        localDataSource.getStories()

    override suspend fun addResource(story: Resource) =
        localDataSource.addResource(story)
}
