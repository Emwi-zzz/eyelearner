package amu.wmi.eyelearner.app.navigation

import kotlinx.serialization.Serializable

@Serializable
sealed interface Route {

    @Serializable
    object Navigable : Route
    @Serializable
    data object Login : Route
    @Serializable
    data object Profile : Route

    @Serializable
    data object Home : Route

    @Serializable
    data object SearchStories : Route

    @Serializable
    data object MyStories : Route

    @Serializable
    data object Calendar : Route


    @Serializable
    data class Story (val storyId: String) : Route

    @Serializable
    data class Task (val storyId: String, val taskId: String) : Route

}

