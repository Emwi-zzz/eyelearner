package amu.wmi.eyelearner.app.presentation.theme

import amu.wmi.eyelearner.app.presentation.toComposeColor
import androidx.compose.ui.graphics.Color

import androidx.compose.runtime.setValue
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.sp
import androidx.compose.ui.unit.TextUnit

data class AppFonts(
    val titleFontFamily: FontFamily = FontFamily.Default,
    val textFontFamily: FontFamily = FontFamily.Default,
)

data class ThemePack(
    val appTheme: AppTheme,
    val creatureTheme: CreatureTheme,
)
    //#region packs
    val defaultThemePack = ThemePack(
        appTheme = defaultApp_DarkTheme,
        creatureTheme = defaultCreature_PinkTheme,
    )
    // val defaultThemePack = ThemePack(
    //     appTheme = defaultApp_LightGreenTheme,
    //     creatureTheme = defaultCreature_LightGreenTheme,
    // )
    //
    // val defaultThemePack = ThemePack(
    //     appTheme = defaultApp_DarkTheme,
    //     creatureTheme = defaultCreature_DarkBlueTheme,
    // )
    //
    // val defaultThemePack = ThemePack(
    //     appTheme = defaultApp_LightGreyTheme,
    //     creatureTheme = defaultCreature_LightGreyTheme,
    // )
    //#endregion


class ThemeManager {

//    DO NOT CALL ON THESE TO GET COLOR DO NOT MAKE THEM PUBLIC
//    USE getColor IF YOU WANT COLOR OR getTitleFont/getTextFont IF YOU WANT FONT

//    my best regards,
//    Szymon Dąbrowski
    private var appTheme: AppTheme by mutableStateOf(defaultThemePack.appTheme)
    private var creatureTheme: CreatureTheme by mutableStateOf(defaultThemePack.creatureTheme)
    private var fonts: AppFonts by mutableStateOf(AppFonts())




    fun updateFonts(titleFont: FontFamily, textFont: FontFamily) {
        fonts = fonts.copy(
            titleFontFamily = titleFont,
            textFontFamily = textFont
        )
    }


    fun getTitleFont(
        color: Color = appTheme.mainText_color.toComposeColor(),
        fontSize: TextUnit  = 20.sp,
        fontWeight: FontWeight = FontWeight.SemiBold,
        fontStyle: FontStyle = FontStyle.Normal,
        letterSpacing: TextUnit  = 0.5.sp
    ) : TextStyle =
        TextStyle(
            fontFamily = fonts.titleFontFamily,
            fontSize = fontSize,
            fontWeight = fontWeight,
            fontStyle = fontStyle,
            letterSpacing = letterSpacing,
            color = color
        )

    fun getTextFont(
        color: Color = appTheme.mainText_color.toComposeColor(),
        fontSize: TextUnit  = 20.sp,
        fontWeight: FontWeight = FontWeight.SemiBold,
        fontStyle: FontStyle = FontStyle.Normal,
        letterSpacing: TextUnit  = 0.5.sp
    ) : TextStyle
        = TextStyle(
            fontFamily = fonts.textFontFamily,
            fontSize = fontSize,
            fontWeight = fontWeight,
            fontStyle = fontStyle,
            letterSpacing = letterSpacing,
            color = color
        )

    fun getColor(themeColor: ThemeColor): Color
        = when (themeColor) {
            // App theme colors
            ThemeColor.MAIN_PANEL          -> appTheme.mainPanel_color
            ThemeColor.SECONDARY_PANEL     -> appTheme.secondaryPanel_color
            ThemeColor.INTERACTIBLE_PANEL  -> appTheme.interactiblePanel_color
            ThemeColor.MAIN_TEXT           -> appTheme.mainText_color
            ThemeColor.TEXT                -> appTheme.text_color
            ThemeColor.SECONDARY_TEXT      -> appTheme.secondaryText_color
            ThemeColor.TERTIARY_TEXT       -> appTheme.tertiaryText_color
            ThemeColor.BUTTON_GREEN        -> appTheme.buttonGreen
            ThemeColor.BUTTON_RED          -> appTheme.buttonRed

            // Creature theme colors
            ThemeColor.CREATURE_EYE              -> creatureTheme.eye_color
            ThemeColor.CREATURE_BODY             -> creatureTheme.body_color
            ThemeColor.CREATURE_BACKGROUND_BODY  -> creatureTheme.backgroundBody_color
            ThemeColor.CREATURE_BACKGROUND       -> creatureTheme.background_color

        }.toComposeColor()

}




