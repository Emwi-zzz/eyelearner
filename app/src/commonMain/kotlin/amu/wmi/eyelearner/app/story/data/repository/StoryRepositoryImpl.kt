package amu.wmi.eyelearner.app.story.data.repository

import amu.wmi.eyelearner.app.presentation.RgbColor
import amu.wmi.eyelearner.app.story.domain.model.Story
import amu.wmi.eyelearner.app.story.data.local.StoryLocalDataSource
import amu.wmi.eyelearner.app.story.data.remote.StoryRemoteDataSource
import amu.wmi.eyelearner.app.story.domain.repository.StoryRepository
import amu.wmi.eyelearner.app.user.domain.model.User
import amu.wmi.eyelearner.story.dto.StoryDto
import amu.wmi.eyelearner.user.dto.UserDto


class StoryRepositoryImpl(
    private val localDataSource: StoryLocalDataSource,
    private val remoteDataSource: StoryRemoteDataSource
) : StoryRepository {

    override suspend fun getStory(storyID: String): Story? {
        // 1. Try local first, fallback to remote (or fetch remote directly depending on your strategy)
        return localDataSource.getStory(storyID) ?: remoteDataSource.getStoryById(storyID).toDomain()
    }

    override suspend fun getStories(): MutableList<Story> {
        val remoteStories: MutableList<Story> = remoteDataSource
            .getStories()
            .map { it.toDomain() }
            .toMutableList()

        localDataSource.setStories(remoteStories)

        return remoteStories
    }
}

private fun StoryDto.toDomain() = Story(
    id = id.orEmpty(),
    name = name,
    authors = authors,
    semester = semester,
    color = RgbColor(color, color, color),
    category = category,
)