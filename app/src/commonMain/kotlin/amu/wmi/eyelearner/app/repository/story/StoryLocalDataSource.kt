package amu.wmi.eyelearner.app.repository.story

import amu.wmi.eyelearner.app.repository.user.User
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow

interface StoryLocalDataSource {
    val storiesFlow : Flow<MutableList<Story>>
    suspend fun getStory(storyID : String): Story?
    suspend fun getStories(): MutableList<Story>

    suspend fun addStories(stories : MutableList<Story>){
        for (story in stories)
            addStory(story)
    }
    suspend fun addStory(story: Story)

    suspend fun clearStories()
}

class StoryLocalDataSourceImpl : StoryLocalDataSource {
    private val _stories = MutableStateFlow<MutableList<Story>>(mutableListOf())
    override val storiesFlow: Flow<MutableList<Story>> = _stories.asStateFlow()

    override suspend fun getStories(): MutableList<Story> =
        _stories.value

    override suspend fun getStory(storyID : String): Story? {
        for (story in _stories.value)
            if (story.id == storyID)
                return story;

        return null
    }

    override suspend fun addStory(story: Story){
        _stories.value.add(story)
    }

    override suspend fun clearStories() =
        _stories.value.clear()
}