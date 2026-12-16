package amu.wmi.eyelearner.app.story.data.local

import amu.wmi.eyelearner.app.presentation.RgbColor
import amu.wmi.eyelearner.app.story.domain.model.Story
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow

interface StoryLocalDataSource {
    val storiesFlow : Flow<MutableList<Story>>
    suspend fun getStory(storyID : String): Story?
    suspend fun getStories(): MutableList<Story>


    suspend fun setStories(stories : MutableList<Story>){
        for (story in stories)
            addStory(story)
    }
    suspend fun addStory(story: Story)

    suspend fun clearStories()
}

class StoryLocalDataSourceImpl : StoryLocalDataSource {
    //private val _stories = MutableStateFlow<MutableList<Story>>(mutableListOf())
    private val _stories = MutableStateFlow(mutableListOf(
        Story(
            id = "1",
            name = "Zbieranie grzybów",
            authors = "Tomasz Grzybialski",
            semester = "2026/2027",
            color = RgbColor(82, 210, 126),
            tasks = mutableListOf()
        )
    ))
    override val storiesFlow: Flow<MutableList<Story>> = _stories.asStateFlow()

    override suspend fun getStories(): MutableList<Story> =
        _stories.value

    override suspend fun setStories(stories: MutableList<Story>) {
        _stories.value = stories
    }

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

