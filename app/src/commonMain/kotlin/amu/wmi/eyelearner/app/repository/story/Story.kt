package amu.wmi.eyelearner.app.repository.story

import kotlinx.serialization.Serializable

@Serializable
data class Story(
    val id: String,
    val name: String,
)