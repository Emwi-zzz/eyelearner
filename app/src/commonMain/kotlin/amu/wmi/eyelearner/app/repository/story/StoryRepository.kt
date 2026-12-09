package amu.wmi.eyelearner.app.repository.story

interface StoryRepository {
    suspend fun getStory(storyID : String): Story?
    suspend fun getStories(): MutableList<Story>
    suspend fun addStory(story: Story)
    suspend fun getTask(storyId: String, taskId:String): Task?
}