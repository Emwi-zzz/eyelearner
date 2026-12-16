package amu.wmi.eyelearner.app.task

import amu.wmi.eyelearner.app.repository.resource.ResourceRepository
import amu.wmi.eyelearner.app.repository.story.StoryRepository
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

import amu.wmi.eyelearner.app.user.domain.repository.UserRepository


data class TaskScreenState(
    val answers:Map<Int,String> = emptyMap(),
    val errorMessage: String? = null,
    val isAnswerSaved:Boolean = false,
)

class TaskViewModel(
    val storyRepository: StoryRepository,
    val userRepository: UserRepository,
    val resourceRepository: ResourceRepository
) : ViewModel() {
    private val _state = MutableStateFlow(TaskScreenState())
    val state = _state.asStateFlow()


//    fun loadTask(storyId: String, taskId: String) {
//        viewModelScope.launch {
//            _state.update {
//                it.copy(
//                    errorMessage = null,
//                    answers = emptyMap(),
//                    isAnswerSaved=false
//                )
//
//            }
//
//            _state.update {
//                it.copy()
//            }
//        }
//    }
//
//    fun updateAnswer(resourceIndex: Int, answer: String) {
//        _state.update {
//            it.copy(
//                answers = it.answers + (resourceIndex to answer),
//                isAnswerSaved = false
//            )
//        }
//    }
//
//    fun saveAnswer() {
//        _state.update{
//            it.copy(isAnswerSaved = true)
//        }
//    }
}



