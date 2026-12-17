package amu.wmi.eyelearner.story.application.usecase

import amu.wmi.eyelearner.story.domain.model.ResourceDb
import amu.wmi.eyelearner.story.domain.model.TaskDb
import amu.wmi.eyelearner.story.domain.repository.ResourceRepository
import amu.wmi.eyelearner.story.domain.repository.StoryRepository
import amu.wmi.eyelearner.story.domain.repository.TaskRepository
import amu.wmi.eyelearner.story.dto.GetResourcesResponse
import amu.wmi.eyelearner.story.dto.GetStoriesResponse
import amu.wmi.eyelearner.story.dto.GetTaskResponse
import amu.wmi.eyelearner.story.dto.ResourceDto
import amu.wmi.eyelearner.story.dto.TaskDto
import org.springframework.stereotype.Component



@Component
class GetResourcesByIdsUseCase(
    private val resourceRepository: ResourceRepository,
) {
    suspend fun execute(resourceIds: List<String>): GetResourcesResponse {
        val resources = resourceIds.mapNotNull { id ->
            resourceRepository.findById(id)?.toDto()
        }
        return GetResourcesResponse.Success(resources)
    }
}



internal fun ResourceDb.toDto() = ResourceDto(
    id = id,
    type = type,
    value = value,
)