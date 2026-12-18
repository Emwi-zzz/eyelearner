package amu.wmi.eyelearner.app.story.presentation

//region imports
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import org.koin.compose.viewmodel.koinViewModel
import androidx.compose.ui.BiasAlignment

import amu.wmi.eyelearner.app.presentation.theme.LocalThemeManager
import amu.wmi.eyelearner.app.presentation.theme.MenuCreature
import amu.wmi.eyelearner.app.presentation.theme.ThemeColor
import amu.wmi.eyelearner.app.presentation.toComposeColor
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

import amu.wmi.eyelearner.app.story.domain.model.Story
import androidx.compose.foundation.text.BasicTextField

//endregion

@Composable
fun MyStoriesRoute(
    onOpenStory: (String) ->Unit,
    viewModel: MyStoriesViewModel = koinViewModel())
{
    val state by viewModel.state.collectAsState()

    MyStoriesScreen(
        state = state,
        onIntent = viewModel::handleIntent,
        onOpenStory = onOpenStory
    )
}


@Composable
fun MyStoriesScreen(
    state: MyStoriesScreenState,
    onIntent: (MyStoriesIntent) -> Unit,
    onOpenStory : (String) -> Unit,
) {
    Box(modifier = Modifier.fillMaxSize()) {

        FilterBarAndMyStories(
            state=state,
            onOpenStory = onOpenStory,
        )

        MenuCreature(
            heightMin = 0.290f,
            heightMax = 0.3f,
            modifier = Modifier.align(
                BiasAlignment(horizontalBias = 4f / 6f, verticalBias = 1f)
            )
        )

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
        val theme = LocalThemeManager.current

        val results = state.stories.filter {
            it.name.contains(query, ignoreCase = true) &&
                    (!favoritesOnly || it.name in favoriteTitles) &&
                    (selectedFilter == "Wszystkie")
        }

        Box(modifier = Modifier.fillMaxSize()) {

            Column(Modifier.fillMaxSize().padding(horizontal = 20.dp, vertical = 16.dp), horizontalAlignment = Alignment.CenterHorizontally) {
                Column(
                    Modifier.widthIn(max = 1160.dp).fillMaxWidth().clip(RoundedCornerShape(20.dp))
                        .background(theme.getColor(ThemeColor.SECONDARY_PANEL)).padding(horizontal = 22.dp, vertical = 20.dp),
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {
                    Text("Moje fabuły", style = LocalThemeManager.current.getTitleFont(fontSize = 32.sp, fontWeight = FontWeight.Bold))
                    Spacer(Modifier.height(10.dp))
                    Row(Modifier.fillMaxWidth(), verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                        SearchInput(query, { query = it }, Modifier.weight(1f), "Szukaj po nazwie...")
                        Box {
                            Button(
                                onClick = { filterExpanded = true },
                                shape = RoundedCornerShape(12.dp),
                                colors = ButtonDefaults.buttonColors(
                                    containerColor = theme.getColor(ThemeColor.INTERACTIBLE_PANEL),
                                    contentColor = theme.getColor(ThemeColor.TEXT)
                                ),
                                contentPadding = PaddingValues(horizontal = 26.dp, vertical = 12.dp)
                            ) {
                                Text("Filtruj", style = LocalThemeManager.current.getTextFont(fontSize = 18.sp, fontWeight = FontWeight.SemiBold))
                            }
                            DropdownMenu(
                                expanded = filterExpanded,
                                onDismissRequest = { filterExpanded = false },
                                shape = RoundedCornerShape(14.dp),
                                containerColor = theme.getColor(ThemeColor.SECONDARY_PANEL),
                                tonalElevation = 0.dp,
                                shadowElevation = 8.dp
                            ) {
                                listOf("Wszystkie", "Kurs", "Fabuła").forEach { option ->
                                    DropdownMenuItem(
                                        text = {
                                            Text(
                                                option,
                                                style = LocalThemeManager.current.getTextFont(
                                                    color = if (selectedFilter == option) theme.getColor(ThemeColor.MAIN_TEXT) else theme.getColor(ThemeColor.TEXT),
                                                    fontSize = 17.sp,
                                                    fontWeight = if (selectedFilter == option) FontWeight.Bold else FontWeight.Medium
                                                )
                                            )
                                        },
                                        onClick = { selectedFilter = option; filterExpanded = false }
                                    )
                                }
                            }
                        }
                        Text(
                            text = if (favoritesOnly) "♥" else "♡",
                            modifier = Modifier.clip(CircleShape).clickable { favoritesOnly = !favoritesOnly }.padding(horizontal = 5.dp, vertical = 1.dp),
                            color = Color(0xFFD93668), style = LocalThemeManager.current.getTitleFont(fontSize = 34.sp, fontWeight = FontWeight.Bold)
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
                if (results.isEmpty()) Text("Nie znaleziono fabuł ani kursów.", color = theme.getColor(ThemeColor.SECONDARY_PANEL))
            }
        }
    }

        @Composable
        private fun MyStoryCard(story: Story, isFavorite: Boolean, onOpenStory:(String)->Unit, onFavorite: () -> Unit) {
            val theme = LocalThemeManager.current
            Card(
                modifier = Modifier.fillMaxWidth().heightIn(min = 166.dp).clickable { onOpenStory(story.id)},
                shape = RoundedCornerShape(15.dp),
                colors = CardDefaults.cardColors(containerColor = theme.getColor(ThemeColor.SECONDARY_PANEL))
        ) {
                Column(Modifier.fillMaxWidth().padding(9.dp)) {
                    Box(Modifier.fillMaxWidth().height(92.dp).clip(RoundedCornerShape(10.dp)).background(story.color.toComposeColor()))
                    Spacer(Modifier.height(7.dp))
                    Text(story.name, color = theme.getColor(ThemeColor.TEXT), style = LocalThemeManager.current.getTextFont(fontSize = 16.sp, fontWeight = FontWeight.Medium), maxLines = 2, overflow = TextOverflow.Ellipsis, minLines = 2)
                    Spacer(Modifier.height(5.dp))
                    Row(Modifier.fillMaxWidth(), verticalAlignment = Alignment.CenterVertically) {
                        Text(story.authors, modifier = Modifier.weight(1f), color = theme.getColor(ThemeColor.SECONDARY_TEXT), fontSize = 13.sp, maxLines = 1, overflow = TextOverflow.Ellipsis)
                        Text(if (isFavorite) "♥" else "♡", modifier = Modifier.clickable(onClick = onFavorite).padding(horizontal = 4.dp), color = Color(0xFFD93668), fontSize = 22.sp)
                        Text("⚙", color = theme.getColor(ThemeColor.TERTIARY_TEXT), style = LocalThemeManager.current.getTextFont(fontSize = 21.sp, fontWeight = FontWeight.Medium))
                    }
                }
            }
        }

        @Composable
        private fun SearchInput(value: String, onValueChange: (String) -> Unit, modifier: Modifier, placeholder: String) {
            val theme = LocalThemeManager.current
            Box(modifier.height(52.dp).clip(RoundedCornerShape(12.dp)).background(theme.getColor(ThemeColor.INTERACTIBLE_PANEL)).padding(horizontal = 16.dp), contentAlignment = Alignment.CenterStart) {
                if (value.isEmpty()) Text(placeholder, color = theme.getColor(ThemeColor.TERTIARY_TEXT), style = LocalThemeManager.current.getTextFont(fontSize = 17.sp))
                BasicTextField(value = value, onValueChange = onValueChange, singleLine = true, textStyle = LocalThemeManager.current.getTextFont(color = theme.getColor(ThemeColor.TEXT), fontSize = 18.sp), modifier = Modifier.fillMaxWidth())
            }
        }
