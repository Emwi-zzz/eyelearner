package amu.wmi.eyelearner.app.repository.story

import amu.wmi.eyelearner.app.repository.resource.Task

interface StoryRepository {
    suspend fun getStory(storyID : String): Story?
    suspend fun getStories(): MutableList<Story>
    suspend fun addStory(story: Story)
}