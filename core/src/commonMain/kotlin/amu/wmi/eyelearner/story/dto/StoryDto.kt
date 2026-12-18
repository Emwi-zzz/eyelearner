package amu.wmi.eyelearner.story.dto

import kotlinx.serialization.Serializable

@Serializable
data class StoryDto(
    val id: String? = null, // Null on create, present on read/update
    val name: String,
    val authors: String,
    val semester: String,
    val color: String,
    val category: String,
    val tasks: List<String> = emptyList()
)







@Serializable
sealed interface GetStoryResponse {
    @Serializable
    data class Success(val story: StoryDto) : GetStoryResponse

    data class Error(val message: String) : GetStoryResponse

}


@Serializable
sealed interface GetStoriesResponse {

    @Serializable data class Success(val stories: List<StoryDto>) : GetStoriesResponse
    @Serializable data class NotImplemented(val stories: List<StoryDto>) : GetStoriesResponse

}