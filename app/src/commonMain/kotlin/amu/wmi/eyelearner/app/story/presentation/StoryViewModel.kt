package amu.wmi.eyelearner.app.story.presentation

import amu.wmi.eyelearner.app.story.domain.model.Resource
import amu.wmi.eyelearner.app.story.domain.repository.ResourceRepository
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import amu.wmi.eyelearner.app.story.domain.repository.StoryRepository
import amu.wmi.eyelearner.app.story.domain.model.Story
import amu.wmi.eyelearner.app.user.domain.repository.UserRepository
import androidx.lifecycle.ViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow


data class StoryScreenState(
    val isLoading: Boolean = false,
    val errorMessage: String? = null,

    val story: Story? = null,
    val resources: List<Resource> = listOf(),
)

class StoryViewModel(
    val storyRepository : StoryRepository,
    val resourceRepository: ResourceRepository
) :ViewModel() {

    private val _state = MutableStateFlow(StoryScreenState())
    val state = _state.asStateFlow()


    fun loadStory(storyId:String){
        viewModelScope.launch {
            _state.update {
                it.copy(isLoading = true, story = null, errorMessage = null)
            }

            val story = storyRepository.getStory(storyId)
            val resources = resourceRepository.getResources(storyId)

            _state.update {
                it.copy(
                    isLoading = false,
                    story= story,
                    resources = resources,
                    errorMessage = if (story == null) "Nie znaleziono tej historii." else null
                )
            }


        }
    }


}





