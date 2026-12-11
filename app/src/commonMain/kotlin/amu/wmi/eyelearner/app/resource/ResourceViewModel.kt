package amu.wmi.eyelearner.app.resource


import amu.wmi.eyelearner.app.repository.resource.Resource
import amu.wmi.eyelearner.app.repository.resource.ResourceRepository
import amu.wmi.eyelearner.app.repository.story.StoryRepository
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

import amu.wmi.eyelearner.app.repository.user.UserRepository

data class ResourceScreenState(
    val resources: List<Resource> = emptyList(),
    val userInput:Map<Int,String> = emptyMap(),
    val errorMessage: String? = null,
)

class ResourceViewModel(
    private val storyRepository: StoryRepository,
    private val userRepository: UserRepository,
    private val resourceRepository: ResourceRepository

) : ViewModel() {

    private val _state = MutableStateFlow(ResourceScreenState())
    val state = _state.asStateFlow()

    fun loadTask(storyId: String, taskId: String) {
        viewModelScope.launch {
            _state.update {
                val resources = resourceRepository.getResources();

                it.copy(
                    resources = resources,
                    userInput = emptyMap(),
                    errorMessage = null,
                )
            }
        }
    }

    fun updateUserInput(resourceIndex: Int, answer: String) {
        _state.update {
            it.copy(userInput = it.userInput + (resourceIndex to answer))
        }
    }

}

