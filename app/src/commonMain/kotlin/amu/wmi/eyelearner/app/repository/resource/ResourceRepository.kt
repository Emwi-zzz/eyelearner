package amu.wmi.eyelearner.app.repository.resource


interface ResourceRepository {
    suspend fun getResource(storyID : String): Resource?
    suspend fun getResources(): MutableList<Resource>
    suspend fun addResource(story: Resource)
}