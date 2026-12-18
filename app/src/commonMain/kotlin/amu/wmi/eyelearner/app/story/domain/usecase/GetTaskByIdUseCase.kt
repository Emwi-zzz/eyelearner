package amu.wmi.eyelearner.app.story.domain.usecase

import amu.wmi.eyelearner.app.story.domain.model.Story
import amu.wmi.eyelearner.app.story.domain.model.Task
import amu.wmi.eyelearner.app.story.domain.repository.TaskRepository


class GetTaskByIdUseCase(private val taskRepository: TaskRepository) {
    suspend operator fun invoke(taskId: String): Result<Task?> =
        Result.success(taskRepository.getTask(taskId))
}