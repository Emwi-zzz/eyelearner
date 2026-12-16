package amu.wmi.eyelearner.story.infrastructure.persistence

import amu.wmi.eyelearner.story.domain.model.Task
import amu.wmi.eyelearner.story.domain.repository.TaskRepository
import java.util.concurrent.ConcurrentHashMap

class InMemoryTaskRepository : TaskRepository {
    private val taskById = ConcurrentHashMap<String, Task>()

    override suspend fun findById(id: String): Task? =
        taskById[id]

    override suspend fun save(task: Task): Task {
        taskById[task.id] = task
        return task
    }

    override suspend fun deleteById(id: String): Boolean =
        taskById.remove(id) != null

    fun clear() = taskById.clear()
}
