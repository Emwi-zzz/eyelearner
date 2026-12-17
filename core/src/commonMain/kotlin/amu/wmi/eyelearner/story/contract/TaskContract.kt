package amu.wmi.eyelearner.story.contract

import amu.wmi.eyelearner.story.dto.GetTaskResponse

interface TaskContract {
    suspend fun getTaskById(taskId : String) : GetTaskResponse

}