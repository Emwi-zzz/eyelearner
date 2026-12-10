package amu.wmi.eyelearner.app.repository.resource

import kotlinx.serialization.Serializable
import kotlinx.serialization.json.Json
import kotlin.String

interface Resourcable {
    fun toResource(): Resource
}

@Serializable enum class ResourceType {
    TITLE,
    HEADER,
    TEXT,
    INPUT_FIELD,
    RESOURCES,
    BUTTON,
}
@Serializable data class Resource(
    val id: String,
    val type: ResourceType,
    val value: String
)

//    How to handle input and navigation on auto generated elements


// Impl
    @Serializable data class Resources(
        val id: String,
        val resources: List<Resource>
    ) : Resourcable {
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



