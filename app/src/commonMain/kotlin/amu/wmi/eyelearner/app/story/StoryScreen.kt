package amu.wmi.eyelearner.app.story


import amu.wmi.eyelearner.app.navigation.GenerateResources
import amu.wmi.eyelearner.app.repository.resource.getResources
import amu.wmi.eyelearner.app.repository.resource.Resourcable
import amu.wmi.eyelearner.app.repository.resource.Resource
import amu.wmi.eyelearner.app.repository.resource.Resource.ButtonType
import amu.wmi.eyelearner.app.repository.resource.ResourceIntent
import amu.wmi.eyelearner.app.repository.story.Story
import amu.wmi.eyelearner.app.theme.LocalThemeManager
import amu.wmi.eyelearner.app.theme.MenuCreature
import amu.wmi.eyelearner.app.theme.ThemeColor
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import org.koin.compose.viewmodel.koinViewModel


@Composable
fun StoryRoute(
    storyId: String,
    onBack: () -> Unit,
    onResourceIntent: (ResourceIntent) -> Unit,
    viewModel: StoryViewModel = koinViewModel(),
) {
    val state by viewModel.state.collectAsState()

    LaunchedEffect(storyId) {
        viewModel.loadStory(storyId)
    }

    StoryScreen(
        state = state,
        onBack = onBack,
        onResourceIntent = onResourceIntent
    )
}

@Composable
fun StoryScreen(
    state: StoryScreenState,
    onBack: () -> Unit,
    onResourceIntent: (ResourceIntent) -> Unit,
) {
    val themeManager = LocalThemeManager.current
    val theme = themeManager.appTheme


    Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.TopCenter) {
        Surface(
            modifier = Modifier
                .widthIn(max = 920.dp)
                .fillMaxWidth()
                .padding(horizontal = 20.dp, vertical = 18.dp)
            ,shape = RoundedCornerShape(18.dp)
            ,color = theme.mainPanel_color
            ,shadowElevation = 2.dp
        ) {
            Column(
                modifier = Modifier
                    .padding(20.dp)
                    .verticalScroll(rememberScrollState()),
                verticalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                TextButton(onClick = onBack) { Text(text = "Powrót", style = themeManager.getTextFont(color = theme.text_color)) }


                GenerateStoryContent(state, onResourceIntent)
            }

        }

        MenuCreature(
            heightMin = 0.290f,
            heightMax = 0.3f,
            modifier = Modifier.align(Alignment.BottomEnd)
        )
    }

}



@Composable
private fun GenerateStoryContent(
    state: StoryScreenState,
    onResourceIntent : (ResourceIntent) -> Unit,
) {
    when {
        state.isLoading -> { /* Text */ }
        state.errorMessage != null -> { /* Text */ }
        state.story != null -> { StoryContent(story = state.story, onResourceIntent = onResourceIntent) }
    }
}

@Composable
private fun StoryContent(
    story: Story,
    onResourceIntent : (ResourceIntent) -> Unit,
) {
    val themeManager = LocalThemeManager.current
    val theme = themeManager.appTheme


    val resources: List<Resource> = getResources(
        listOf<Resourcable>(
            Resource.Box(height = 150f, color = story.color),
            Resource.Title(text = story.name, textSize = 28f, textColor = ThemeColor.MAIN_TEXT),
            Resource.Text(text = "Autorzy: ${story.authors}", textColor = ThemeColor.TEXT),
            Resource.Text(text = "Semestr: ${story.semester}", textColor = ThemeColor.TEXT),
            Resource.Spacer(20f),
            Resource.Resources(
                getResources(
                    listOf<Resourcable>(
                        Resource.Header(text = "Task 1", textSize = 28f, textColor = ThemeColor.MAIN_TEXT),
                        Resource.Text(text = "zadanie do zrobienia", textColor = ThemeColor.TEXT),
                        Resource.Button(
                            ButtonType.OPEN_TASK,
                            "open task",
                            buttonColor = ThemeColor.CREATURE_BODY,
                        )
                    )
                ),
                putInsideCard = true)
        )
    )


    GenerateResources(resources, onResourceIntent)

}







