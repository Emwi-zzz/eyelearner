package amu.wmi.eyelearner.Story.dto

import kotlinx.serialization.Serializable

@Serializable
data class StoryDto(
    val id: String? = null, // Null on create, present on read/update
    val name: String,
    val authors: String,
    val semester: String,
    val color: Int,
    val category: String,
    val tasks: List<String> = emptyList()
)