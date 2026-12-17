package amu.wmi.eyelearner.story.application.usecase

import amu.wmi.eyelearner.story.domain.model.StoryDb
import amu.wmi.eyelearner.story.domain.model.TaskDb
import amu.wmi.eyelearner.story.domain.repository.StoryRepository
import amu.wmi.eyelearner.story.domain.repository.TaskRepository
import amu.wmi.eyelearner.story.dto.GetTaskResponse
import amu.wmi.eyelearner.story.dto.StoryDto
import amu.wmi.eyelearner.story.dto.TaskDto
import org.springframework.stereotype.Component

@Component
class GetTaskByIdUseCase(private val taskRepository: TaskRepository) {
    suspend fun execute(taskID: String): GetTaskResponse {
        val task = taskRepository.findById(taskID)
        if(task ==  null)
            return GetTaskResponse.Failure("Story with this ID does not exist")

        return GetTaskResponse.Success(task.toDto())
    }
}

internal fun TaskDb.toDto() = TaskDto(
    id = id,
    name = name
)
