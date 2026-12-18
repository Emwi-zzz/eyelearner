package amu.wmi.eyelearner.app.presentation

import amu.wmi.eyelearner.common.RgbColor
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.toArgb
import kotlinx.serialization.Serializable



fun RgbColor.toComposeColor(): Color =
    Color(red = red, green = green, blue = blue, alpha = alpha)

fun Color.toRgbColor(): RgbColor {
    val argb = toArgb()
    return RgbColor(
        red   = (argb shr 16) and 0xFF,
        green = (argb shr 8)  and 0xFF,
        blue  = argb           and 0xFF,
        alpha = (argb shr 24)  and 0xFF,
    )
}