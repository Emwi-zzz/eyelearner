package amu.wmi.eyelearner.app.stories

//region imports
import amu.wmi.eyelearner.app.navigation.GenericMenu
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import org.koin.compose.viewmodel.koinViewModel
import androidx.compose.ui.BiasAlignment
import androidx.compose.foundation.clickable

import amu.wmi.eyelearner.app.navigation.MenuType
import amu.wmi.eyelearner.app.navigation.NavigationData
import amu.wmi.eyelearner.app.theme.LocalThemeManager
import amu.wmi.eyelearner.app.theme.MenuCreature
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.DropdownMenu
import androidx.compose.material3.DropdownMenuItem
import androidx.compose.material3.Text
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.draw.clip
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp


//my imports

import amu.wmi.eyelearner.app.repository.story.Story
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.text.BasicTextField
import androidx.compose.foundation.verticalScroll

//endregion

@Composable
fun SearchStoriesRoute(
    navData: NavigationData,
    onLoggedOut: () -> Unit = {},
    onOpenStory: (String) ->Unit,
    onNavigateToLogin: () -> Unit = onLoggedOut,
    viewModel: SearchStoriesViewModel = koinViewModel())
{
    val state by viewModel.state.collectAsState()

    LaunchedEffect(state.isLoggedOut) {
        if (state.isLoggedOut) {
            onLoggedOut()
        }
    }

    val intent = viewModel::handleIntent
    val profileNavData = navData.copy(
        onLoggedOut = {
            intent(SearchStoriesIntent.Logout)
            navData.onLoggedOut()
        },
        profileName = "",
        profileAvatarUrl = ""
    )
    SearchStoresScreen(
        navData = profileNavData,
        state = state,
        onIntent = viewModel::handleIntent,
        onNavigateToLogin = onNavigateToLogin,
        onOpenStory = onOpenStory
    )
}


@Composable
fun SearchStoresScreen(
    navData: NavigationData,
    state: SearchStoriesScreenState,
    onOpenStory: (String) ->Unit,
    onIntent: (SearchStoriesIntent) -> Unit,
    onNavigateToLogin: () -> Unit = {}
) {
    Box(modifier = Modifier.fillMaxSize()) {

        GenericMenu(
            navData = navData,
            openedMenu = MenuType.searchStory,
            userName = state.user.userName,

            creature = {
                MenuCreature(
                    heightMin = 0.290f,
                    heightMax = 0.3f,
                    modifier = Modifier.align(
                        BiasAlignment(horizontalBias = 4f / 6f, verticalBias = 1f)
                    )
                )
            }
        ){
            SearchBarAndResults(
                state=state,
                onOpenStory = onOpenStory
            )
        }
    }
}

@Composable
fun SearchBarAndResults(state: SearchStoriesScreenState,onOpenStory:(String)->Unit) {
    var query by remember { mutableStateOf("") }
    var selectedFilter by remember { mutableStateOf("Wszystkie") }
    var filterExpanded by remember { mutableStateOf(false) }
    val theme = LocalThemeManager.current.appTheme
    val results = state.stories.filter {
        (it.name.contains(query, ignoreCase = true) || it.authors.contains(query, ignoreCase = true)) &&
                (selectedFilter == "Wszystkie" || it.category == selectedFilter)
    }

    Box(modifier = Modifier.fillMaxSize()) {

            Box(Modifier.fillMaxSize().verticalScroll(rememberScrollState()).padding(horizontal = 20.dp, vertical = 18.dp)) {
                Column(
                    modifier = Modifier.align(Alignment.TopCenter).widthIn(max = 920.dp).fillMaxWidth()
                        .clip(RoundedCornerShape(18.dp)).background(theme.secondaryPanel_color).padding(18.dp),
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {
                    Text("Wyszukiwarka fabuł/kursów", style = LocalThemeManager.current.getTitleFont(fontSize = 28.sp, fontWeight = FontWeight.Bold))
                    Spacer(Modifier.height(12.dp))
                    Row(Modifier.fillMaxWidth(), verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                        SearchInput(query, { query = it }, Modifier.weight(1f), "Wyszukaj fabułę lub kurs...")
                        Box {
                            Button(onClick = { filterExpanded = true }, colors = ButtonDefaults.buttonColors(containerColor = theme.interactiblePanel_color), contentPadding = PaddingValues(horizontal = 22.dp, vertical = 8.dp)) {
                                Text("Filtruj", color = theme.text_color)
                            }
                            DropdownMenu(expanded = filterExpanded, onDismissRequest = { filterExpanded = false }) {
                                listOf("Wszystkie", "Kurs", "Fabuła").forEach { option ->
                                    DropdownMenuItem(text = { Text(option) }, onClick = { selectedFilter = option; filterExpanded = false })
                                }
                            }
                        }
                    }
                    Spacer(Modifier.height(14.dp))
                    Column(Modifier.fillMaxWidth().clip(RoundedCornerShape(14.dp)).background(theme.mainPanel_color).padding(horizontal = 12.dp, vertical = 6.dp)) {
                        if (results.isEmpty()) {
                            Text("Brak wyników. Spróbuj zmienić wyszukiwaną frazę.", modifier = Modifier.fillMaxWidth().padding(18.dp), color = theme.secondaryText_color)
                        } else {
                            results.forEachIndexed { index, item ->
                                SearchResultRow(item=item, onClick = {onOpenStory(item.id)})
                                if (index != results.lastIndex) Spacer(Modifier.height(2.dp))
                            }
                        }
                    }
                }
            }

    }

}

@Composable
private fun SearchResultRow(item: Story, onClick: ()->Unit) {
    val theme = LocalThemeManager.current.appTheme
    Row(
        Modifier.fillMaxWidth().clip(RoundedCornerShape(8.dp)).padding(horizontal = 8.dp, vertical = 9.dp).clickable(onClick = onClick),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Text(item.name, modifier = Modifier.weight(1f), color = theme.text_color, style = LocalThemeManager.current.getTextFont(fontSize = 16.sp), maxLines = 1, overflow = TextOverflow.Ellipsis)
        Spacer(Modifier.width(12.dp))
        Text(item.authors, color = theme.secondaryText_color, style = LocalThemeManager.current.getTextFont(fontSize = 11.sp), maxLines = 1)
    }
}


@Composable
private fun SearchInput(value: String, onValueChange: (String) -> Unit, modifier: Modifier, placeholder: String) {
    val theme = LocalThemeManager.current.appTheme
    Box(modifier.height(40.dp).clip(RoundedCornerShape(9.dp)).background(theme.interactiblePanel_color).padding(horizontal = 12.dp), contentAlignment = Alignment.CenterStart) {
        if (value.isEmpty()) Text(placeholder, color = theme.tertiaryText_color, fontSize = 14.sp)
        BasicTextField(value = value, onValueChange = onValueChange, singleLine = true, textStyle = LocalThemeManager.current.getTextFont(color = theme.text_color, fontSize = 15.sp), modifier = Modifier.fillMaxWidth())
    }
}
