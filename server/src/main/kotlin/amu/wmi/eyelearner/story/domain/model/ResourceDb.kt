import amu.wmi.eyelearner.common.Resource
import kotlinx.serialization.Serializable

@Serializable data class ResourceDb(
    val id: String,
    val type: String,
    val value: String,

    val ownerId : String,
    val ownerType : String
)

enum class ResourceOwnerType{
    TASK,
    STORY,
}


fun Resource.toDb(uuid : String, ownerId : String, ownerType : ResourceOwnerType) = ResourceDb(
    id = uuid,
    type = type.toString(),
    value = value,

    ownerId = ownerId,
    ownerType = ownerType.toString()
)