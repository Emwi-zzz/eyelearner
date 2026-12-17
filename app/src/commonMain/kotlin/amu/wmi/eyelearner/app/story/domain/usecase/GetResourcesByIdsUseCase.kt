package amu.wmi.eyelearner.app.story.domain.usecase

import amu.wmi.eyelearner.app.story.domain.model.Resource
import amu.wmi.eyelearner.app.story.domain.model.Story
import amu.wmi.eyelearner.app.story.domain.repository.ResourceRepository
import amu.wmi.eyelearner.app.story.domain.repository.StoryRepository


class GetResourcesByIdsUseCase(private val resourceRepository: ResourceRepository) {
    suspend operator fun invoke(resourcesIds: List<String>): Result<List<Resource>> =
        Result.success(resourceRepository.getResources(resourcesIds))
}