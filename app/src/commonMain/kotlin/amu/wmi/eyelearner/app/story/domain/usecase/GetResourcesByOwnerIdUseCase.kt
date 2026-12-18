package amu.wmi.eyelearner.app.story.domain.usecase

import amu.wmi.eyelearner.app.story.domain.model.Story
import amu.wmi.eyelearner.app.story.domain.repository.ResourceRepository
import amu.wmi.eyelearner.common.Resource


class GetResourcesByOwnerIdUseCase(private val resourcesRepository : ResourceRepository) {
    suspend operator fun invoke(ownerId : String): Result<List<Resource>> =
        Result.success(resourcesRepository.getResources(ownerId))
}