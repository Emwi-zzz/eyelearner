package amu.wmi.eyelearner.app.presentation

//region imports
import amu.wmi.eyelearner.app.story.domain.model.Resource
import amu.wmi.eyelearner.app.story.domain.model.ResourceType
import amu.wmi.eyelearner.app.presentation.theme.Background
import amu.wmi.eyelearner.app.presentation.theme.LocalThemeManager
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.interaction.collectIsHoveredAsState
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.lerp
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.IntOffset
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.window.Popup
import androidx.compose.ui.window.PopupProperties
import androidx.compose.foundation.layout.height
import androidx.compose.ui.layout.ContentScale
import coil3.compose.AsyncImage
import androidx.compose.foundation.text.BasicTextField
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.Dp


//my imports
import amu.wmi.eyelearner.app.presentation.theme.ThemeManager
import amu.wmi.eyelearner.app.story.domain.model.Resourcable
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.offset
import androidx.compose.foundation.text.KeyboardActions
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.OutlinedTextField
import androidx.compose.ui.graphics.toArgb
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.TextUnit
import kotlinx.serialization.Serializable
import kotlinx.serialization.json.Json

//endregion


//region Generic menu
@Composable fun GenericMenu(
    navData: NavigationData,
    userName: String,
    openedMenu: MenuType,

    creature: @Composable () -> Unit = {},

    content: @Composable () -> Unit
)
{
    Box(modifier = Modifier.fillMaxSize()) {
        Background(
            modifier = Modifier
                .fillMaxSize()
                .background(color = LocalThemeManager.current.creatureTheme.background_color)
        ) {
            Column(modifier = Modifier.fillMaxSize()) {

                NavBar(
                    navData = navData,
                    userName = userName,
                    openedMenu = openedMenu,
                    openedMenuColor = LocalThemeManager.current.appTheme.text_color,
                    otherMenuColor = LocalThemeManager.current.appTheme.tertiaryText_color,
                )

                content()
            }
        }

        creature()
    }
}
//endregion


//region navbar
data class NavigationData(

//  Mena paska nawigacji
    val onHome: () -> Unit,
    val onSearchStory: () -> Unit,
    val onMyStories: () -> Unit,
    val onCalendar: () -> Unit,


//  Menu po rozszerzeniu paska nawigacji
    val onSettings: () -> Unit,
    val onProfile: () -> Unit,
    val onLoggedOut: () -> Unit,

    val profileName: String = "Użytkownik",
    val profileAvatarUrl: String = ""
)

enum class MenuType {
    home,
    searchStory,
    myStories,
    calendar,

    profile,
    settings,
}


@Composable
fun NavBar(
    navData: NavigationData,
    userName: String,
    openedMenu: MenuType,

    openedMenuColor: Color,
    otherMenuColor: Color,
) {
    var profileMenuExpanded by remember { mutableStateOf(false) }
    val theme: ThemeManager = LocalThemeManager.current

    Row(
        modifier = Modifier
            .fillMaxWidth()
            .heightIn(min = 64.dp)
//            .background(LocalThemeManager.current.creatureTheme.body_color)
            .background(LocalThemeManager.current.appTheme.mainPanel_color)
            .padding(horizontal = 30.dp, vertical = 6.dp),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.spacedBy(4.dp)
    ) {

        EyeLearnerTextButton(
            text = "Dom",
            selected = openedMenu == MenuType.home,
            openedMenuColor = openedMenuColor,
            otherMenuColor = otherMenuColor,
            onClick = navData.onHome
        )
        EyeLearnerTextButton(
            text = "Moje fabuły",
            selected = openedMenu == MenuType.myStories,
            openedMenuColor = openedMenuColor,
            otherMenuColor = otherMenuColor,
            onClick = navData.onMyStories
        )
        EyeLearnerTextButton(
            text = "Szukaj fabuł",
            selected = openedMenu == MenuType.searchStory,
            openedMenuColor = openedMenuColor,
            otherMenuColor = otherMenuColor,
            onClick = navData.onSearchStory
        )
        EyeLearnerTextButton(
            text = "Kalendarz",
            selected = openedMenu == MenuType.calendar,
            openedMenuColor = openedMenuColor,
            otherMenuColor = otherMenuColor,
            onClick = navData.onCalendar
        )

        Spacer(modifier = Modifier.weight(1f))

        Box {
            val profileInteraction = remember { MutableInteractionSource() }
            val profileHovered by profileInteraction.collectIsHoveredAsState()

            Row(
                verticalAlignment = Alignment.CenterVertically,
                modifier = Modifier
                    .clip(RoundedCornerShape(50))
                    .clickable(
                        interactionSource = profileInteraction,
                        indication = null,
                        onClick = {
                            profileMenuExpanded = !profileMenuExpanded
                        }
                    )
                    .padding(horizontal = 8.dp, vertical = 4.dp),
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                Box(
                    modifier = Modifier
                        .size(38.dp)
                        .clip(CircleShape)
                        .background(
                            if (profileHovered || profileMenuExpanded) openedMenuColor
                            else otherMenuColor)
                        ){
                            navData.profileAvatarUrl.takeIf { it.isNotBlank() }?.let { url ->
                                AsyncImage(
                                    model = url,
                                    contentDescription = "Zdjęcie profilowe",
                                    contentScale = ContentScale.Crop,
                                    modifier = Modifier
                                        .size(38.dp)
                                        .clip(CircleShape)
                                )
                            }
                        }


                Text(
                    text = userName,
                    color = if (profileHovered || profileMenuExpanded) openedMenuColor
                    else otherMenuColor,
                    style = LocalThemeManager.current.getTitleFont(fontSize = 22.sp, fontWeight = FontWeight.SemiBold),
                    overflow = TextOverflow.Ellipsis
                )
            }

            if (profileMenuExpanded) {
                Popup(
                    alignment = Alignment.TopEnd,
                    offset = IntOffset(x = 6, y = -100),
                    onDismissRequest = { profileMenuExpanded = false },
                    properties = PopupProperties(focusable = true)

                ) {
                    Surface(
                        shape = RoundedCornerShape(12.dp),
                        color = LocalThemeManager.current.appTheme.secondaryPanel_color,
                        shadowElevation = 6.dp,
                        modifier = Modifier
                            .width(220.dp)
                            .padding(top = 8.dp)


                    ) {
                        Column(
                            modifier = Modifier.padding(vertical = 8.dp),
                            verticalArrangement = Arrangement.spacedBy(4.dp)
                        ) {
                            EyeLearnerTextButton(
                                text = "Profil",
                                selected = openedMenu == MenuType.profile,
                                openedMenuColor = openedMenuColor,
                                otherMenuColor = otherMenuColor,
                                modifier = Modifier.fillMaxWidth(),
                                onClick = {
                                    profileMenuExpanded = false
                                    navData.onProfile()
                                }
                            )
                            EyeLearnerTextButton(
                                text = "Ustawienia",
                                selected = openedMenu == MenuType.settings,
                                openedMenuColor = openedMenuColor,
                                otherMenuColor = otherMenuColor,
                                modifier = Modifier.fillMaxWidth(),
                                onClick = {
                                    profileMenuExpanded = false
                                    navData.onSettings()
                                }
                            )
                            EyeLearnerTextButton(
                                text = "Wyloguj",
                                selected = false,
                                openedMenuColor = LocalThemeManager.current.appTheme.buttonRed,
                                otherMenuColor = LocalThemeManager.current.appTheme.buttonRed,
                                modifier = Modifier.fillMaxWidth(),
                                onClick = {
                                    profileMenuExpanded = false
                                    navData.onLoggedOut()
                                }
                            )
                        }
                    }
                }
            }
        }
    }
}

    private fun Color.lighten(amount: Float): Color =
        lerp(this, Color.White, amount.coerceIn(0f, 1f))

    @Composable private fun EyeLearnerTextButton(
        text: String,
        selected: Boolean,
        openedMenuColor: Color,
        otherMenuColor: Color,
        modifier: Modifier = Modifier,
        onClick: () -> Unit,
    ) {
        val interactionSource = remember { MutableInteractionSource() }
        val hovered by interactionSource.collectIsHoveredAsState()

        val baseColor = if (selected) openedMenuColor else otherMenuColor
        val textColor = if (hovered) baseColor.lighten(0.25f) else baseColor

        Box(
            modifier = modifier
                .clip(RoundedCornerShape(50))
                .clickable(
                    interactionSource = interactionSource,
                    indication = null,
                    onClick = onClick
                )
                .background(Color.Transparent)
                .padding(horizontal = 18.dp, vertical = 10.dp),
            contentAlignment = Alignment.Center
        ) {
            Text(
                text = text,
                style = LocalThemeManager.current.getTitleFont(
                    color = textColor,
                    fontSize = 22.sp,
                    fontWeight = FontWeight.SemiBold
                ),
                overflow = TextOverflow.Ellipsis
            )
        }
    }
//endregion


// region inpout field,   user icon and name
@Composable fun LabeledInputField(
    label: String,
    value: String,
    onValueChange: (String) -> Unit,
    modifier: Modifier = Modifier,

    labelWidth: Dp = 140.dp,
    fieldHeight: Dp = 48.dp,
    cornerRadius: Dp = 12.dp,
    placeholder: String = "",
    fontSize: TextUnit = 25.sp,
    singleLine: Boolean = true,
    enabled: Boolean = true,
    keyboardActions: KeyboardActions =
        KeyboardActions.Default,
) {
    Row(
        modifier = modifier.fillMaxWidth(),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        Text(
            text = label,
            modifier = Modifier
                .width(labelWidth)
                .offset(y = 5.dp),
            style = LocalThemeManager.current.getTextFont(
                color = LocalThemeManager.current.appTheme.secondaryText_color,
                fontSize = fontSize,
            ),
            maxLines = 1,
            overflow = TextOverflow.Ellipsis
        )

        Box(
            modifier = Modifier
                .weight(1f)
                .height(fieldHeight)                    // ← height zamiast size()
                .clip(RoundedCornerShape(cornerRadius))
                .background(LocalThemeManager.current.appTheme.secondaryPanel_color)  // ← tło, opcjonalne
                .padding(horizontal = 12.dp),
            contentAlignment = Alignment.CenterStart
        ) {
            if (value.isEmpty() && placeholder.isNotEmpty()) {
                Text(
                    text = placeholder,
                    style = LocalThemeManager.current.getTextFont(
                        color = LocalThemeManager.current.appTheme.text_color,
                        fontSize = fontSize,
                    ),
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis
                )
            }
            BasicTextField(
                value = value,
                onValueChange = onValueChange,
                modifier = Modifier
                    .fillMaxWidth()
                    .fillMaxHeight(),                   // ← KLUCZ: wypełnia cały Box
                enabled = enabled,
                singleLine = singleLine,
                textStyle = LocalThemeManager.current.getTextFont(
                    color = LocalThemeManager.current.appTheme.text_color,
                    fontSize = fontSize,
                ),
                cursorBrush = SolidColor(LocalThemeManager.current.appTheme.text_color),
                keyboardActions = keyboardActions,
            )
        }
    }
}



@Composable fun UserIconAndUserName(
    userName: String,
    modifier: Modifier = Modifier,

    circleSize: Dp = 40.dp,
    fontSize: TextUnit = 40.sp,
    imageUrl: String? = null,
    spacing: Dp = 60.dp,

) {
    Row(
        modifier = modifier,
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.spacedBy(spacing)
    ) {
        Box(
            modifier = Modifier
                .size(circleSize)
                .clip(CircleShape)
                .background(LocalThemeManager.current.appTheme.text_color),
            contentAlignment = Alignment.Center
        ) {
            imageUrl?.takeIf { it.isNotBlank() }?.let { url ->
                AsyncImage(
                    model = url,
                    contentDescription = "Zdjęcie profilowe",
                    contentScale = ContentScale.Crop,
                    modifier = Modifier
                        .size(circleSize)
                        .clip(CircleShape)
                )
            }
        }

        Text(
            text = userName,
            style = LocalThemeManager.current.getTextFont(
                color = LocalThemeManager.current.appTheme.mainText_color,
                fontSize = fontSize,
            ),
            maxLines = 1,
            overflow = TextOverflow.Ellipsis
        )
    }
}

//endregion


//#region Resources
@Composable
fun GenerateResources(resources: List<Resource>, onIntent: (ResourceIntent) -> Unit){
    Column() {
        for (resource in resources)
            GenerateResource(resource, onIntent)
    }
}

    @Composable
    fun GenerateResource(resource: Resource, onIntent: (ResourceIntent) -> Unit) {
        when (resource.type) {
            ResourceType.TITLE        -> GenerateTitle(resource)
            ResourceType.HEADER       -> GenerateHeader(resource)
            ResourceType.TEXT         -> GenerateText(resource)
            ResourceType.INPUT_FIELD  -> GenerateInputField(resource, onIntent)
            ResourceType.BUTTON       -> GenerateButton(resource, onIntent)
            ResourceType.RESOURCES    -> GenerateResources(resource, onIntent)
            ResourceType.BOX          -> GenerateBox(resource)
            ResourceType.SPACER       -> GenerateSpacer(resource)
        }
    }


        // Each resource derived class
        @Composable
        private fun GenerateTitle(resource: Resource) {
            val res: Resource.Title = GetFromJson(resource)

            Text(
                text = res.text,
                modifier = Modifier.fillMaxWidth(),
                textAlign = TextAlign.Center,
                style = LocalThemeManager.current.getTitleFont(
                    color = LocalThemeManager.current.getThemeColor(res.textColor),
                    fontSize = res.textSize.sp,
                    fontWeight = FontWeight.Bold
                )
            )
        }

        @Composable
        private fun GenerateHeader(resource: Resource) {
            val res: Resource.Header = GetFromJson(resource)

            Text(
                text = res.text,
                style = LocalThemeManager.current.getTitleFont(
                    color = LocalThemeManager.current.getThemeColor(res.textColor),
                    fontSize = res.textSize.sp,
                    fontWeight = FontWeight.Bold
                )
            )
        }

        @Composable
        private fun GenerateText(resource: Resource) {
            val res: Resource.Text = GetFromJson(resource)

            Text(
                text = res.text,
                modifier = Modifier.padding(top = 30.dp),
                style = LocalThemeManager.current.getTextFont(
                    color = LocalThemeManager.current.getThemeColor(res.textColor),
                    fontSize = res.textSize.sp
                )
            )
        }

        @Composable
        private fun GenerateInputField(resource: Resource, onIntent: (ResourceIntent) -> Unit) {
            val res: Resource.InputField = GetFromJson(resource)
            val themeManager = LocalThemeManager.current

            OutlinedTextField(
                value = res.placeHolderText,
                onValueChange = { newText ->
//                    onIntent(ResourceIntent.Input(resource.index, newText))
                },
                textStyle = themeManager.getTitleFont(
                    color = LocalThemeManager.current.getThemeColor(res.textColor),
                ),
                label = { Text(text=resource.value, style = themeManager.getTextFont(color = LocalThemeManager.current.getThemeColor(res.textColor),)) },
                modifier = Modifier.fillMaxWidth(),
            )
        }

        @Composable
        private fun GenerateButton(resource: Resource, onIntent: (ResourceIntent) -> Unit) {
            val res: Resource.Button = GetFromJson(resource)

            Button(
                onClick = { onIntent(ResourceIntent.Click(resource.index, res.buttonType)) },
                modifier = Modifier.fillMaxWidth().padding(top = 20.dp),
                colors = ButtonDefaults.buttonColors(
                    containerColor = LocalThemeManager.current.getThemeColor(res.buttonColor),
                    contentColor = LocalThemeManager.current.getThemeColor(res.textColor)
                )
            ) {
                Text(
                    text = res.buttonText,
                    style = LocalThemeManager.current.getTitleFont(fontSize = res.textSize.sp)
                )
            }
        }

        @Composable
        private fun GenerateResources(resource: Resource, onIntent: (ResourceIntent) -> Unit) {
            val res: Resource.Resources = GetFromJson(resource)

            if (res.putInsideCard) {
                Card(
                    modifier = Modifier.fillMaxWidth().padding(20.dp),
                    shape = RoundedCornerShape(20.dp),
                    colors = CardDefaults.cardColors(
                        containerColor = LocalThemeManager.current.getThemeColor(res.cardColor))
                ) {
                    Column(modifier = Modifier.padding(20.dp)) {
                        for (child in res.resources)
                            GenerateResource(child, onIntent)
                    }
                }
            } else {
                for (child in res.resources)
                    GenerateResource(child, onIntent)
            }
        }

        @Composable
        private fun GenerateBox(resource: Resource) {
            val res: Resource.Box = GetFromJson(resource)

            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(res.height.dp)
                    .clip(RoundedCornerShape(16.dp))
                    .background(res.color.toComposeColor())
            )
        }

        @Composable
        private fun GenerateSpacer(resource: Resource) {
            val res: Resource.Spacer = GetFromJson(resource)

            Spacer(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(res.height.dp)
            )
        }

    //Json helpers
    @PublishedApi internal val json = Json { ignoreUnknownKeys = true }

    inline fun <reified T : Resourcable> GetFromJson(resource: Resource): T {
        return json.decodeFromString<T>(resource.value)
    }

    inline fun <reified T> ToJson(t: T): String {
        return Json.encodeToString(t)
    }




    fun getResources(resourcables : List<Resourcable>) : List<Resource>{
        var resources : List<Resource> = listOf()

        var i = 0
        for (resourcable in resourcables){
            var (index, resource) = resourcable.toResource(i)
            resources = resources + resource
            i++
        }

        return resources
    }







//#endregion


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
}





