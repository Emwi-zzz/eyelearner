package amu.wmi.eyelearner.app.resource

import amu.wmi.eyelearner.app.navigation.GenerateResource
import amu.wmi.eyelearner.app.repository.resource.ResourceType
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
fun ResourceRoute(
//    storyId: String,
//    taskId: String,
    onBack: () ->Unit,
    viewModel: ResourceViewModel = koinViewModel()
){
    val state by viewModel.state.collectAsState()

    ResourceScreen(
        state= state,
        onUserInput = viewModel::updateUserInput,
        onBack = onBack,
    )
}

@Composable
fun ResourceScreen(
    state: ResourceScreenState,
    onUserInput: (Int, String) ->Unit,
    onBack:()->Unit
){
    val themeManager = LocalThemeManager.current
    val theme = themeManager.appTheme

    Box(modifier = Modifier.fillMaxSize()){
        Column(
            modifier = Modifier.fillMaxSize().verticalScroll(rememberScrollState()).padding(horizontal = 20.dp, vertical = 18.dp),
            horizontalAlignment = Alignment.CenterHorizontally)
        {
            Card(
                modifier = Modifier.widthIn(max = 920.dp).fillMaxWidth(),
                shape = RoundedCornerShape(18.dp),
                colors = CardDefaults.cardColors(containerColor = theme.mainPanel_color)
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
                    for (resource in state.resources){
                        GenerateResource(resource)
                        Spacer(Modifier.height(4.dp))
                    }

                    Button(onClick = {}, modifier = Modifier.fillMaxWidth().padding(top=20.dp)) { Text("Zakończ", style = themeManager.getTitleFont()) }

                    }

                }
        }

        MenuCreature(
            heightMin = 0.290f,
            heightMax = 0.3f,
            modifier = Modifier.align(Alignment.BottomEnd)
        )
    }
}




















