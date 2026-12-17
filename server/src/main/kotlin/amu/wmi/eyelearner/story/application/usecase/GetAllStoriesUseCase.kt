package amu.wmi.eyelearner.story.application.usecase

import amu.wmi.eyelearner.story.dto.GetStoriesResponse
import amu.wmi.eyelearner.story.dto.StoryDto
import amu.wmi.eyelearner.story.domain.model.StoryDb
import amu.wmi.eyelearner.story.domain.repository.StoryRepository
import org.springframework.stereotype.Component


@Component
class GetAllStoriesUseCase(private val storyRepository: StoryRepository, ) {

    suspend fun execute(): GetStoriesResponse {
        val storiesDto = storyRepository.all().map { story ->
            story.toDto()
        }

        return GetStoriesResponse.Success(storiesDto)
    }
}

