package amu.wmi.eyelearner.story.dto

import kotlinx.serialization.Serializable


@Serializable
data class TaskDto(
    val id: String? = null,
    val name: String,
)





@Serializable sealed interface GetTaskResponse{

    @Serializable data class Success(val task: TaskDto) : GetTaskResponse
    @Serializable data class Failure(val message: String) : GetTaskResponse

}
