package amu.wmi.eyelearner.app.presentation.theme

import amu.wmi.eyelearner.common.RgbColor
import amu.wmi.eyelearner.common.toRgbColor


data class AppTheme(
    val mainPanel_color: RgbColor,
    val secondaryPanel_color: RgbColor,
    val interactiblePanel_color: RgbColor,

    val mainText_color: RgbColor,
    val text_color: RgbColor,
    val secondaryText_color: RgbColor,
    val tertiaryText_color: RgbColor,

    val buttonGreen: RgbColor,
    val buttonRed: RgbColor,
)
    //#region packs
    val defaultApp_DarkTheme = AppTheme(
        mainPanel_color          = "#262626".toRgbColor(),
        secondaryPanel_color     = "#313131".toRgbColor(),
        interactiblePanel_color  = "#484848".toRgbColor(),

        mainText_color           = "#ffffff".toRgbColor(),
        text_color               = "#D9D9D9".toRgbColor(),
        secondaryText_color      = "#AFAFAF".toRgbColor(),
        tertiaryText_color       = "#848484".toRgbColor(),

        buttonGreen              = "#48784D".toRgbColor(),
        buttonRed                = "#D44141".toRgbColor(),
    )
    val defaultApp_LightGreenTheme = AppTheme(
        mainPanel_color          = "#F4F7F2".toRgbColor(),
        secondaryPanel_color     = "#E7EEE4".toRgbColor(),
        interactiblePanel_color  = "#D6E2D2".toRgbColor(),

        mainText_color           = "#1A221A".toRgbColor(),
        text_color               = "#2F3A2F".toRgbColor(),
        secondaryText_color      = "#5C6B5C".toRgbColor(),
        tertiaryText_color       = "#8A9A8A".toRgbColor(),

        buttonGreen              = "#3E7A45".toRgbColor(),
        buttonRed                = "#C0392B".toRgbColor(),
    )
    val defaultApp_LightGreyTheme = AppTheme(
        mainPanel_color          = "#F5F5F5".toRgbColor(),
        secondaryPanel_color     = "#E8E8E8".toRgbColor(),
        interactiblePanel_color  = "#D6D6D6".toRgbColor(),

        mainText_color           = "#1A1A1A".toRgbColor(),
        text_color               = "#2E2E2E".toRgbColor(),
        secondaryText_color      = "#5C5C5C".toRgbColor(),
        tertiaryText_color       = "#8A8A8A".toRgbColor(),

        buttonGreen              = "#3E7A45".toRgbColor(),
        buttonRed                = "#C0392B".toRgbColor(),
    )
    //#endregion

data class CreatureTheme(
    val eye_color: RgbColor,
    val body_color: RgbColor,
    val backgroundBody_color: RgbColor,
    val background_color: RgbColor,
)
    //#region packs
    val defaultCreature_PinkTheme = CreatureTheme(
        eye_color            = "#262626".toRgbColor(),
        body_color           = "#933051".toRgbColor(),
        backgroundBody_color = "#3D0D1D".toRgbColor(),
        background_color     = "#330917".toRgbColor(),
    )
    val defaultCreature_LightGreenTheme = CreatureTheme(
        eye_color            = "#1A221A".toRgbColor(),
        body_color           = "#5FAE6B".toRgbColor(),
        backgroundBody_color = "#A8D5B0".toRgbColor(),
        background_color     = "#DCEFE0".toRgbColor(),
    )
    val defaultCreature_LightGreyTheme = CreatureTheme(
        eye_color            = "#1A1A1A".toRgbColor(),
        body_color           = "#9E9E9E".toRgbColor(),
        backgroundBody_color = "#CFCFCF".toRgbColor(),
        background_color     = "#EDEDED".toRgbColor(),
    )
    val defaultCreature_DarkBlueTheme = CreatureTheme(
        eye_color            = "#0A1420".toRgbColor(),
        body_color           = "#3B6EA5".toRgbColor(),
        backgroundBody_color = "#1E3A5F".toRgbColor(),
        background_color     = "#0F1E33".toRgbColor(),
    )
    //#endregion

enum class ThemeColor {
    // App theme colors
    MAIN_PANEL,
    SECONDARY_PANEL,
    INTERACTIBLE_PANEL,
    MAIN_TEXT,
    TEXT,
    SECONDARY_TEXT,
    TERTIARY_TEXT,
    BUTTON_GREEN,
    BUTTON_RED,

    // Creature theme colors
    CREATURE_EYE,
    CREATURE_BODY,
    CREATURE_BACKGROUND_BODY,
    CREATURE_BACKGROUND,
}

