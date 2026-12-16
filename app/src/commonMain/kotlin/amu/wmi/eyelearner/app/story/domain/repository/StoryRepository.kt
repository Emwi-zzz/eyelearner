package amu.wmi.eyelearner.app.story.domain.repository

import amu.wmi.eyelearner.app.story.domain.model.Story


interface StoryRepository {
    suspend fun getStory(storyID : String): Story?
    suspend fun getStories(): MutableList<Story>
    suspend fun addStory(story: Story)
}