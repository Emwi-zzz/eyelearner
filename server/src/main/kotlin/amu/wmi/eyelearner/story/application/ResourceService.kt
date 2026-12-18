package amu.wmi.eyelearner.story.application

import amu.wmi.eyelearner.story.application.usecase.GetAllStoriesUseCase
import amu.wmi.eyelearner.story.application.usecase.GetResourcesByIdsUseCase
import amu.wmi.eyelearner.story.application.usecase.GetResourcesByOwnerIdUseCase
import amu.wmi.eyelearner.story.application.usecase.GetStoryByIdUseCase
import amu.wmi.eyelearner.story.application.usecase.GetUserStoriesUseCase
import amu.wmi.eyelearner.story.contract.ResourceContract
import amu.wmi.eyelearner.story.contract.StoryContract
import amu.wmi.eyelearner.story.dto.GetResourcesResponse
import amu.wmi.eyelearner.story.dto.GetStoriesResponse
import amu.wmi.eyelearner.story.dto.GetStoryResponse
import org.springframework.stereotype.Service

@Service
class ResourceService(
    private val getResourcesByIdsUseCase: GetResourcesByIdsUseCase,
    private val getResourcesByOwnerIdUseCase: GetResourcesByOwnerIdUseCase,
) : ResourceContract {

    override suspend fun getResourcesByIds(ids: List<String>): GetResourcesResponse
        = getResourcesByIdsUseCase.execute(ids)

    override suspend fun getResourcesByOwnerId(ownerId: String): GetResourcesResponse
        = getResourcesByOwnerIdUseCase.execute(ownerId)
}