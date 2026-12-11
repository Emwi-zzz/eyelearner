package amu.wmi.eyelearner.app.repository.resource

import amu.wmi.eyelearner.app.navigation.RgbColor
import amu.wmi.eyelearner.app.theme.ThemeColor
import kotlinx.serialization.json.Json
import kotlin.String
import kotlinx.serialization.Serializable
import kotlinx.serialization.Transient

@Serializable // Add this annotation
sealed interface Resourcable {
    @Transient
    val resourceType: ResourceType

    fun toResource(): Resource = Resource(
        id = "",
        type = resourceType,
        value = Json.encodeToString(this)
    )
}

@Serializable enum class ResourceType {
    TITLE,
    HEADER,
    TEXT,
    INPUT_FIELD,
    RESOURCES,
    BUTTON,
    BOX,
    SPACER,
}

@Serializable data class Resource(
    val id: String,
    val type: ResourceType,
    val value: String,
){

    @Serializable data class Title(
        val title: String,
        val textSize: Float = 28f,
        val textColor: ThemeColor = ThemeColor.MAIN_TEXT
    ) : Resourcable {
        override val resourceType get() = ResourceType.TITLE
    }

    @Serializable data class Header(
        val header: String,
        val textSize: Float = 100f,
        val textColor: ThemeColor = ThemeColor.TEXT
    ) : Resourcable {
        override val resourceType get() = ResourceType.HEADER
    }

    @Serializable data class Text(
        val text: String,
        val textSize: Float = 30f,
        val textColor: ThemeColor = ThemeColor.SECONDARY_TEXT
    ) : Resourcable {
        override val resourceType get() = ResourceType.TEXT
    }

    @Serializable data class InputField(
        val placeHolderText: String,
        val textSize: Float = 100f,
        val textColor: ThemeColor = ThemeColor.SECONDARY_TEXT
    ) : Resourcable {
        override val resourceType get() = ResourceType.INPUT_FIELD
    }

    @Serializable data class Button(
        val buttonText: String,
        val textSize: Float = 100f,
        val textColor: ThemeColor = ThemeColor.SECONDARY_TEXT,
        val buttonColor: ThemeColor = ThemeColor.MAIN_PANEL
    ) : Resourcable {
        override val resourceType get() = ResourceType.BUTTON
    }

    @Serializable data class Box(
        val height: Float = 130f,
        val color: RgbColor,
    ) : Resourcable {
        override val resourceType get() = ResourceType.BOX
    }

    @Serializable data class Spacer(
        val height: Float = 20f,
    ) : Resourcable {
        override val resourceType get() = ResourceType.SPACER
    }

    @Serializable data class Resources(
        val resources: List<Resource> = listOf(),
    ) : Resourcable {
        override val resourceType get() = ResourceType.RESOURCES
    }
}



// Helpers
@PublishedApi
internal val json = Json { ignoreUnknownKeys = true }

    inline fun <reified T : Resourcable> GetFromJson(resource: Resource): T {
        return json.decodeFromString<T>(resource.value)
    }

    inline fun <reified T> ToJson(t: T): String {
        return Json.encodeToString(t)
    }


