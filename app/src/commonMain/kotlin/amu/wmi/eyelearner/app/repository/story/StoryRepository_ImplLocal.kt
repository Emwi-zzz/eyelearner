package amu.wmi.eyelearner.app.repository.story

import amu.wmi.eyelearner.app.repository.resource.Task


class StoryRepository_ImplLocal(
    private val localDataSource: StoryLocalDataSource
) : StoryRepository {

    override suspend fun getStory(storyID : String): Story? =
        localDataSource.getStory(storyID)

    override suspend fun getStories(): MutableList<Story> =
        localDataSource.getStories()

    override suspend fun addStory(story: Story) =
        localDataSource.addStory(story)

    override suspend fun getTask(storyId: String, taskId: String): Task? =
        getStory(storyId)?.tasks?.firstOrNull {it.id ==taskId}

}
