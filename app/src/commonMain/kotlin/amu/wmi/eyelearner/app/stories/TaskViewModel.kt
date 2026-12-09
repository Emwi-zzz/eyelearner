package amu.wmi.eyelearner.app.stories

import amu.wmi.eyelearner.app.repository.story.StoryRepository
import amu.wmi.eyelearner.app.repository.story.Task
import amu.wmi.eyelearner.app.repository.user.User
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

import amu.wmi.eyelearner.app.repository.user.UserRepository

data class TaskScreenState(
    val isLoading : Boolean = false,
    val task: Task? = null,
    val answers:Map<Int,String> = emptyMap(),
    val errorMessage: String? = null,
    val isAnswerSaved:Boolean = false,
    val user:User = User()
)

class TaskViewModel(
    private val storyRepository: StoryRepository, private val userRepository: UserRepository
) : ViewModel() {
    private val _state = MutableStateFlow(TaskScreenState())
    val state = _state.asStateFlow()

    init {
        viewModelScope.launch {
            val user = userRepository.getUser("1")
            _state.update {it.copy(user=user?: User())}
        }
    }

    fun loadTask(storyId: String, taskId: String) {
        viewModelScope.launch {
            _state.update {
                it.copy(isLoading = true, task = null, errorMessage = null, answers = emptyMap(),isAnswerSaved=false)
            }
            val task = storyRepository.getTask(storyId, taskId)

            _state.update {
                it.copy(
                    isLoading = false,
                    task = task,
                    errorMessage = if (task == null) "Nie znaleziono tego zadania." else null
                )
            }
        }
    }

    fun updateAnswer(resourceIndex: Int, answer: String) {
        _state.update {
            it.copy(
                answers = it.answers + (resourceIndex to answer),
                isAnswerSaved = false
            )
        }
    }

    fun saveAnswer() {
        _state.update{
            it.copy(isAnswerSaved = true)
        }
    }
}



