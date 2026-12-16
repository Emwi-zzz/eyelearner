package amu.wmi.eyelearner.app.task


import amu.wmi.eyelearner.app.navigation.GenerateResources
import amu.wmi.eyelearner.app.navigation.RgbColor
import amu.wmi.eyelearner.app.repository.resource.getResources
import amu.wmi.eyelearner.app.repository.resource.Resourcable
import amu.wmi.eyelearner.app.repository.resource.Resource
import amu.wmi.eyelearner.app.repository.resource.Resource.ButtonType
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
import androidx.compose.material3.Surface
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
//            Resource.Box(height = 50f, color = RgbColor(Color.Blue)),
            Resource.Title(text = "Zadanie", textSize = 28f, textColor = ThemeColor.MAIN_TEXT),
            Resource.Text(text = "Celem zadania jest zaprojektowanie i zaimplementowanie aplikacji webowej służącej do rezerwacji sal konferencyjnych w budynku uczelni. System ma obsługiwać trzy role użytkowników: Studenta, Pracownika oraz Administratora. Każda rola posiada odrębny zestaw uprawnień i widoków. Aplikacja musi zapewniać spójny mechanizm uwierzytelniania, walidacji danych oraz raportowania.\n" +
                    "\n" +
                    "Projekt powinien zostać zrealizowany z wykorzystaniem nowoczesnego stosu technologicznego (np. Kotlin + Ktor/Spring Boot + PostgreSQL, frontend w React/Vue lub Compose Multiplatform). Wymagane jest zastosowanie architektury warstwowej (controller → service → repository) oraz pokrycie kluczowej logiki testami jednostkowymi.",
                textColor = ThemeColor.TEXT, textSize = 15f),
            Resource.Spacer(20f),
            Resource.InputField(""),
            Resource.Resources(),

            Resource.Button(ButtonType.SAVE_CHANGES ,"Prześlij odpowiedź", buttonColor = ThemeColor.CREATURE_BODY),
    //      Button zakończ
        )
    )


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








