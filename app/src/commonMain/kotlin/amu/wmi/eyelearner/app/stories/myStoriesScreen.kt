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

import amu.wmi.eyelearner.app.navigation.MenuType
import amu.wmi.eyelearner.app.navigation.NavigationData
import amu.wmi.eyelearner.app.theme.LocalThemeManager
import amu.wmi.eyelearner.app.theme.MenuCreature
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.DropdownMenu
import androidx.compose.material3.DropdownMenuItem
import androidx.compose.material3.Text
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp


//my imports

import amu.wmi.eyelearner.app.repository.story.Story
import androidx.compose.foundation.text.BasicTextField

//endregion

@Composable
fun MyStoriesRoute(
    navData: NavigationData,
    onOpenStory: (String) ->Unit,
    onLoggedOut: () -> Unit = {},
    onNavigateToLogin: () -> Unit = onLoggedOut,
    viewModel: MyStoriesViewModel = koinViewModel())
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
            intent(MyStoriesIntent.Logout)
            navData.onLoggedOut()
        },
        profileName = "",
        profileAvatarUrl = ""
    )
    MyStoriesScreen(
        navData = profileNavData,
        state = state,
        onIntent = viewModel::handleIntent,
        onNavigateToLogin = onNavigateToLogin,
        onOpenStory = onOpenStory
    )
}


@Composable
fun MyStoriesScreen(
    navData: NavigationData,
    state: MyStoriesScreenState,
    onIntent: (MyStoriesIntent) -> Unit,
    onOpenStory : (String) -> Unit,
    onNavigateToLogin: () -> Unit = {},
) {
    Box(modifier = Modifier.fillMaxSize()) {

        GenericMenu(
            navData = navData,
            openedMenu = MenuType.myStories,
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
            FilterBarAndMyStories(
                state=state,
                onOpenStory = onOpenStory,
            )
        }
    }
}

    @Composable
    fun FilterBarAndMyStories(
        state: MyStoriesScreenState,
        onOpenStory: (String) ->Unit
    ) {
        var query by remember { mutableStateOf("") }
        var favoritesOnly by remember { mutableStateOf(false) }
        var selectedFilter by remember { mutableStateOf("Wszystkie") }
        var filterExpanded by remember { mutableStateOf(false) }
        var favoriteTitles by remember { mutableStateOf(setOf("Algebra psychiczna 2026/2027")) }
        val theme = LocalThemeManager.current.appTheme

        val results = state.stories.filter {
            it.name.contains(query, ignoreCase = true) &&
                    (!favoritesOnly || it.name in favoriteTitles) &&
                    (selectedFilter == "Wszystkie" || it.category == selectedFilter)
        }

        Box(modifier = Modifier.fillMaxSize()) {

            Column(Modifier.fillMaxSize().padding(horizontal = 20.dp, vertical = 16.dp), horizontalAlignment = Alignment.CenterHorizontally) {
                Column(
                    Modifier.widthIn(max = 1120.dp).fillMaxWidth().clip(RoundedCornerShape(18.dp))
                        .background(theme.secondaryPanel_color).padding(16.dp),
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {
                    Text("Moje fabuły", style = LocalThemeManager.current.getTitleFont(fontSize = 28.sp, fontWeight = FontWeight.Bold))
                    Spacer(Modifier.height(10.dp))
                    Row(Modifier.fillMaxWidth(), verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                        SearchInput(query, { query = it }, Modifier.weight(1f), "Szukaj po nazwie...")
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
                        Text(
                            text = if (favoritesOnly) "♥" else "♡",
                            modifier = Modifier.clip(CircleShape).clickable { favoritesOnly = !favoritesOnly }.padding(horizontal = 5.dp, vertical = 1.dp),
                            color = Color(0xFFD93668), style = LocalThemeManager.current.getTitleFont(fontSize = 30.sp)
                        )
                    }
                }
                Spacer(Modifier.height(14.dp))
                LazyVerticalGrid(
                    columns = GridCells.Adaptive(minSize = 190.dp),
                    modifier = Modifier.widthIn(max = 1120.dp).fillMaxWidth().weight(1f),
                    contentPadding = PaddingValues(bottom = 24.dp),
                    horizontalArrangement = Arrangement.spacedBy(12.dp),
                    verticalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    items(results, key = { it.name }) { item ->
                        MyStoryCard(
                            story = item,
                            isFavorite = item.name in favoriteTitles,
                            onOpenStory = onOpenStory,
                            onFavorite = {
                                favoriteTitles = if (item.name in favoriteTitles) favoriteTitles - item.name else favoriteTitles + item.name
                            }
                        )
                    }
                }
                if (results.isEmpty()) Text("Nie znaleziono fabuł ani kursów.", color = theme.secondaryText_color)
            }
        }
    }

        @Composable
        private fun MyStoryCard(story: Story, isFavorite: Boolean, onOpenStory:(String)->Unit, onFavorite: () -> Unit) {
            val theme = LocalThemeManager.current.appTheme
            Card(
                modifier = Modifier.fillMaxWidth().heightIn(min = 166.dp).clickable { onOpenStory(story.id)},
                shape = RoundedCornerShape(15.dp),
                colors = CardDefaults.cardColors(containerColor = theme.secondaryPanel_color)
        ) {
                Column(Modifier.fillMaxWidth().padding(9.dp)) {
                    Box(Modifier.fillMaxWidth().height(92.dp).clip(RoundedCornerShape(10.dp)).background(story.color))
                    Spacer(Modifier.height(7.dp))
                    Text(story.name, color = theme.text_color, style = LocalThemeManager.current.getTextFont(fontSize = 13.sp), maxLines = 2, overflow = TextOverflow.Ellipsis, minLines = 2)
                    Spacer(Modifier.height(5.dp))
                    Row(Modifier.fillMaxWidth(), verticalAlignment = Alignment.CenterVertically) {
                        Text(story.authors, modifier = Modifier.weight(1f), color = theme.secondaryText_color, fontSize = 10.sp, maxLines = 1, overflow = TextOverflow.Ellipsis)
                        Text(if (isFavorite) "♥" else "♡", modifier = Modifier.clickable(onClick = onFavorite).padding(horizontal = 4.dp), color = Color(0xFFD93668), fontSize = 19.sp)
                        Text("⚙", color = theme.tertiaryText_color, fontSize = 16.sp)
                    }
                }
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
