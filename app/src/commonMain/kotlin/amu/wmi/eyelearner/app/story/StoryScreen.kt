package amu.wmi.eyelearner.app.story


import amu.wmi.eyelearner.app.navigation.GenerateResources
import amu.wmi.eyelearner.app.repository.resource.Resourcable
import amu.wmi.eyelearner.app.repository.resource.Resource
import amu.wmi.eyelearner.app.repository.story.Story
import amu.wmi.eyelearner.app.theme.LocalThemeManager
import amu.wmi.eyelearner.app.theme.MenuCreature
import amu.wmi.eyelearner.app.theme.ThemeColor
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import org.koin.compose.viewmodel.koinViewModel


@Composable
fun StoryRoute(
    storyId: String,
    onOpenTask: (String, String) -> Unit,
    onBack: () -> Unit,
    viewModel: StoryViewModel = koinViewModel()
) {
    val state by viewModel.state.collectAsState()

    LaunchedEffect(storyId) {
        viewModel.loadStory(storyId)
    }

    StoryScreen(
        state = state,
        onOpenTask = onOpenTask,
        onBack = onBack
    )
}

@Composable
fun StoryScreen(
    state: StoryScreenState,
    onOpenTask: (String, String) -> Unit,
    onBack: () -> Unit
) {
    val themeManager = LocalThemeManager.current
    val theme = themeManager.appTheme
    Box(modifier = Modifier.fillMaxSize()){

        MenuCreature(
            heightMin = 0.290f,
            heightMax = 0.3f,
            modifier = Modifier.align(Alignment.BottomEnd)
        )

        Column(
            modifier = Modifier
                .fillMaxSize()
                .verticalScroll(rememberScrollState())
                .padding(horizontal = 20.dp, vertical = 18.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Card(
                modifier = Modifier
                    .widthIn(max = 920.dp)
                    .fillMaxWidth(),
                shape = RoundedCornerShape(18.dp),
                colors = CardDefaults.cardColors(
                    containerColor = theme.mainPanel_color
                )
            ) {
                Column(
                    modifier = Modifier.padding(20.dp),
                    verticalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    TextButton(onClick = onBack) {
                        Text(
                            text = "Powrót",
                            style = themeManager.getTextFont(color = theme.text_color)
                        )
                    }

                    when {
                        state.isLoading -> {
                            Text(
                                text = "Ładowanie historii…",
                                style = themeManager.getTextFont(color = theme.text_color)
                            )
                        }

                        state.errorMessage != null -> {
                            Text(
                                text = state.errorMessage,
                                style = themeManager.getTextFont(color = theme.text_color)
                            )
                        }

                        state.story != null -> {
                            StoryContent(
                                story = state.story,
                                onOpenTask = onOpenTask
                            )
                        }
                    }
                }
            }
        }

    }
}


@Composable
private fun StoryContent(
    story: Story,
    onOpenTask: (String, String) -> Unit
) {
    val themeManager = LocalThemeManager.current
    val theme = themeManager.appTheme

    val resourcables: List<Resourcable> = listOf(
        Resource.Box(height = 150f, color = story.color),
        Resource.Title(title = story.name, textSize = 28f, textColor = ThemeColor.MAIN_TEXT),
        Resource.Text(text = "Autorzy: ${story.authors}", textColor = ThemeColor.TEXT),
        Resource.Text(text = "Semestr: ${story.semester}", textColor = ThemeColor.TEXT),
        Resource.Spacer(20f),
        Resource.Resources(),
    )

    GenerateResources(resourcables.map { it.toResource() })
}