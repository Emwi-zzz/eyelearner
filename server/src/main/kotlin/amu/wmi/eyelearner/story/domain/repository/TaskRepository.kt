package amu.wmi.eyelearner.story.domain.repository

import amu.wmi.eyelearner.story.domain.model.Story
import amu.wmi.eyelearner.story.domain.model.Task

interface TaskRepository {
    suspend fun findById(id: String): Task?
    suspend fun save(task: Task): Task
    suspend fun deleteById(id: String): Boolean
}