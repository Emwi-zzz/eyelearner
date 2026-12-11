//package amu.wmi.eyelearner.app.stories
//
//
//import amu.wmi.eyelearner.app.navigation.GenericMenu
//import amu.wmi.eyelearner.app.navigation.MenuType
//import amu.wmi.eyelearner.app.navigation.NavigationData
//import amu.wmi.eyelearner.app.repository.story.Story
//import amu.wmi.eyelearner.app.theme.LocalThemeManager
//import amu.wmi.eyelearner.app.theme.MenuCreature
//import androidx.compose.foundation.background
//import androidx.compose.foundation.clickable
//import androidx.compose.foundation.layout.Arrangement
//import androidx.compose.foundation.layout.Box
//import androidx.compose.foundation.layout.Column
//import androidx.compose.foundation.layout.Spacer
//import androidx.compose.foundation.layout.fillMaxSize
//import androidx.compose.foundation.layout.fillMaxWidth
//import androidx.compose.foundation.layout.height
//import androidx.compose.foundation.layout.padding
//import androidx.compose.foundation.layout.widthIn
//import androidx.compose.foundation.rememberScrollState
//import androidx.compose.foundation.shape.RoundedCornerShape
//import androidx.compose.foundation.verticalScroll
//import androidx.compose.material3.Card
//import androidx.compose.material3.CardDefaults
//import androidx.compose.material3.Text
//import androidx.compose.material3.TextButton
//import androidx.compose.runtime.Composable
//import androidx.compose.runtime.LaunchedEffect
//import androidx.compose.runtime.collectAsState
//import androidx.compose.runtime.getValue
//import androidx.compose.ui.Alignment
//import androidx.compose.ui.Modifier
//import androidx.compose.ui.draw.clip
//import androidx.compose.ui.text.font.FontWeight
//import androidx.compose.ui.unit.dp
//import androidx.compose.ui.unit.sp
//import org.koin.compose.viewmodel.koinViewModel
//import amu.wmi.eyelearner.app.repository.resource.Task
//
//
//@Composable
//fun StoryDetailsRoute(
//    storyId: String,
//    onOpenTask: (String, String) -> Unit,
//    onBack: () -> Unit,
//    viewModel: StoryDetailsViewModel = koinViewModel()
//) {
//    val state by viewModel.state.collectAsState()
//
//    LaunchedEffect(storyId) {
//        viewModel.loadStory(storyId)
//    }
//
//    StoryScreen(
//        state = state,
//        onOpenTask = onOpenTask,
//        onBack = onBack
//    )
//}
//
//@Composable
//fun StoryScreen(
//    state: StoryDetailsScreenState,
//    onOpenTask: (String, String) -> Unit,
//    onBack: () -> Unit
//) {
//    val themeManager = LocalThemeManager.current
//    val theme = themeManager.appTheme
//    Box(modifier = Modifier.fillMaxSize()){
//
//        MenuCreature(
//            heightMin = 0.290f,
//            heightMax = 0.3f,
//            modifier = Modifier.align(Alignment.BottomEnd)
//        )
//
//        Column(
//            modifier = Modifier
//                .fillMaxSize()
//                .verticalScroll(rememberScrollState())
//                .padding(horizontal = 20.dp, vertical = 18.dp),
//            horizontalAlignment = Alignment.CenterHorizontally
//        ) {
//            Card(
//                modifier = Modifier
//                    .widthIn(max = 920.dp)
//                    .fillMaxWidth(),
//                shape = RoundedCornerShape(18.dp),
//                colors = CardDefaults.cardColors(
//                    containerColor = theme.mainPanel_color
//                )
//            ) {
//                Column(
//                    modifier = Modifier.padding(20.dp),
//                    verticalArrangement = Arrangement.spacedBy(12.dp)
//                ) {
//                    TextButton(onClick = onBack) {
//                        Text(
//                            text = "Powrót",
//                            style = themeManager.getTextFont(color = theme.text_color)
//                        )
//                    }
//
//                    when {
//                        state.isLoading -> {
//                            Text(
//                                text = "Ładowanie historii…",
//                                style = themeManager.getTextFont(color = theme.text_color)
//                            )
//                        }
//
//                        state.errorMessage != null -> {
//                            Text(
//                                text = state.errorMessage,
//                                style = themeManager.getTextFont(color = theme.text_color)
//                            )
//                        }
//
//                        state.story != null -> {
//                            StoryContent(
//                                story = state.story,
//                                onOpenTask = onOpenTask
//                            )
//                        }
//                    }
//                }
//            }
//        }
//
//    }
//}
//
//@Composable
//private fun StoryContent(
//    story: Story,
//    onOpenTask: (String, String) -> Unit
//) {
//    val themeManager = LocalThemeManager.current
//    val theme = themeManager.appTheme
//
//    Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
//        Box(
//            modifier = Modifier
//                .fillMaxWidth()
//                .height(150.dp)
//                .clip(RoundedCornerShape(16.dp))
//                .background(story.color)
//        )
//
//        Text(
//            text = story.name,
//            style = themeManager.getTitleFont(
//                color = theme.mainText_color,
//                fontSize = 28.sp,
//                fontWeight = FontWeight.Bold
//            )
//        )
//
//        Text(
//            text = "Autorzy: ${story.authors}",
//            style = themeManager.getTextFont(color = theme.text_color)
//        )
//
//        Text(
//            text = "Semestr: ${story.semester}",
//            style = themeManager.getTextFont(color = theme.text_color)
//        )
//
//        Spacer(Modifier.height(8.dp))
//
//        Text(
//            text = "Zadania",
//            style = themeManager.getTitleFont(
//                color = theme.mainText_color,
//                fontSize = 22.sp
//            )
//        )
//
//        if (story.tasks.isEmpty()) {
//            Text(
//                text = "Ten kurs nie ma jeszcze zadań.",
//                style = themeManager.getTextFont(color = theme.secondaryText_color)
//            )
//        } else {
//            story.tasks.forEach { task ->
//                Card(
//                    modifier = Modifier
//                        .fillMaxWidth()
//                        .clickable {
//                            onOpenTask(story.id, task.id)
//                        },
//                    shape = RoundedCornerShape(12.dp),
//                    colors = CardDefaults.cardColors(
//                        containerColor = theme.secondaryPanel_color
//                    )
//                ) {
//                    Column(
//                        modifier = Modifier.padding(16.dp),
//                        verticalArrangement = Arrangement.spacedBy(4.dp)
//                    ) {
//                        Text(
//                            text = task.name,
//                            style = themeManager.getTitleFont(
//                                color = theme.text_color,
//                                fontSize = 18.sp
//                            )
//                        )
//
//                        Text(
//                            text = "${task.resources.size} elementów",
//                            style = themeManager.getTextFont(
//                                color = theme.secondaryText_color,
//                                fontSize = 14.sp
//                            )
//                        )
//                    }
//                }
//            }
//        }
//    }
//}