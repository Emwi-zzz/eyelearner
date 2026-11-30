package amu.wmi.eyelearner.app.repository.story


class UserRepository_ImplLocal(
    private val sessionLocalDataSource: StoryLocalDataSource
) : StoryRepository {

    override suspend fun getStory(storyID : String): Story? =
        sessionLocalDataSource.getStory(storyID)

    override suspend fun getStories(): MutableList<Story> =
        sessionLocalDataSource.getStories()

    override suspend fun addStory(story: Story) =
        sessionLocalDataSource.addStory(story)

}
