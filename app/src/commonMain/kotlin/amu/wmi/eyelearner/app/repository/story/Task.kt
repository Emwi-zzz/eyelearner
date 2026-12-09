package amu.wmi.eyelearner.app.repository.story
import kotlinx.serialization.Serializable

@Serializable
enum class ResourceType{
    TITLE,
    HEADER,
    TEXT,
    INPUT_FIELD
}
@Serializable
data class Resource (
    val type: ResourceType,
    val value: String
)

@Serializable
data class Task (
    val id:String,
    val name:String,
    val resources:List<Resource>
)