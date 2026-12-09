package amu.wmi.eyelearner.app.stories

import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import amu.wmi.eyelearner.app.repository.story.StoryRepository
import amu.wmi.eyelearner.app.repository.story.Story
import amu.wmi.eyelearner.app.repository.story.Task
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import amu.wmi.eyelearner.app.repository.user.User
import amu.wmi.eyelearner.app.repository.user.UserRepository



data class StoryDetailsScreenState(
    val isLoading: Boolean = false,
    val story: Story? = null,
    val errorMessage: String? = null,
    val user:User = User()

)

class StoryDetailsViewModel(val storyRepository : StoryRepository,private val userRepository: UserRepository) :ViewModel()
{

    private val _state = MutableStateFlow(StoryDetailsScreenState())
    val state = _state.asStateFlow()

    init {
        viewModelScope.launch {
            val user = userRepository.getUser("1")
            _state.update {it.copy(user=user?: User())}
        }
    }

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
