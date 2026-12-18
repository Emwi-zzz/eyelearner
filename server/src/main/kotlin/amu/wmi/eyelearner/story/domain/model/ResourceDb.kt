package amu.wmi.eyelearner.story.domain.model

import amu.wmi.eyelearner.common.RgbColor
import amu.wmi.eyelearner.common.getUUID
import amu.wmi.eyelearner.story.dto.ResourceDto
import amu.wmi.eyelearner.story.dto.StoryDto
import kotlinx.serialization.Serializable
import kotlinx.serialization.Transient
import kotlinx.serialization.json.Json



@Serializable data class ResourceDb(
    val id: String = getUUID(),
    val type: String,
    val value: String,

    val ownerId : String,
    val ownerType : String
){

    fun toResource(index: Int): Pair<Int, ResourceDb> {
        val next = index + 1
        return next to this
    }


    //    Resources
    @Serializable data class Title(
        val text: String,
        val textSize: Float = 28f,
        val textColor: ThemeColor = ThemeColor.MAIN_TEXT
    ) : ResourcableDb {
        override val resourceType get() = ResourceType.TITLE
    }

    @Serializable data class Header(
        val text: String,
        val textSize: Float = 100f,
        val textColor: ThemeColor = ThemeColor.TEXT
    ) : ResourcableDb {
        override val resourceType get() = ResourceType.HEADER
    }

    @Serializable data class Text(
        val text: String,
        val textSize: Float = 30f,
        val textColor: ThemeColor = ThemeColor.SECONDARY_TEXT
    ) : ResourcableDb {
        override val resourceType get() = ResourceType.TEXT
    }

    @Serializable data class InputField(
        val placeHolderText: String,
        val textSize: Float = 10f,
        val textColor: ThemeColor = ThemeColor.SECONDARY_TEXT,
        val inputFieldColor: ThemeColor = ThemeColor.MAIN_PANEL
    ) : ResourcableDb {
        override val resourceType get() = ResourceType.INPUT_FIELD
    }

    @Serializable data class Button(
        val buttonType: ButtonType,
        val buttonText: String,
        val textSize: Float =20f,
        val textColor: ThemeColor = ThemeColor.SECONDARY_TEXT,
        val buttonColor: ThemeColor = ThemeColor.MAIN_PANEL
    ) : ResourcableDb {
        override val resourceType get() = ResourceType.BUTTON
    }
    enum class ButtonType{
        NONE,

        CHECK_PREVIOUS_INPUT,

        SAVE_CHANGES,
        FINISH_TASK,
        OPEN_TASK,            // Task
        OPEN_STORY,            // Story
    }

    @Serializable data class Box(
        val height: Float = 130f,
        val color: RgbColor,
    ) : ResourcableDb {
        override val resourceType get() = ResourceType.BOX
    }

    @Serializable data class Spacer(
        val height: Float = 20f,
    ) : ResourcableDb {
        override val resourceType get() = ResourceType.SPACER
    }

    @Serializable data class Resources(
        val resources: List<String> = listOf(),

        val putInsideCard: Boolean = false,
        val cardColor: ThemeColor = ThemeColor.SECONDARY_PANEL,
    ) : ResourcableDb
    { override val resourceType get() = ResourceType.RESOURCES }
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
enum class ResourceOwnerType{
    TASK,
    STORY
}
enum class ThemeColor {
    // App theme colors
    MAIN_PANEL,
    SECONDARY_PANEL,
    INTERACTIBLE_PANEL,
    MAIN_TEXT,
    TEXT,
    SECONDARY_TEXT,
    TERTIARY_TEXT,
    BUTTON_GREEN,
    BUTTON_RED,

    // Creature theme colors
    CREATURE_EYE,
    CREATURE_BODY,
    CREATURE_BACKGROUND_BODY,
    CREATURE_BACKGROUND,
}


@Serializable sealed interface ResourcableDb {
    @Transient
    val resourceType: ResourceType

    fun toResource(resourceId : String, ownerId: String, ownerType : ResourceOwnerType): ResourceDb {
        return ResourceDb(
            id = resourceId,
            type = resourceType.toString(),
            value = Json.encodeToString(serializer(), this),

            ownerId = ownerId,
            ownerType = ownerType.toString()
        )
    }
}




