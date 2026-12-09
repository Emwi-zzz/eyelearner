package amu.wmi.eyelearner.app.stories


import amu.wmi.eyelearner.app.navigation.GenericMenu
import amu.wmi.eyelearner.app.navigation.MenuType
import amu.wmi.eyelearner.app.navigation.NavigationData
import amu.wmi.eyelearner.app.repository.story.ResourceType
import amu.wmi.eyelearner.app.theme.LocalThemeManager
import amu.wmi.eyelearner.app.theme.MenuCreature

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
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import org.koin.compose.viewmodel.koinViewModel
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.ui.Alignment
import androidx.compose.ui.text.style.TextAlign



@Composable

fun TaskRoute(
    storyId: String,
    navData: NavigationData,
    taskId: String,
    onBack: () ->Unit,
    viewModel: TaskViewModel = koinViewModel()
){
    val state by viewModel.state.collectAsState()

    LaunchedEffect(storyId, taskId){
        viewModel.loadTask(storyId, taskId)
    }
    val profileNavData = navData.copy(
        onLoggedOut = navData.onLoggedOut,
        profileName = state.user.userName,
        profileAvatarUrl = state.user.avatarUri
    )

    TaskScreen(
        state= state,
        navData= profileNavData,
        onAnswerChange = viewModel::updateAnswer,
        onBack = onBack,
        onSaveAnswer = viewModel::saveAnswer
    )
}

@Composable
fun TaskScreen(
    state: TaskScreenState,
    navData: NavigationData,
    onAnswerChange: (Int, String) ->Unit,
    onBack:()->Unit,
    onSaveAnswer: () -> Unit,
){
    val themeManager = LocalThemeManager.current
    val theme = themeManager.appTheme
    Box(modifier = Modifier.fillMaxSize()){
        GenericMenu(
            navData = navData,
            openedMenu = MenuType.myStories,
            userName = navData.profileName,
            creature = {
                MenuCreature(
                    heightMin = 0.290f,
                    heightMax = 0.3f,
                    modifier = Modifier.align(Alignment.BottomEnd)
                )
            }
        ) {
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
                        modifier = Modifier.padding(horizontal=10.dp,vertical =20.dp),
                        verticalArrangement = Arrangement.spacedBy(12.dp)
                    ) {

                        TextButton(onClick = onBack) {
                            Text(
                                "Powrót",
                                style = themeManager.getTextFont(color = theme.text_color)
                            )
                        }
                    }


                    Column(
                        modifier =Modifier.padding(20.dp)
                    ) {
                        when {
                            state.isLoading -> Text(
                                "Ładowanie zadania…",
                                style = themeManager.getTextFont(color = theme.text_color)
                            )

                            state.errorMessage != null -> Text(
                                state.errorMessage,
                                style = themeManager.getTextFont(color = theme.text_color)
                            )

                            state.task != null -> {
                                state.task.resources.forEachIndexed { index, resource ->
                                    when (resource.type) {
                                        ResourceType.TITLE -> Text(
                                            text = resource.value,
                                            modifier = Modifier.fillMaxWidth(),
                                            textAlign = TextAlign.Center,
                                            style = themeManager.getTitleFont(
                                                color = theme.mainText_color,
                                                fontSize = 28.sp
                                            )
                                        )

                                        ResourceType.HEADER -> Text(
                                            resource.value,
                                            style = themeManager.getTitleFont(
                                                color = theme.text_color,
                                                fontSize = 100.sp
                                            )
                                        )

                                        ResourceType.TEXT -> Text(
                                            text=resource.value,
                                            modifier = Modifier.padding(top = 30.dp),
                                            style = themeManager.getTextFont(
                                                color = LocalThemeManager.current.appTheme.secondaryText_color,
                                                fontSize = 30.sp
                                            )
                                        )

                                        ResourceType.INPUT_FIELD -> OutlinedTextField(
                                            value = state.answers[index].orEmpty(),
                                            onValueChange = { onAnswerChange(index, it) },
                                            textStyle = themeManager.getTitleFont(
                                                color = theme.secondaryText_color
                                            ),
                                            label = { Text(text=resource.value, style = themeManager.getTextFont(color = theme.secondaryText_color)) },
                                            modifier = Modifier.fillMaxWidth(),
                                        )
                                    }

                                    Spacer(Modifier.height(4.dp))
                                }
                                Button(
                                    onClick = onSaveAnswer,
                                    modifier = Modifier.fillMaxWidth().padding(top=20.dp)
                                ) {
                                    Text("Zapisz odpowiedź", style = themeManager.getTitleFont())
                                }

                                if (state.isAnswerSaved) {
                                    Text(
                                        text = "Odpowiedź została zapisana.",
                                        style = themeManager.getTextFont(color = theme.text_color)
                                    )
                                }
                                Button(
                                    onClick = {},
                                    modifier = Modifier.fillMaxWidth().padding(top=20.dp)
                                ) {
                                    Text("Zakończ", style = themeManager.getTitleFont())
                                }

                            }
                        }

                    }}}
                }
        }
}