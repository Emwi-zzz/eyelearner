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
import androidx.compose.foundation.layout.size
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
import androidx.compose.ui.text.style.TextAlign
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
        onNavigateToLogin = onNavigateToLogin
    )
}


@Composable
fun MyStoriesScreen(
    navData: NavigationData,
    state: MyStoriesScreenState,
    onIntent: (MyStoriesIntent) -> Unit,
    onNavigateToLogin: () -> Unit = {}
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
            FilterBarAndMyStories(state)
        }
    }
}

    @Composable
    fun FilterBarAndMyStories(state: MyStoriesScreenState) {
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
                    Modifier.widthIn(max = 1120.dp).fillMaxWidth().clip(RoundedCornerShape(20.dp))
                        .background(theme.secondaryPanel_color).padding(horizontal = 22.dp, vertical = 20.dp),
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {
                    Text("Moje fabuły", style = LocalThemeManager.current.getTitleFont(fontSize = 32.sp, fontWeight = FontWeight.Bold))
                    Spacer(Modifier.height(16.dp))
                    Row(Modifier.fillMaxWidth(), verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(12.dp)) {
                        SearchInput(query, { query = it }, Modifier.weight(1f), "Szukaj po nazwie...")
                        Box {
                            Button(
                                onClick = { filterExpanded = true },
                                shape = RoundedCornerShape(12.dp),
                                colors = ButtonDefaults.buttonColors(containerColor = theme.interactiblePanel_color),
                                contentPadding = PaddingValues(horizontal = 24.dp, vertical = 12.dp)
                            ) {
                                Text("Filtruj", color = theme.text_color, style = LocalThemeManager.current.getTextFont(fontSize = 17.sp, fontWeight = FontWeight.SemiBold))
                            }
                            DropdownMenu(
                                expanded = filterExpanded,
                                onDismissRequest = { filterExpanded = false },
                                shape = RoundedCornerShape(14.dp),
                                containerColor = theme.secondaryPanel_color,
                                tonalElevation = 0.dp,
                                shadowElevation = 8.dp
                            ) {
                                listOf("Wszystkie", "Kurs", "Fabuła").forEach { option ->
                                    DropdownMenuItem(
                                        text = { Text(option, color = if (selectedFilter == option) Color(0xFFD93668) else theme.text_color, style = LocalThemeManager.current.getTextFont(fontSize = 17.sp, fontWeight = if (selectedFilter == option) FontWeight.Bold else FontWeight.Medium)) },
                                        onClick = { selectedFilter = option; filterExpanded = false }
                                    )
                                }
                            }
                        }
                        Box(
                            modifier = Modifier.size(48.dp).clip(CircleShape)
                                .background(if (favoritesOnly) Color(0xFFD93668) else theme.interactiblePanel_color)
                                .clickable { favoritesOnly = !favoritesOnly },
                            contentAlignment = Alignment.Center
                        ) {
                            Text(
                                text = if (favoritesOnly) "♥" else "♡",
                                color = if (favoritesOnly) Color.White else Color(0xFFD93668),
                                style = LocalThemeManager.current.getTitleFont(fontSize = 30.sp)
                            )
                        }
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
        private fun MyStoryCard(story: Story, isFavorite: Boolean, onFavorite: () -> Unit) {
            val theme = LocalThemeManager.current.appTheme
            Card(
                modifier = Modifier.fillMaxWidth().heightIn(min = 166.dp),
                shape = RoundedCornerShape(15.dp),
                colors = CardDefaults.cardColors(containerColor = theme.secondaryPanel_color)
        ) {
                Column(Modifier.fillMaxWidth().padding(9.dp)) {
                    Box(Modifier.fillMaxWidth().height(92.dp).clip(RoundedCornerShape(10.dp)).background(story.color))
                    Spacer(Modifier.height(7.dp))
                    Text(story.name, color = theme.text_color, style = LocalThemeManager.current.getTextFont(fontSize = 16.sp, fontWeight = FontWeight.SemiBold), maxLines = 2, overflow = TextOverflow.Ellipsis, minLines = 2)
                    Spacer(Modifier.height(5.dp))
                    Row(Modifier.fillMaxWidth(), verticalAlignment = Alignment.CenterVertically) {
                        Text(story.authors, modifier = Modifier.weight(1f), color = theme.secondaryText_color, style = LocalThemeManager.current.getTextFont(fontSize = 13.sp), maxLines = 1, overflow = TextOverflow.Ellipsis)
                        Box(Modifier.size(32.dp).clip(CircleShape).clickable(onClick = onFavorite), contentAlignment = Alignment.Center) {
                            Text(if (isFavorite) "♥" else "♡", color = Color(0xFFD93668), style = LocalThemeManager.current.getTitleFont(fontSize = 22.sp))
                        }
                        Box(Modifier.size(32.dp).clip(CircleShape).background(theme.interactiblePanel_color), contentAlignment = Alignment.Center) {
                            Text("⚙", color = theme.text_color, style = LocalThemeManager.current.getTitleFont(fontSize = 18.sp))
                        }
                    }
                }
            }
        }

        @Composable
        private fun SearchInput(value: String, onValueChange: (String) -> Unit, modifier: Modifier, placeholder: String) {
            val theme = LocalThemeManager.current.appTheme
            Box(modifier.height(50.dp).clip(RoundedCornerShape(12.dp)).background(theme.interactiblePanel_color).padding(horizontal = 16.dp), contentAlignment = Alignment.CenterStart) {
                if (value.isEmpty()) Text(placeholder, color = theme.tertiaryText_color, style = LocalThemeManager.current.getTextFont(fontSize = 17.sp))
                BasicTextField(value = value, onValueChange = onValueChange, singleLine = true, textStyle = LocalThemeManager.current.getTextFont(color = theme.text_color, fontSize = 18.sp), modifier = Modifier.fillMaxWidth())
            }
        }
