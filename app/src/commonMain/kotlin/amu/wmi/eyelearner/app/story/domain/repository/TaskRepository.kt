package amu.wmi.eyelearner.app.story.domain.repository

import amu.wmi.eyelearner.app.story.domain.model.Resource
import amu.wmi.eyelearner.app.story.domain.model.Task


interface TaskRepository {

    suspend fun getTask(taskId : String): Task

}