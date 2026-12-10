package amu.wmi.eyelearner.app.repository.resource

import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow

interface ResourceLocalDataSource {
    val resourcesFlow : Flow<MutableList<Resource>>
    suspend fun getResource(storyID : String): Resource?
    suspend fun getStories(): MutableList<Resource>

    suspend fun addStories(stories : MutableList<Resource>){
        for (story in stories)
            addResource(story)
    }
    suspend fun addResource(story: Resource)

    suspend fun clearStories()
}

class ResourceLocalDataSourceImpl : ResourceLocalDataSource {
    private val _resources =MutableStateFlow(mutableListOf(
        Resource(
            id = "1",
            type = ResourceType.HEADER,
            value = "HEADER",
        ),
        Resource(
            id = "2",
            type = ResourceType.TEXT,
            value = "przykładowy text",
        )
    ))
    override val resourcesFlow: Flow<MutableList<Resource>> = _resources.asStateFlow()

    override suspend fun getStories(): MutableList<Resource> =
        _resources.value

    override suspend fun getResource(storyID : String): Resource? {
        for (resource in _resources.value)
            if (resource.id == storyID)
                return resource;

        return null
    }

    override suspend fun addResource(story: Resource){
        _resources.value.add(story)
    }

    override suspend fun clearStories() =
        _resources.value.clear()


}

