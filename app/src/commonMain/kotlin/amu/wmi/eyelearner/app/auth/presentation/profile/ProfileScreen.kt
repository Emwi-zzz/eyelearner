package amu.wmi.eyelearner.app.auth.presentation.profile


//region imports
import amu.wmi.eyelearner.app.navigation.MenuType
import amu.wmi.eyelearner.app.navigation.NavBar
import amu.wmi.eyelearner.app.navigation.NavigationData
import amu.wmi.eyelearner.app.theme.Background
import amu.wmi.eyelearner.app.theme.CreatureBody
import amu.wmi.eyelearner.app.theme.DoubleEye
import amu.wmi.eyelearner.app.theme.LocalThemeManager
import amu.wmi.eyelearner.app.theme.ThemeManager
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.offset
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.BiasAlignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import org.koin.compose.viewmodel.koinViewModel

import amu.wmi.eyelearner.app.navigation.LabeledInputField
import amu.wmi.eyelearner.app.navigation.UserIconAndUserName
import amu.wmi.eyelearner.app.theme.MenuCreature
//endregion


@Composable fun ProfileRoute(
    navData: NavigationData,
    onLoggedOut: () -> Unit = {},
    onNavigateToLogin: () -> Unit = onLoggedOut,
    viewModel: ProfileViewModel = koinViewModel()
) {
    val state by viewModel.state.collectAsState()

    LaunchedEffect(state.isLoggedOut) {
        if (state.isLoggedOut) {
            onLoggedOut()
        }
    }

    ProfileScreen(
        navData = navData.copy(profileName=state.username, profileAvatarUrl=state.avatarUrl),
        state = state,
        onIntent = viewModel::handleIntent,
        onNavigateToLogin = onNavigateToLogin
    )
}

@Composable private fun UserSettings(theme: ThemeManager, modifier: Modifier = Modifier)
{
    Column(
        modifier = modifier,
        verticalArrangement = Arrangement.spacedBy(8.dp)
    )
    {
        Text(
            text="Ustawienia",
            style = theme.getTitleFont(),
            color = LocalThemeManager.current.appTheme.tertiaryText_color,
            fontSize=40.sp
        )
    }
}

@Composable private fun ViewSettings(theme: ThemeManager, modifier: Modifier = Modifier)
{
    Column(
        modifier = modifier,
        verticalArrangement = Arrangement.spacedBy(8.dp)
    )
    {
        Text(
            text="Wygląd",
            style = theme.getTitleFont(),
            color = LocalThemeManager.current.appTheme.tertiaryText_color,
            fontSize=40.sp,
        )
    }
}

@Composable private fun CreatureSettings(theme: ThemeManager, modifier: Modifier = Modifier)
{
    Column(
        modifier = modifier,
        verticalArrangement = Arrangement.spacedBy(8.dp),

    )
    {
        Text(
            text="Edytor postaci",
            style = theme.getTitleFont(),
            color = LocalThemeManager.current.appTheme.tertiaryText_color,
            fontSize=40.sp,
        )
    }
}

@Composable private fun AccesibilitySettings(theme: ThemeManager, modifier: Modifier = Modifier)
{
    Column(
        modifier = modifier,
        verticalArrangement = Arrangement.spacedBy(8.dp),

        )
    {
        Text(
            text="Dostępność",
            style = theme.getTitleFont(),
            color = LocalThemeManager.current.appTheme.tertiaryText_color,
            fontSize=40.sp,
        )
    }
}

@Composable private fun Profile(theme: ThemeManager, modifier: Modifier = Modifier)
{
    Column(
        modifier = modifier,
        verticalArrangement = Arrangement.spacedBy(8.dp),

        )
    {
        Text(
            text="Profil",
            style = theme.getTitleFont(),
            color = LocalThemeManager.current.appTheme.text_color,
            fontSize=40.sp,
        )
    }
}





@Composable fun ProfileScreen(
    navData: NavigationData,
    state: ProfileScreenState,
    onIntent: (ProfileIntent) -> Unit,
    onNavigateToLogin: () -> Unit = {}
) {
    val theme: ThemeManager = LocalThemeManager.current

    Box(modifier = Modifier.fillMaxSize()) {

        Background(
            backgroundColor = theme.creatureTheme.background_color,
            squareColors = theme.creatureTheme.backgroundBody_color,
            modifier = Modifier
                .fillMaxSize()
                .background(color = theme.creatureTheme.background_color)
        ) {
            Column(modifier = Modifier.fillMaxSize()) {

                NavBar(
                    onIntent = onIntent,
                    theme = theme,
                    navData = navData,
                    openedMenu = MenuType.profile,
                    openedMenuColor = theme.appTheme.text_color,
                    otherMenuColor = theme.appTheme.tertiaryText_color,
                )
                val displayedUsername =state.username
                Box(
                    modifier = Modifier
                        .weight(1f)          // <- takes all space below navbar
                        .fillMaxWidth()
                        .padding(16.dp),
                    contentAlignment = Alignment.Center
                ) {
                    Row(
                        modifier = Modifier
                            .widthIn(min = 800.dp, max = 1400.dp)
                            .fillMaxWidth()
                            .heightIn(max = 400.dp),
                        // remove the fixed height so it can shrink:
                        //.heightIn(min = 600.dp, max = 800.dp),
                        horizontalArrangement = Arrangement.spacedBy(16.dp)
                    ) {
                        Card(
                            modifier = Modifier
                                .weight(0.3f)
                                .aspectRatio(0.6f),
                            colors = CardDefaults.cardColors(
                                containerColor = theme.appTheme.mainPanel_color
                            ),
                            elevation = CardDefaults.cardElevation(defaultElevation = 0.dp)
                        )
                        {
                            Column(
                                modifier = Modifier
                                    .width(400.dp)
                                    .padding(8.dp),
                                horizontalAlignment = Alignment.Start,
                                verticalArrangement = Arrangement.Center
                            ) {
                                UserIconAndUserName(
                                    theme = theme,
                                    userName = displayedUsername,
                                    fontSize = 50.sp,
                                    circleSize = 100.dp,
                                    spacing = 16.dp,
                                    imageUrl = if (state.isEditing) state.editedAvatarUri else state.avatarUrl,
                                    modifier = Modifier.offset(x = 10.dp, y = 10.dp)

                                )
                                Profile(
                                    theme=theme,
                                    modifier = Modifier.offset(x=30.dp,y=40.dp)
                                )
                                UserSettings(
                                    theme = theme,
                                    modifier = Modifier.offset(x=30.dp,y=40.dp)

                                )
                                ViewSettings(
                                    theme=theme,
                                    modifier = Modifier.offset(x=30.dp,y=40.dp)

                                )
                                CreatureSettings(
                                    theme=theme,
                                    modifier=Modifier.offset(x=30.dp,y=40.dp)
                                )
                                AccesibilitySettings(
                                    theme=theme,
                                    modifier = Modifier.offset(x=30.dp,y=40.dp)
                                )


                            }
                        }
                            Card(
                                modifier = Modifier
                                    .weight(0.7f)
                                    .aspectRatio(1.5f),
                                colors = CardDefaults.cardColors(
                                    containerColor = theme.appTheme.mainPanel_color
                                ),
                                elevation = CardDefaults.cardElevation(defaultElevation = 0.dp)
                            ) {
                                Column(
                                    modifier = Modifier
                                        //.width(1100.dp)
                                        .fillMaxSize()
                                        .padding(32.dp),
                                    horizontalAlignment = Alignment.Start,
                                    //verticalArrangement = Arrangement.Center
                                ) {
                                    UserIconAndUserName(
                                        theme = theme,
                                        userName = displayedUsername,
                                        fontSize = 70.sp,
                                        spacing = 30.dp,
                                        circleSize = 200.dp,
                                        imageUrl = if (state.isEditing) state.editedAvatarUri else state.avatarUrl,

                                    )

                                    Spacer(modifier = Modifier.height(30.dp))

                                    LabeledInputField(
                                        theme = theme,
                                        label = "Nazwa Użytkownika",
                                        labelWidth = 260.dp,
                                        fieldHeight = 52.dp,
                                        value = state.editedUsername,
                                        onValueChange = { onIntent(ProfileIntent.UpdateUsername(it))},
                                        enabled= state.isEditing,
                                        fontSize = 40.sp,
                                        modifier = Modifier
                                            .offset(x = 30.dp)
                                            //.fillMaxWidth()
                                            .width(600.dp)
                                    )
                                    Spacer(modifier = Modifier.height(24.dp))
                                    LabeledInputField(
                                        theme = theme,
                                        label = "Link do zdjęcia",
                                        labelWidth = 260.dp,
                                        value = state.editedAvatarUri.orEmpty(),
                                        onValueChange = { onIntent(ProfileIntent.UpdateAvatar(it)) },
                                        enabled = state.isEditing,
                                        placeholder = "https://...",
                                        fontSize = 40.sp,
                                        modifier = Modifier
                                            .offset(x = 30.dp)
                                            .width(600.dp)

                                    )
                                    Spacer(modifier = Modifier.weight(1f))

                                    Row(
                                        modifier = Modifier.fillMaxWidth(1f),horizontalArrangement = Arrangement.spacedBy(16.dp)
                                    )
                                    {

                                        Button(
                                            modifier = Modifier
                                                .height(82.dp)
                                                .widthIn(min = 200.dp),
                                            colors = ButtonDefaults.buttonColors(
                                                containerColor = theme.creatureTheme.backgroundBody_color,
                                                contentColor = theme.appTheme.text_color,
                                                disabledContainerColor = theme.appTheme.mainPanel_color,
                                                disabledContentColor = theme.appTheme.tertiaryText_color
                                            ),

                                            elevation = ButtonDefaults.buttonElevation(
                                                defaultElevation = 0.dp,
                                                pressedElevation = 0.dp,
                                                hoveredElevation = 0.dp
                                            ),

                                            onClick = { onIntent(ProfileIntent.StartEditing) }) {
                                            Text("Edytuj",
                                                style = theme.getTitleFont(fontSize = 22.sp))
                                        }

                                        Button(
                                            modifier = Modifier
                                                .height(82.dp)
                                                .widthIn(min = 200.dp),
                                            colors = ButtonDefaults.buttonColors(
                                                containerColor = theme.creatureTheme.backgroundBody_color,
                                                contentColor = theme.appTheme.text_color,
                                                disabledContainerColor = theme.appTheme.mainPanel_color,
                                                disabledContentColor = theme.appTheme.tertiaryText_color
                                            ),

                                            elevation = ButtonDefaults.buttonElevation(
                                                defaultElevation = 0.dp,
                                                pressedElevation = 0.dp,
                                                hoveredElevation = 0.dp
                                            ),
                                            onClick = { onIntent(ProfileIntent.SaveProfile) },
                                            enabled = state.isEditing && !state.isSaving
                                        ) {
                                            Text(if (state.isSaving) "Zapisywanie…" else "Zapisz", style = theme.getTitleFont(fontSize = 22.sp))
                                        }
                                    }

                                }

                            }
                        }
                    }
                }
            }

            MenuCreature(
                theme = theme,
                heightMin = 0.290f, heightMax = 0.3f,
                //modifier = Modifier.align(
                modifier = Modifier
                   // BiasAlignment(
                        //horizontalBias = 0.85f, verticalBias = 0.7f
                        .align(Alignment.BottomEnd)
                    )


        }

    }




//In ProfileScreen composable
//val imagePicker = rememberLauncherForActivityResult(
  //  contract = ActivityResultContracts.GetContent()
//) { uri: Uri? ->
   // uri?.let { onIntent(ProfileIntent.UpdateAvatar(it)) }
//}
