package amu.wmi.eyelearner.story.domain.repository

import amu.wmi.eyelearner.story.domain.model.TaskDb

interface TaskRepository {
    suspend fun findById(id: String): TaskDb?
    suspend fun save(task: TaskDb): TaskDb
    suspend fun deleteById(id: String): Boolean
}