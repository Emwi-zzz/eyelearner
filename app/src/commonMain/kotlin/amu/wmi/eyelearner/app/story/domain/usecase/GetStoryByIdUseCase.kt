package amu.wmi.eyelearner.app.story.domain.usecase

import amu.wmi.eyelearner.app.story.domain.model.Story
import amu.wmi.eyelearner.app.story.domain.repository.StoryRepository


class GetStoryByIdUseCase(private val storyRepository: StoryRepository) {
    suspend operator fun invoke(storyId: String): Result<Story?> =
        Result.success(storyRepository.getStory(storyId))
}