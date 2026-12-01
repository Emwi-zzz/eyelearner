package amu.wmi.eyelearner.app.stories

import amu.wmi.eyelearner.app.navigation.GenericMenu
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
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.foundation.text.BasicTextField
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.DropdownMenu
import androidx.compose.material3.DropdownMenuItem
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
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

private data class StoryItem(
    val title: String,
    val author: String,
    val semester: String,
    val color: Color,
    val category: String = "Kurs"
)

private val sampleStories = listOf(
    StoryItem("Zbieranie grzybów 2026/2027", "Tomasz Grzybialski", "2026/2027", Color(0xFF52D27E), "Fabuła"),
    StoryItem("Pokonywanie Saurona 3001/3021", "Gandalf Szary", "3001/3021", Color(0xFFD93668), "Fabuła"),
    StoryItem("Przedmiot do uwalniania studentów 1993/2027", "Mateusz Uwalski", "1993/2027", Color(0xFF39B5D2)),
    StoryItem("Algebra psychiczna 2026/2027", "Małgorzata Kowalewska", "2026/2027", Color(0xFF39B5D2)),
    StoryItem("Podstawy przetrwania na uczelni", "Jan Kowalski", "2026/2027", Color(0xFFE5E94D)),
    StoryItem("Wprowadzenie do magii praktycznej", "Merlin Ambroży", "2026/2027", Color(0xFF9B78D8), "Fabuła")
)

@Composable
fun SearchStoriesScreen(navData: NavigationData) {
    var query by remember { mutableStateOf("") }
    var selectedFilter by remember { mutableStateOf("Wszystkie") }
    var filterExpanded by remember { mutableStateOf(false) }
    val theme = LocalThemeManager.current.appTheme
    val results = sampleStories.filter {
        (it.title.contains(query, ignoreCase = true) || it.author.contains(query, ignoreCase = true)) &&
            (selectedFilter == "Wszystkie" || it.category == selectedFilter)
    }

    Box(modifier = Modifier.fillMaxSize()) {

        GenericMenu(
            navData = navData,
            userName = "",
            openedMenu = MenuType.searchStory,
            creature = {
                MenuCreature(
                    heightMin = 0.29f,
                    heightMax = 0.30f,
                    modifier = Modifier.align(Alignment.BottomEnd)
                )
            }
        ) {

            val creature = @Composable {
                MenuCreature(
                    heightMin = 0.290f, heightMax = 0.3f,
                    //modifier = Modifier.align(
                    modifier = Modifier
                        // BiasAlignment(
                        //horizontalBias = 0.85f, verticalBias = 0.7f
                        .align(Alignment.BottomEnd)
                )
            }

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
                                SearchResultRow(item)
                                if (index != results.lastIndex) Spacer(Modifier.height(2.dp))
                            }
                        }
                    }
                }
            }
        }

    }

}

@Composable
fun MyStoriesScreen(navData: NavigationData) {
    var query by remember { mutableStateOf("") }
    var favoritesOnly by remember { mutableStateOf(false) }
    var selectedFilter by remember { mutableStateOf("Wszystkie") }
    var filterExpanded by remember { mutableStateOf(false) }
    var favoriteTitles by remember { mutableStateOf(setOf("Algebra psychiczna 2026/2027")) }
    val theme = LocalThemeManager.current.appTheme
    val results = sampleStories.filter {
        it.title.contains(query, ignoreCase = true) &&
            (!favoritesOnly || it.title in favoriteTitles) &&
            (selectedFilter == "Wszystkie" || it.category == selectedFilter)
    }

    Box(modifier = Modifier.fillMaxSize()) {

        GenericMenu(
            navData = navData,
            userName = "",
            openedMenu = MenuType.myStories,
            creature = {
                MenuCreature(heightMin = 0.29f, heightMax = 0.30f, modifier = Modifier.align(Alignment.BottomEnd))
            }
        ) {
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
                    items(results, key = { it.title }) { item ->
                        MyStoryCard(
                            item = item,
                            isFavorite = item.title in favoriteTitles,
                            onFavorite = {
                                favoriteTitles = if (item.title in favoriteTitles) favoriteTitles - item.title else favoriteTitles + item.title
                            }
                        )
                    }
                }
                if (results.isEmpty()) Text("Nie znaleziono fabuł ani kursów.", color = theme.secondaryText_color)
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

@Composable
private fun SearchResultRow(item: StoryItem) {
    val theme = LocalThemeManager.current.appTheme
    Row(
        Modifier.fillMaxWidth().clip(RoundedCornerShape(8.dp)).padding(horizontal = 8.dp, vertical = 9.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Text(item.title, modifier = Modifier.weight(1f), color = theme.text_color, style = LocalThemeManager.current.getTextFont(fontSize = 16.sp), maxLines = 1, overflow = TextOverflow.Ellipsis)
        Spacer(Modifier.width(12.dp))
        Text(item.author, color = theme.secondaryText_color, style = LocalThemeManager.current.getTextFont(fontSize = 11.sp), maxLines = 1)
    }
}

@Composable
private fun MyStoryCard(item: StoryItem, isFavorite: Boolean, onFavorite: () -> Unit) {
    val theme = LocalThemeManager.current.appTheme
    Card(
        modifier = Modifier.fillMaxWidth().heightIn(min = 166.dp),
        shape = RoundedCornerShape(15.dp),
        colors = CardDefaults.cardColors(containerColor = theme.secondaryPanel_color)
    ) {
        Column(Modifier.fillMaxWidth().padding(9.dp)) {
            Box(Modifier.fillMaxWidth().height(92.dp).clip(RoundedCornerShape(10.dp)).background(item.color))
            Spacer(Modifier.height(7.dp))
            Text(item.title, color = theme.text_color, style = LocalThemeManager.current.getTextFont(fontSize = 13.sp), maxLines = 2, overflow = TextOverflow.Ellipsis, minLines = 2)
            Spacer(Modifier.height(5.dp))
            Row(Modifier.fillMaxWidth(), verticalAlignment = Alignment.CenterVertically) {
                Text(item.author, modifier = Modifier.weight(1f), color = theme.secondaryText_color, fontSize = 10.sp, maxLines = 1, overflow = TextOverflow.Ellipsis)
                Text(if (isFavorite) "♥" else "♡", modifier = Modifier.clickable(onClick = onFavorite).padding(horizontal = 4.dp), color = Color(0xFFD93668), fontSize = 19.sp)
                Text("⚙", color = theme.tertiaryText_color, fontSize = 16.sp)
            }
        }
    }
}
