package amu.wmi.eyelearner.story.application.usecase

import amu.wmi.eyelearner.story.dto.GetStoryResponse
import amu.wmi.eyelearner.story.domain.repository.StoryRepository
import org.springframework.stereotype.Component

@Component
class GetStoryByIdUseCase(private val storyRepository: StoryRepository) {
    suspend fun execute(storyID: String): GetStoryResponse {
        val story = storyRepository.findById(storyID)
        if(story ==  null)
            return GetStoryResponse.Failure("Story with this ID does not exist")

        return GetStoryResponse.Success(story.toDto())
    }
}

