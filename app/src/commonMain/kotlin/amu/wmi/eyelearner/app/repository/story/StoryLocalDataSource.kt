package amu.wmi.eyelearner.app.repository.story

import amu.wmi.eyelearner.app.repository.resource.Resource
import amu.wmi.eyelearner.app.repository.resource.ResourceType
import amu.wmi.eyelearner.app.repository.resource.Task
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import androidx.compose.ui.graphics.Color

interface StoryLocalDataSource {
    val storiesFlow : Flow<MutableList<Story>>
    suspend fun getStory(storyID : String): Story?
    suspend fun getStories(): MutableList<Story>

    suspend fun addStories(stories : MutableList<Story>){
        for (story in stories)
            addStory(story)
    }
    suspend fun addStory(story: Story)

    suspend fun clearStories()
}

class StoryLocalDataSourceImpl : StoryLocalDataSource {
    //private val _stories = MutableStateFlow<MutableList<Story>>(mutableListOf())
    private val _stories =MutableStateFlow(mutableListOf(Story(
        id="1",
        name= "Zbieranie grzybów",
        authors = "Tomasz Grzybialski",
        semester = "2026/2027",
        color = Color(0xFF52D27E),
        tasks = mutableListOf(
            Task(
                id = "task-1",
                name = "Temat 1",
                resources = listOf(
                    Resource(ResourceType.TITLE, "Zbieranie grzybów"),
                    Resource(
                        ResourceType.TEXT, " Świeże grzyby zawierają 90% wody, a po wysuszeniu zawierają 15% wody.\n" +
                                "\n" +
                                "Ile świeżych grzybów trzeba zebrać, aby otrzymać 0,5 kg suszonych grzybów? "
                    ),
                    Resource(ResourceType.INPUT_FIELD, "Wpisz odpowiedź")
                )

            ),
            Task(
                id = "task-2",
                name = "Temat 2",
                resources = listOf(
                    Resource(ResourceType.TITLE, "Rozpoznawanie gatunków"),
                    Resource(
                        ResourceType.TEXT,
                        "Mikoryza określa formę interakcji grzyba z korzeniami rośliny. Wyróżniamy ektomikoryzę, w której strzępki grzyba otaczają korzenie rośliny oraz mikoryzę arbuskularną (AM), w przypadku której strzępki grzyba wnikają do komórek korzeni. Arbuskularne grzyby mikoryzowe (AMF) stanowią kluczowe organizmy pełniące liczne role w ekosystemie. Zewnętrzna sieć strzępek grzybów przenika do skał i gleb otaczających korzenie roślin zwiększając 100 a nawet 1000-krotnie powierzchnię wchłaniania korzeni. Kilkakrotnie wykazano, że AMF może zwiększać tolerancję roślin na suszę i zasolenie. Wiadomo również, że AMF łagodzą stres roślin związany z metalami ciężkimi w podłożu.  Tereny zdegradowane przez przemysł, np. poprzez wydobycie węgla i rud metali często są trudne do zrekultywowania. Wiąże się to m.in. z brakiem warstwy gleby na hałdach odpadów wydobywczych, zmienionymi stosunkami wodnymi, zasoleniem i skażeniem metalami ciężkimi.\n"
                                + "\n" + "Określ rodzaj zależności między grzybem a rośliną występujący w mikoryzie. Odpowiedź uzasadnij podając po jednym przykładzie korzyści lub strat dla obu stron interakcji."
                    ),
                    Resource(ResourceType.INPUT_FIELD, "Twoja odpowiedź")
                )
            )


        )
    )
    ))
    override val storiesFlow: Flow<MutableList<Story>> = _stories.asStateFlow()

    override suspend fun getStories(): MutableList<Story> =
        _stories.value

    override suspend fun getStory(storyID : String): Story? {
        for (story in _stories.value)
            if (story.id == storyID)
                return story;

        return null
    }

    override suspend fun addStory(story: Story){
        _stories.value.add(story)
    }

    override suspend fun clearStories() =
        _stories.value.clear()


}

