package amu.wmi.eyelearner.story.dto


import kotlinx.serialization.Serializable


@Serializable
data class ResourceDto(
    val id: String? = null,
    val type: String,
    val value: String,
)



@Serializable sealed interface GetResourcesResponse{

    @Serializable data class Success(val resources: List<ResourceDto>) : GetResourcesResponse
    @Serializable data class Failure(val message: String) : GetResourcesResponse
}

