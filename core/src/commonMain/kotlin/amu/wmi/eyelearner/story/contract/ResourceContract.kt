package amu.wmi.eyelearner.story.contract

import amu.wmi.eyelearner.story.dto.GetResourcesResponse


interface ResourceContract {

    suspend fun getResourcesByOwnerId(ownerId : String): GetResourcesResponse

    suspend fun getResourcesByIds(ids : List<String>) : GetResourcesResponse
}