package amu.wmi.eyelearner.app.story.domain.model

import amu.wmi.eyelearner.app.presentation.RgbColor
import amu.wmi.eyelearner.app.presentation.theme.ThemeColor
import amu.wmi.eyelearner.story.dto.ResourceDto
import kotlinx.serialization.json.Json
import kotlin.String
import kotlinx.serialization.Serializable
import kotlinx.serialization.Transient


@Serializable data class Resource(
    val id: String,
    val type: ResourceType,
    val value: String,

//    this is local id and is defined by order in which element will be crated
    val index: Int
){

    fun toResource(index: Int): Pair<Int, Resource> {
        val next = index + 1
        return next to this
    }


//    Resources
    @Serializable data class Title(
        val text: String,
        val textSize: Float = 28f,
        val textColor: ThemeColor = ThemeColor.MAIN_TEXT
    ) : Resourcable {
        override val resourceType get() = ResourceType.TITLE
    }

    @Serializable data class Header(
        val text: String,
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
        val textSize: Float = 10f,
        val textColor: ThemeColor = ThemeColor.SECONDARY_TEXT,
        val inputFieldColor: ThemeColor = ThemeColor.MAIN_PANEL
    ) : Resourcable {
        override val resourceType get() = ResourceType.INPUT_FIELD
    }

    @Serializable data class Button(
        val buttonType: ButtonType,
        val buttonText: String,
        val textSize: Float =20f,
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

        val putInsideCard: Boolean = false,
        val cardColor: ThemeColor = ThemeColor.SECONDARY_PANEL,

        val isButton: Boolean = false,
        val buttonType: ButtonType = ButtonType.NONE

    ) : Resourcable {
        override val resourceType get() = ResourceType.RESOURCES

        override fun toResource(index: Int): Pair<Int, Resource> {
            var next = index + 1                    // this Resources node takes `index`
            val children = mutableListOf<Resource>()
            for (child in resources) {
                val (after, r) = child.toResource(next)
                next = after
                children += r
            }

            return next to Resource(
                id = "",
                type = resourceType,
                value = Json.encodeToString(serializer(), copy(resources = children)),
                index = index,
            )
        }
    }



    enum class ButtonType{
        NONE,

        CHECK_PREVIOUS_INPUT,

        SAVE_CHANGES,
        FINISH_TASK,
        OPEN_TASK,            // Task
        OPEN_STORY,            // Story
    }

}

    @Serializable
    enum class ResourceType {
        TITLE,
        HEADER,
        TEXT,
        INPUT_FIELD,
        RESOURCES,
        BUTTON,
        BOX,
        SPACER;

        companion object {
            fun fromString(value: String): ResourceType? =
                entries.firstOrNull { it.name.equals(value, ignoreCase = true) }
        }
    }

    @Serializable sealed interface Resourcable {
        @Transient
        val resourceType: ResourceType

        fun toResource(index: Int): Pair<Int, Resource> {
            val next = index + 1
            return next to Resource(
                id = "",
                type = resourceType,
                value = Json.encodeToString(serializer(), this),
                index = index,
            )
        }
    }


fun ResourceDto.toDomain(index : Int):  Resource =
    Resource(
        id = id ?: "",
        type = ResourceType.fromString(type) ?: ResourceType.TEXT,
        value = value,

        index = index,
    )
