package amu.wmi.eyelearner.app.theme

import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.runtime.staticCompositionLocalOf
import androidx.compose.runtime.LaunchedEffect
import eyelearner.app.generated.resources.Res
import eyelearner.app.generated.resources.allFontResources
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.font.Font
import org.jetbrains.compose.resources.Font


@Composable fun AppThemeProvider(themeManager: ThemeManager = GlobalThemeManager.instance, content: @Composable () -> Unit,) {

    // Use the exact file name without the .ttf extension
    // Baloo 2 is used consistently for headings and body text. Dongle was
    // noticeably narrow at small sizes and made labels harder to read.
    val regular = Res.allFontResources["Baloo2_Regular"]
    val medium = Res.allFontResources["Baloo2_Medium"]
    val semiBold = Res.allFontResources["Baloo2_SemiBold"]
    val bold = Res.allFontResources["Baloo2_Bold"]
    val extraBold = Res.allFontResources["Baloo2_ExtraBold"]

    val balooFontFamily = FontFamily(
        *listOfNotNull(
            regular?.let { Font(it, FontWeight.Normal) },
            medium?.let { Font(it, FontWeight.Medium) },
            semiBold?.let { Font(it, FontWeight.SemiBold) },
            bold?.let { Font(it, FontWeight.Bold) },
            extraBold?.let { Font(it, FontWeight.ExtraBold) },
        ).toTypedArray()
    )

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





