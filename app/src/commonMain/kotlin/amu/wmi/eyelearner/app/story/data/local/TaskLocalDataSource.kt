package amu.wmi.eyelearner.app.story.data.local

import amu.wmi.eyelearner.app.story.domain.model.Resource
import amu.wmi.eyelearner.app.story.domain.model.Task
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow

interface TaskLocalDataSource {

    val tasksFlow: Flow<List<Task>>

    suspend fun getTask(taskId: String): Task?

}

class TaskLocalDataSourceImpl : TaskLocalDataSource {

    private val _tasks = MutableStateFlow<MutableList<Task>>(mutableListOf())

    override val tasksFlow: Flow<List<Task>> = _tasks.asStateFlow()

    override suspend fun getTask(taskId: String): Task?
        = _tasks.value.find { it.id == taskId }

}



