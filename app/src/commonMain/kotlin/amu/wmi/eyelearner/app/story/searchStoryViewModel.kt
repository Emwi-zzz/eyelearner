package amu.wmi.eyelearner.app.story

import amu.wmi.eyelearner.app.navigation.RgbColor
import amu.wmi.eyelearner.app.repository.story.Story
import amu.wmi.eyelearner.app.repository.story.StoryRepository
import androidx.compose.ui.graphics.Color
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch


data class SearchStoriesScreenState(
    val stories: MutableList<Story> = mutableListOf<Story>()
)

sealed interface SearchStoriesIntent {
    data object Logout : SearchStoriesIntent
}

class SearchStoriesViewModel(
    private val storyRepository: StoryRepository
) : ViewModel() {
    private val _state = MutableStateFlow(SearchStoriesScreenState())
    val state = _state.asStateFlow()

    init {
        // Stories
        viewModelScope.launch {
            var stories = storyRepository.getStories()          // suspend or not, depending on your repo
            if (stories.isEmpty()) {
                stories = mutableListOf(
                    Story(
                        "1",
                        "Zbieranie grzybów 2026/2027",
                        "Tomasz Grzybialski",
                        "2026/2027",
                        RgbColor(82, 210, 126),      // #52D27E
                    ),
                    Story(
                        "2",
                        "Pokonywanie Saurona 3001/3021",
                        "Gandalf Szary",
                        "3001/3021",
                        RgbColor(217, 54, 104),      // #D93668
                    ),
                    Story(
                        "3",
                        "Przedmiot do uwalniania studentów 1993/2027",
                        "Mateusz Uwalski",
                        "1993/2027",
                        RgbColor(57, 181, 210),      // #39B5D2
                    ),
                    Story(
                        "4",
                        "Algebra psychiczna 2026/2027",
                        "Małgorzata Kowalewska",
                        "2026/2027",
                        RgbColor(57, 181, 210),      // #39B5D2
                    ),
                    Story(
                        "5",
                        "Podstawy przetrwania na uczelni",
                        "Jan Kowalski",
                        "2026/2027",
                        RgbColor(229, 233, 77),      // #E5E94D
                    ),
                    Story(
                        "6",
                        "Wprowadzenie do magii praktycznej",
                        "Merlin Ambroży",
                        "2026/2027",
                        RgbColor(155, 120, 216),     // #9B78D8
                    )
                )
            }
            _state.update {
                it.copy(
                    stories = stories,
                )
            }
        }
    }

    fun handleIntent(intent: SearchStoriesIntent) {}
}