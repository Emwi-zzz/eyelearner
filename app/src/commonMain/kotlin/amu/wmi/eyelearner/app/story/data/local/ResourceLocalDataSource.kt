package amu.wmi.eyelearner.app.story.data.local

import amu.wmi.eyelearner.app.story.domain.model.Resource
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow

interface ResourceLocalDataSource {
    val resourcesFlow: Flow<List<Resource>> // Using immutable List for the public API is safer
    suspend fun getResource(resourceID: String): Resource?
    suspend fun getResources(): List<Resource>
    suspend fun addStories(stories: List<Resource>)
    suspend fun addResource(story: Resource)
    suspend fun clearStories()
}

class ResourceLocalDataSourceImpl : ResourceLocalDataSource {
    private val _resources = MutableStateFlow<MutableList<Resource>>(mutableListOf())

    override val resourcesFlow: Flow<List<Resource>> = _resources.asStateFlow()

    override suspend fun getResources(): List<Resource> = _resources.value

    override suspend fun getResource(resourceID: String): Resource?
        = _resources.value.find { it.id == resourceID }

    override suspend fun addStories(stories: List<Resource>) {
        for (story in stories) {
            addResource(story)
        }
    }

    override suspend fun addResource(story: Resource) {
        val currentList = _resources.value.toMutableList()
        currentList.add(story)
        _resources.value = currentList
    }

    override suspend fun clearStories() {
        _resources.value = mutableListOf()
    }
}



