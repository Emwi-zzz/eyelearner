package amu.wmi.eyelearner.app.story.domain.model

import amu.wmi.eyelearner.story.dto.ResourceDto
import amu.wmi.eyelearner.story.dto.TaskDto
import kotlinx.serialization.Serializable

@Serializable
data class Task(
    val id: String,
    val name: String,
)



fun TaskDto.toDomain():  Task =
    Task(
        id = id ?: "",
        name = name,
    )
