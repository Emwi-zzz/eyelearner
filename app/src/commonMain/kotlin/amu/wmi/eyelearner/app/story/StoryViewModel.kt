package amu.wmi.eyelearner.app.story

import amu.wmi.eyelearner.app.repository.resource.Resource
import amu.wmi.eyelearner.app.repository.resource.ResourceRepository
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import amu.wmi.eyelearner.app.repository.story.StoryRepository
import amu.wmi.eyelearner.app.repository.story.Story
import amu.wmi.eyelearner.app.user.domain.repository.UserRepository
import androidx.lifecycle.ViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch



data class StoryScreenState(
    val isLoading: Boolean = false,
    val story: Story? = null,
    val errorMessage: String? = null,

)

class StoryViewModel(
    val storyRepository : StoryRepository,
    val userRepository: UserRepository,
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

            _state.update {
                it.copy(
                    isLoading = false,
                    story= story,
                    errorMessage = if (story == null) "Nie znaleziono tej historii." else null
                )
            }
        }
    }


}





