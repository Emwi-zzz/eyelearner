package amu.wmi.eyelearner.app.story.domain.model

import amu.wmi.eyelearner.app.presentation.RgbColor
import amu.wmi.eyelearner.story.dto.StoryDto
import androidx.compose.ui.graphics.Color
import kotlinx.serialization.Serializable
import kotlinx.serialization.KSerializer
import kotlinx.serialization.descriptors.PrimitiveKind
import kotlinx.serialization.descriptors.PrimitiveSerialDescriptor
import kotlinx.serialization.descriptors.SerialDescriptor
import kotlinx.serialization.encoding.Decoder
import kotlinx.serialization.encoding.Encoder

object ColorSerializer : KSerializer<Color> {
    override val descriptor: SerialDescriptor =
        PrimitiveSerialDescriptor("Color", PrimitiveKind.LONG)

    override fun serialize(encoder: Encoder, value: Color) {
        encoder.encodeLong(value.value.toLong())
    }

    override fun deserialize(decoder: Decoder): Color {
        return Color(decoder.decodeLong())
    }
}


@Serializable
data class Story(
    val id: String,
    val name: String,
    val authors: String,
    val semester: String,
    val color: RgbColor,
    val category: String = "Kurs",
)


fun StoryDto.toDomain() = Story(
    id = id.orEmpty(),
    name = name,
    authors = authors,
    semester = semester,
    color = RgbColor.fromStorableString(color),
    category = category,
)
