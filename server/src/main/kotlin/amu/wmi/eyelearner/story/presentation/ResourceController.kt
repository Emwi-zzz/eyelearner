package amu.wmi.eyelearner.story.presentation

import amu.wmi.eyelearner.story.ResourceEndpoints
import amu.wmi.eyelearner.story.StoryEndpoints
import amu.wmi.eyelearner.story.contract.ResourceContract
import amu.wmi.eyelearner.story.contract.StoryContract
import amu.wmi.eyelearner.story.dto.GetResourcesResponse
import amu.wmi.eyelearner.story.dto.GetStoriesResponse
import amu.wmi.eyelearner.story.dto.GetStoryResponse
import org.springframework.beans.factory.annotation.Qualifier
import org.springframework.web.bind.annotation.GetMapping
import org.springframework.web.bind.annotation.PathVariable
import org.springframework.web.bind.annotation.RestController

@RestController
class ResourceController(
    @Qualifier("resourceService")
    private val service: ResourceContract,
) : ResourceContract {

    @GetMapping(ResourceEndpoints.BY_IDS)
    override suspend fun getResourcesByIds(
        @PathVariable ids: List<String>,
    ): GetResourcesResponse

        = service.getResourcesByIds(ids)

    @GetMapping(ResourceEndpoints.BY_OWNER)
    override suspend fun getResourcesByOwnerId(
        @PathVariable ownerId: String,
    ): GetResourcesResponse

    = service.getResourcesByOwnerId(ownerId)


}
