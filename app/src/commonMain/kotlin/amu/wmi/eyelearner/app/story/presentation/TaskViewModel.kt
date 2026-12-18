package amu.wmi.eyelearner.app.story.presentation

import amu.wmi.eyelearner.app.story.domain.model.Task
import amu.wmi.eyelearner.app.story.domain.repository.ResourceRepository
import amu.wmi.eyelearner.app.story.domain.repository.StoryRepository
import amu.wmi.eyelearner.app.story.domain.repository.TaskRepository
import androidx.lifecycle.ViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow

import amu.wmi.eyelearner.app.user.domain.repository.UserRepository
import amu.wmi.eyelearner.common.Resource
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch


data class TaskScreenState(
    val isLoading: Boolean = false,
    val errorMessage: String? = null,


    val task: Task? = null,
    val resources : List<Resource> = listOf()
)

class TaskViewModel(
    val taskRepository: TaskRepository,
    val resourceRepository: ResourceRepository
) : ViewModel() {

    private val _state = MutableStateFlow(TaskScreenState())
    val state = _state.asStateFlow()


    fun loadTask(taskId:String){
        viewModelScope.launch {
            _state.update {
                it.copy(isLoading = true, task = null, errorMessage = null)
            }

            val task = taskRepository.getTask(taskId)
            val resources = resourceRepository.getResources(taskId)

            _state.update {
                it.copy(
                    isLoading = false,
                    task= task,
                    resources = resources,
                    errorMessage = if (task == null) "Nie znaleziono tej historii." else null
                )
            }

        }
    }


}



