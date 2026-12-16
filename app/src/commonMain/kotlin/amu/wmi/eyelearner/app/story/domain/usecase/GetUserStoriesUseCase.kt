package amu.wmi.eyelearner.app.story.domain.usecase

import amu.wmi.eyelearner.app.story.domain.model.Story
import amu.wmi.eyelearner.app.story.domain.repository.StoryRepository


class GetUserStoriesUseCase(private val storyRepository: StoryRepository) {
    suspend operator fun invoke(): Result<List<Story>> =
        Result.success(emptyList())
}