package amu.wmi.eyelearner.app.task


import amu.wmi.eyelearner.app.navigation.GenerateResources
import amu.wmi.eyelearner.app.navigation.RgbColor
import amu.wmi.eyelearner.app.repository.resource.getResources
import amu.wmi.eyelearner.app.repository.resource.Resourcable
import amu.wmi.eyelearner.app.repository.resource.Resource
import amu.wmi.eyelearner.app.repository.resource.ResourceIntent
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
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import org.koin.compose.viewmodel.koinViewModel
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.ui.Alignment
import androidx.compose.ui.graphics.Color


@Composable

fun TaskRoute(
    storyId: String,
    taskId: String,
    onBack: () ->Unit,
    onResourceIntent: (ResourceIntent) -> Unit,
    viewModel: TaskViewModel = koinViewModel()
){
    val state by viewModel.state.collectAsState()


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
    val themeManager = LocalThemeManager.current
    val theme = themeManager.appTheme

    val resources: List<Resource> = getResources(
        listOf<Resourcable>(
            Resource.Box(height = 50f, color = RgbColor(Color.Blue)),
            Resource.Title(text = "Zadanie", textSize = 28f, textColor = ThemeColor.MAIN_TEXT),
            Resource.Text(text = "treść zadania", textColor = ThemeColor.TEXT),
            Resource.Spacer(20f),
            Resource.Resources(),

    //      Button zakończ
        )
    )


    Box(modifier = Modifier.fillMaxSize()){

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

                GenerateResources(resources, onResourceIntent)
            }
        }

        MenuCreature(
            heightMin = 0.290f,
            heightMax = 0.3f,
            modifier = Modifier.align(Alignment.BottomEnd)
        )
    }
}








