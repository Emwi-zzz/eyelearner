package amu.wmi.eyelearner.app.story.data.repository

import amu.wmi.eyelearner.app.story.domain.model.Resource
import amu.wmi.eyelearner.app.story.data.local.ResourceLocalDataSource
import amu.wmi.eyelearner.app.story.domain.repository.ResourceRepository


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
