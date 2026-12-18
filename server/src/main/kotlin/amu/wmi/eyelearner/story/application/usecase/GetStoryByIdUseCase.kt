package amu.wmi.eyelearner.story.application.usecase

import amu.wmi.eyelearner.story.domain.model.StoryDb
import amu.wmi.eyelearner.story.dto.GetStoryResponse
import amu.wmi.eyelearner.story.domain.repository.StoryRepository
import amu.wmi.eyelearner.story.dto.StoryDto
import org.springframework.stereotype.Component

@Component
class GetStoryByIdUseCase(private val storyRepository: StoryRepository) {
    suspend fun execute(storyID: String): GetStoryResponse {
        val story = storyRepository.findById(storyID)
        if(story ==  null)
            return GetStoryResponse.Error("Story with this ID does not exist")

        return GetStoryResponse.Success(story.toDto())
    }
}

internal fun StoryDb.toDto() = StoryDto(
    id = id,
    name = name,
    authors = authors,
    semester = semester,
    color = color,
    category = category,
)
