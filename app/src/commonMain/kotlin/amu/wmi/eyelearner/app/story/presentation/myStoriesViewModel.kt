package amu.wmi.eyelearner.app.story.presentation

import amu.wmi.eyelearner.app.presentation.RgbColor
import amu.wmi.eyelearner.app.story.domain.model.Story
import amu.wmi.eyelearner.app.story.domain.repository.StoryRepository
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch


data class MyStoriesScreenState(
    val stories: MutableList<Story> = mutableListOf<Story>()
)

sealed interface MyStoriesIntent {}

class MyStoriesViewModel(
    private val storyRepository: StoryRepository
) : ViewModel() {
    private val _state = MutableStateFlow(MyStoriesScreenState())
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
                        "Story view model",
                        "2026/2027",
                        RgbColor(82, 210, 126),      // #52D27E
                    ),

                )
            }

            _state.update {
                it.copy(
                    stories = stories,
                )
            }
        }
    }

    fun handleIntent(intent: MyStoriesIntent) {}
}