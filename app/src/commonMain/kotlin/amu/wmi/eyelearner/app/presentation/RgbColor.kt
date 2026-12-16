package amu.wmi.eyelearner.app.presentation

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.toArgb
import kotlinx.serialization.Serializable

@Serializable
data class RgbColor(
    val red: Int,
    val green: Int,
    val blue: Int,
    val alpha: Int = 255,
) {
    constructor(color: Color) : this(
        red   = (color.toArgb() shr 16) and 0xFF,
        green = (color.toArgb() shr 8)  and 0xFF,
        blue  = color.toArgb()          and 0xFF,
        alpha = (color.toArgb() shr 24) and 0xFF
    )

    fun toComposeColor(): Color = Color(red, green, blue, alpha)


    private fun toStorableInt(): Int =
        (alpha shl 24) or (red shl 16) or (green shl 8) or blue
    fun toStorableString(): String =
        toStorableInt().toUInt().toString(16).padStart(8, '0')

    companion object {
        private  fun fromStorableInt(value: Int): RgbColor = RgbColor(
            red   = (value shr 16) and 0xFF,
            green = (value shr 8)  and 0xFF,
            blue  = value           and 0xFF,
            alpha = (value shr 24)  and 0xFF
        )

        fun fromStorableString(hex: String): RgbColor {
            val clean = hex.removePrefix("#")
            val argb = clean.toLong(16).toInt()
            return fromStorableInt(argb)
        }
    }
}


