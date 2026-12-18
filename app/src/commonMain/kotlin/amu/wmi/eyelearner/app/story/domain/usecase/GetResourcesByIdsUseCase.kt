package amu.wmi.eyelearner.app.story.domain.usecase

import amu.wmi.eyelearner.app.story.domain.model.Story
import amu.wmi.eyelearner.app.story.domain.repository.ResourceRepository
import amu.wmi.eyelearner.app.story.domain.repository.StoryRepository
import amu.wmi.eyelearner.common.Resource


class GetResourcesByIdsUseCase(private val resourceRepository: ResourceRepository) {
    suspend operator fun invoke(resourcesIds: List<String>): Result<List<Resource>> =
        Result.success(resourceRepository.getResources(resourcesIds))
}