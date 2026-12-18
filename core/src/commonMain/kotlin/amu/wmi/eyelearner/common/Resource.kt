package amu.wmi.eyelearner.common

import amu.wmi.eyelearner.app.presentation.theme.ThemeColor
import amu.wmi.eyelearner.story.dto.ResourceDto
import kotlinx.serialization.Serializable
import kotlinx.serialization.Transient
import kotlinx.serialization.json.Json


@Serializable data class Resource(
    val id: String,
    val type: ResourceType,
    val value: String,

    val index: Int
){

    fun toResource(index: Int): Pair<Int, Resource> {
        val next = index + 1
        return next to this
    }


    @Serializable data class Title(
        val text: String,
        val textSize: Float = 40f,
        val textColor: ThemeColor = ThemeColor.MAIN_TEXT,
        val horizontalAlligment: HorizontalAlligment = HorizontalAlligment.START
    ) : Resourcable {
        override val resourceType get() = ResourceType.TITLE
    }

    @Serializable data class Header(
        val text: String,
        val textSize: Float = 30f,
        val textColor: ThemeColor = ThemeColor.TEXT,
        val horizontalAlligment: HorizontalAlligment = HorizontalAlligment.START
    ) : Resourcable {
        override val resourceType get() = ResourceType.HEADER
    }

    @Serializable data class Text(
        val text: String,
        val textSize: Float = 20f,
        val textColor: ThemeColor = ThemeColor.SECONDARY_TEXT,
        val horizontalAlligment: HorizontalAlligment = HorizontalAlligment.START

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
        val buttonData: ButtonData,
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

        val useCustomColor:Boolean = false,
        val customColor: RgbColor = RgbColor(0,0,0),


        val isButton: Boolean = false,
        val buttonData: ButtonData = ButtonData(ButtonType.NONE, "")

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



        @Serializable  class ButtonData(
            val buttonType : ButtonType,
            val value : String, // for example storyId or taskId that will be opened

        )
        enum class ButtonType{
            NONE,

            CHECK_PREVIOUS_INPUT,

            SAVE_CHANGES,
            FINISH_TASK,
            OPEN_TASK,            // Task
            OPEN_STORY,            // Story
        }


        enum class HorizontalAlligment{ START, CENTER, END }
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

    fun toResource(): Resource {
        return Resource(
            id = "",
            type = resourceType,
            value = Json.encodeToString(serializer(), this),
            index = 0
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
