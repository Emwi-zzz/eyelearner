package amu.wmi.eyelearner.app.story.data.repository

import amu.wmi.eyelearner.app.story.domain.model.Story
import amu.wmi.eyelearner.app.story.data.local.StoryLocalDataSource
import amu.wmi.eyelearner.app.story.domain.repository.StoryRepository


class StoryRepositoryImpl(
    private val localDataSource: StoryLocalDataSource,
//    private val remoteDataSource: StoreRemoteDataSource
) : StoryRepository {

    override suspend fun getStory(storyID : String): Story? =
        localDataSource.getStory(storyID)

    override suspend fun getStories(): MutableList<Story> =
        localDataSource.getStories()

    override suspend fun addStory(story: Story) =
        localDataSource.addStory(story)

}
