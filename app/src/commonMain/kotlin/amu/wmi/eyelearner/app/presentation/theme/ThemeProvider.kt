package amu.wmi.eyelearner.app.presentation.theme

import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.runtime.staticCompositionLocalOf
import androidx.compose.runtime.LaunchedEffect
import eyelearner.app.generated.resources.Res
import eyelearner.app.generated.resources.allFontResources
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import org.jetbrains.compose.resources.Font


@Composable fun AppThemeProvider(themeManager: ThemeManager = GlobalThemeManager.instance, content: @Composable () -> Unit,) {

    // Baloo 2 is the rounded display typeface used throughout the interface.
    // Register all available weights so headings and body text keep a consistent rhythm.
    val balooRegular = Res.allFontResources["Baloo2_Regular"]
    val balooMedium = Res.allFontResources["Baloo2_Medium"]
    val balooSemiBold = Res.allFontResources["Baloo2_SemiBold"]
    val balooBold = Res.allFontResources["Baloo2_Bold"]
    val balooExtraBold = Res.allFontResources["Baloo2_ExtraBold"]

    val balooFontFamily = if (
        balooRegular != null && balooMedium != null &&
        balooSemiBold != null && balooBold != null && balooExtraBold != null
    ) {
        FontFamily(
            Font(balooRegular, FontWeight.Normal),
            Font(balooMedium, FontWeight.Medium),
            Font(balooSemiBold, FontWeight.SemiBold),
            Font(balooBold, FontWeight.Bold),
            Font(balooExtraBold, FontWeight.ExtraBold)
        )
    } else {
        FontFamily.Default
    }

    LaunchedEffect(balooFontFamily) {
        themeManager.updateFonts(
            titleFont = balooFontFamily,
            textFont = balooFontFamily
        )
    }

    CompositionLocalProvider(LocalThemeManager provides themeManager) {
        content()
    }
}

val LocalThemeManager = staticCompositionLocalOf<ThemeManager> {
    error("ThemeManager not provided. Wrap your root composable in AppThemeProvider.")
}

object GlobalThemeManager {
    val instance: ThemeManager by lazy { ThemeManager() }
}





