package amu.wmi.eyelearner.common

import amu.wmi.eyelearner.app.presentation.theme.ThemeColor
import amu.wmi.eyelearner.story.dto.ResourceDto
import kotlinx.serialization.Serializable
import kotlinx.serialization.Transient
import kotlinx.serialization.json.Json


//Resource
//  Components which appear in task and stories
//  these can be headers images texts, exercises, coding input really anything
@Serializable data class Resource(
    val id: String,
    val type: ResourceType,
    val value: String,
){
    fun toResource():Resource = this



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
        val buttonData: ClickableData,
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
        val buttonData: ClickableData = ClickableData(ClickType.NONE, "")

    ) : Resourcable {
        override val resourceType get() = ResourceType.RESOURCES

        override fun toResource(): Resource {
            val children = mutableListOf<Resource>()
            for (child in resources)
                children += child.toResource()


            return Resource(
                id = "",
                type = resourceType,
                value = Json.encodeToString(serializer(), copy(resources = children)),
            )
        }
    }

    @Serializable data class MiniGame(
        val gridWidth: Int = 5,
        val gridHeight: Int = 5,
        val startX: Int = 0,
        val startY: Int = 0,
        val goalX: Int = 4,
        val goalY: Int = 4,
        val playerColor: RgbColor = RgbColor(80, 120, 255),
        val goalColor: RgbColor = RgbColor(80, 200, 120),
        val cellColor: RgbColor = RgbColor(40, 44, 52),
        val gridColor: RgbColor = RgbColor(28, 30, 36),
        val cellSize: Float = 44f,
        val cellGap: Float = 6f,
    ) : Resourcable {
        override val resourceType get() = ResourceType.MINI_GAME_A
    }


    @Serializable  class ClickableData(
            val clickableType : ClickType,
            val value : String,
                // for example storyId or taskId that will be opened,
                // could also be passed from front end

        )
        enum class ClickType{
            NONE,

            CHECK_PREVIOUS_INPUT,

            SAVE_CHANGES,
            FINISH_TASK,
            OPEN_TASK,            // Task
            OPEN_STORY,            // Story
        }

        enum class HorizontalAlligment{ START, CENTER, END }



}



//Resource args
//  These are user interaction with elements
//  for example code in code window or positon of chess pieces in chess puzzle
//  this is what will be send to taskChecker and what will be graded
@Serializable data class ResourceArgs(
    val id: String,
    val resourceId: String,
    val value: String,
){

    @Serializable data class TextInput(
        val text: String
    ){}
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
    SPACER,
    MINI_GAME_A

    ;

    companion object {
        fun fromString(value: String): ResourceType? =
            entries.firstOrNull { it.name.equals(value, ignoreCase = true) }
    }
}

@Serializable sealed interface Resourcable {
    @Transient
    val resourceType: ResourceType

    fun toResource(): Resource
        = Resource(
            id = "",
            type = resourceType,
            value = Json.encodeToString(serializer(), this),
        )

}


fun ResourceDto.toDomain(index : Int):  Resource =
    Resource(
        id = id ?: "",
        type = ResourceType.fromString(type) ?: ResourceType.TEXT,
        value = value,
    )




fun getResources(vararg resourcables: Resourcable): List<Resource> =
    resourcables.map { resourcable -> resourcable.toResource() }




@PublishedApi internal val json = Json { ignoreUnknownKeys = true }
inline fun <reified T : Resourcable> GetFromJson(resource: Resource): T {
    return json.decodeFromString<T>(resource.value)
}
inline fun <reified T> ToJson(t: T): String {
    return Json.encodeToString(t)
}



