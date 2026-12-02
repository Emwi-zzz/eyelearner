package amu.wmi.eyelearner.app.repository.user

import kotlinx.serialization.Serializable

@Serializable
data class User(
    val id : String = "",
    val userName : String = "none",
    val avatarUri : String = "",
)