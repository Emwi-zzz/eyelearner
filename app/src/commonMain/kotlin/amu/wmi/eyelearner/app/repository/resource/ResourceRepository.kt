package amu.wmi.eyelearner.app.repository.resource


interface ResourceRepository {
    suspend fun getResource(storyID : String): Resource?
    suspend fun getStories(): MutableList<Resource>
    suspend fun addResource(story: Resource)
}