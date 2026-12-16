package amu.wmi.eyelearner.app.repository.resource

import amu.wmi.eyelearner.app.navigation.RgbColor
import amu.wmi.eyelearner.app.theme.ThemeColor
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.launch
import kotlinx.serialization.json.Json
import kotlin.String
import kotlinx.serialization.Serializable
import kotlinx.serialization.Transient
import kotlin.collections.component1
import kotlin.collections.component2

@Serializable // Add this annotation
sealed interface Resourcable {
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






fun getResources(resourcables : List<Resourcable>) : List<Resource>{
    var resources : List<Resource> = listOf()

    var i = 0
    for (resourcable in resourcables){
        var (index, resource) = resourcable.toResource(i)
        resources = resources + resource
        i++
    }

    return resources
}






class ResourceNavigator(
    private val storyId: String,
    private val onOpenTask: (taskId: String) -> Unit,
) {

    fun handleIntent(intent: ResourceIntent) {

        when (intent) {
            is ResourceIntent.Click -> {
                val (index, buttonType) = intent


                if (buttonType == Resource.ButtonType.OPEN_TASK) {
                    //                    Get task ID based on resource ID as the resource wil be accesbile here
                    onOpenTask("")
                }
            }


            is ResourceIntent.Input -> {
                val (index, value) = intent
                //                handleInput(index, value)
            }
        }
    }

}
sealed interface ResourceIntent {
    data class Click(val index: Int, val buttonType: Resource.ButtonType) : ResourceIntent

    data class Input(val index: Int, val value: String) : ResourceIntent
}


