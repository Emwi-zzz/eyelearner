package amu.wmi.eyelearner.app.story.presentation

//region imports
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import org.koin.compose.viewmodel.koinViewModel
import androidx.compose.ui.BiasAlignment
import androidx.compose.foundation.clickable

import amu.wmi.eyelearner.app.presentation.theme.LocalThemeManager
import amu.wmi.eyelearner.app.presentation.theme.MenuCreature
import amu.wmi.eyelearner.app.presentation.theme.ThemeColor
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

import amu.wmi.eyelearner.app.story.domain.model.Story
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.text.BasicTextField
import androidx.compose.foundation.verticalScroll

//endregion

@Composable
fun SearchStoriesRoute(
    onOpenStory: (String) ->Unit,
    viewModel: SearchStoriesViewModel = koinViewModel())
{
    val state by viewModel.state.collectAsState()


    SearchStoresScreen(
        state = state,
        onIntent = viewModel::handleIntent,
        onOpenStory = onOpenStory
    )
}


@Composable
fun SearchStoresScreen(
    state: SearchStoriesScreenState,
    onOpenStory: (String) ->Unit,
    onIntent: (SearchStoriesIntent) -> Unit,
    onNavigateToLogin: () -> Unit = {}
) {
    Box(modifier = Modifier.fillMaxSize()) {

        SearchBarAndResults(
            state=state,
            onOpenStory = onOpenStory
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
fun SearchBarAndResults(state: SearchStoriesScreenState,onOpenStory:(String)->Unit) {
    var query by remember { mutableStateOf("") }
    var selectedFilter by remember { mutableStateOf("Wszystkie") }
    var filterExpanded by remember { mutableStateOf(false) }
    val theme = LocalThemeManager.current
    val results = state.stories.filter {
        (it.name.contains(query, ignoreCase = true) || it.authors.contains(query, ignoreCase = true)) &&
                (selectedFilter == "Wszystkie")
    }

    Box(modifier = Modifier.fillMaxSize()) {

            Box(Modifier.fillMaxSize().verticalScroll(rememberScrollState()).padding(horizontal = 20.dp, vertical = 18.dp)) {
                Column(
                    modifier = Modifier.align(Alignment.TopCenter).widthIn(max = 920.dp).fillMaxWidth()
                        .clip(RoundedCornerShape(18.dp)).background(theme.getColor(ThemeColor.SECONDARY_PANEL)).padding(18.dp),
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {
                    Text("Wyszukiwarka fabuł/kursów", style = LocalThemeManager.current.getTitleFont(fontSize = 32.sp, fontWeight = FontWeight.Bold))
                    Spacer(Modifier.height(12.dp))
                    Row(Modifier.fillMaxWidth(), verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                        SearchInput(query, { query = it }, Modifier.weight(1f), "Wyszukaj fabułę lub kurs...")
                        Box {
                            Button(
                                onClick = { filterExpanded = true },
                                shape = RoundedCornerShape(12.dp),
                                colors = ButtonDefaults.buttonColors(
                                    containerColor = theme.getColor(ThemeColor.SECONDARY_PANEL),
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
                    }
                    Spacer(Modifier.height(14.dp))

                    Column(Modifier.fillMaxWidth().clip(RoundedCornerShape(14.dp)).background(theme.getColor(ThemeColor.MAIN_PANEL)).padding(horizontal = 12.dp, vertical = 6.dp)) {
                        if (results.isEmpty()) {
                            Text("Brak wyników. Spróbuj zmienić wyszukiwaną frazę.", modifier = Modifier.fillMaxWidth().padding(18.dp), color = theme.getColor(ThemeColor.SECONDARY_TEXT))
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
private fun SearchResultRow(item: Story, onClick: () -> Unit) {
    val theme = LocalThemeManager.current

    Row(
        modifier = Modifier
            .fillMaxWidth()
            .clip(RoundedCornerShape(8.dp))
            .padding(horizontal = 8.dp, vertical = 9.dp)
            .clickable(onClick = onClick),
        verticalAlignment = Alignment.CenterVertically,
    ) {
        Text(
            text = item.name,
            modifier = Modifier.weight(1f),
            color = theme.getColor(ThemeColor.SECONDARY_TEXT),
            style = theme.getTextFont(fontSize = 18.sp, fontWeight = FontWeight.Medium),
            maxLines = 1,
            overflow = TextOverflow.Ellipsis,
        )
        Spacer(Modifier.width(12.dp))
        Text(
            text = item.authors,
            color = theme.getColor(ThemeColor.SECONDARY_TEXT),
            style = theme.getTextFont(fontSize = 14.sp),
            maxLines = 1,
        )
    }
}


@Composable
private fun SearchInput(
    value: String,
    onValueChange: (String) -> Unit,
    modifier: Modifier,
    placeholder: String,
) {
    val theme = LocalThemeManager.current

    Box(
        modifier = modifier
            .height(52.dp)
            .clip(RoundedCornerShape(12.dp))
            .background(theme.getColor(ThemeColor.INTERACTIBLE_PANEL))
            .padding(horizontal = 16.dp),
        contentAlignment = Alignment.CenterStart,
    ) {
        if (value.isEmpty()) {
            Text(
                text = placeholder,
                color = theme.getColor(ThemeColor.TERTIARY_TEXT),
                style = theme.getTextFont(fontSize = 17.sp),
            )
        }
        BasicTextField(
            value = value,
            onValueChange = onValueChange,
            singleLine = true,
            textStyle = theme.getTextFont(
                color = theme.getColor(ThemeColor.TEXT),
                fontSize = 18.sp,
            ),
            modifier = Modifier.fillMaxWidth(),
        )
    }
}