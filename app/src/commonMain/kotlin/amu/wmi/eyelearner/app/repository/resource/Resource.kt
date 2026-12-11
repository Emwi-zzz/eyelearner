package amu.wmi.eyelearner.app.repository.resource

import kotlinx.serialization.Serializable
import kotlinx.serialization.json.Json
import kotlin.String

interface Resourcable {
    fun toResource(): Resource
}

@Serializable enum class ResourceType {
    TITLE,                  // value is just a string text which will be the title
    HEADER,                 // value is just a string text which will be the header
    TEXT,                   // value is just a string text which will be the text
    INPUT_FIELD,            // value is just a string text which will be the placeholder inside input field
    RESOURCES,              // value is a Json which is a List<Resource>
    BUTTON,                 // value is text inside button
}
@Serializable data class Resource(
    val id: String,
    val type: ResourceType,
    val value: String
)




// Impl
    @Serializable data class Title(val id: String, val size: int) : Resourcable {
        override fun toResource(): Resource = Resource(
            id = id,
            type = ResourceType.RESOURCES,
            value = Json.encodeToString(this)
        )
    }
    @Serializable data class Resources(val id: String, val resources: List<Resource>) : Resourcable {
        override fun toResource(): Resource = Resource(
            id = id,
            type = ResourceType.RESOURCES,
            value = Json.encodeToString(this)
        )
    }


// Helpers
    inline fun <reified T> GetFromJson(resource: Resource): T {
        return Json.decodeFromString<T>(resource.value)
    }

    inline fun <reified T> ToJson(t: T): String {
        return Json.encodeToString(t)
    }



