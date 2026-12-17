package amu.wmi.eyelearner.story.application.usecase

import amu.wmi.eyelearner.story.domain.model.ResourceDb
import amu.wmi.eyelearner.story.domain.repository.ResourceRepository
import amu.wmi.eyelearner.story.dto.GetResourcesResponse
import amu.wmi.eyelearner.story.dto.ResourceDto
import org.springframework.stereotype.Component


@Component
class GetResourcesByOwnerIdUseCase(
    private val resourceRepository: ResourceRepository,
) {
    suspend fun execute(ownerId: String): GetResourcesResponse {
        val resources: List<ResourceDto> = resourceRepository
            .findByOwnerId(ownerId)
            .map { it.toDto() }

        return GetResourcesResponse.Success(resources)
    }
}

