package amu.wmi.eyelearner.app.story.presentation


import amu.wmi.eyelearner.app.presentation.GenerateResources
import amu.wmi.eyelearner.app.presentation.ResourceIntent
import amu.wmi.eyelearner.app.presentation.theme.LocalThemeManager
import amu.wmi.eyelearner.app.presentation.theme.MenuCreature
import amu.wmi.eyelearner.app.presentation.theme.ThemeColor
import amu.wmi.eyelearner.common.Resourcable
import amu.wmi.eyelearner.common.Resource
import amu.wmi.eyelearner.common.getResources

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
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import org.koin.compose.viewmodel.koinViewModel
import androidx.compose.material3.Surface
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.ui.Alignment


@Composable

fun TaskRoute(
    taskId: String,
    onBack: () ->Unit,
    onResourceIntent: (ResourceIntent) -> Unit,
    viewModel: TaskViewModel = koinViewModel()
){
    val state by viewModel.state.collectAsState()

    LaunchedEffect(taskId) {
        viewModel.loadTask(taskId)
    }

    TaskScreen(
        state= state,
        onBack = onBack,
        onResourceIntent = onResourceIntent
    )
}

@Composable
fun TaskScreen(
    state: TaskScreenState,
    onBack:()->Unit,
    onResourceIntent: (ResourceIntent) -> Unit,
){
    val theme = LocalThemeManager.current

    Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.TopCenter) {
        Surface(
            modifier = Modifier
                .widthIn(max = 920.dp)
                .fillMaxWidth()
                .padding(horizontal = 20.dp, vertical = 18.dp)
            ,shape = RoundedCornerShape(18.dp)
            ,color = theme.getColor(ThemeColor.MAIN_PANEL)
            ,shadowElevation = 2.dp
        ) {
            Column(
                modifier = Modifier
                    .padding(20.dp)
                    .verticalScroll(rememberScrollState()),
                verticalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                TextButton(onClick = onBack) { Text(text = "Powrót", style = theme.getTextFont(color = theme.getColor(ThemeColor.TEXT))) }


                GenerateResources(
                    getResources(
                        Resource.Title(text = state.task?.name ?: "none" , textSize = 28f, textColor = ThemeColor.MAIN_TEXT, horizontalAlligment = Resource.HorizontalAlligment.CENTER),
                    ) +
                    state.resources,

                    onResourceIntent)
            }

        }

        MenuCreature(
            heightMin = 0.290f,
            heightMax = 0.3f,
            modifier = Modifier.align(Alignment.BottomEnd)
        )
    }

}









