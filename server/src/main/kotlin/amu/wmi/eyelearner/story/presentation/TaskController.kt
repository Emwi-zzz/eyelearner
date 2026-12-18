package amu.wmi.eyelearner.story.presentation

import amu.wmi.eyelearner.story.ResourceEndpoints
import amu.wmi.eyelearner.story.TaskEndpoints
import amu.wmi.eyelearner.story.contract.ResourceContract
import amu.wmi.eyelearner.story.contract.TaskContract
import amu.wmi.eyelearner.story.dto.GetResourcesResponse
import amu.wmi.eyelearner.story.dto.GetTaskResponse
import org.springframework.beans.factory.annotation.Qualifier
import org.springframework.web.bind.annotation.GetMapping
import org.springframework.web.bind.annotation.PathVariable
import org.springframework.web.bind.annotation.RestController

@RestController
class TaskController(
    @Qualifier("taskService")
    private val service: TaskContract,
) : TaskContract {

    @GetMapping(TaskEndpoints.BY_ID)
    override suspend fun getTaskById(
        @PathVariable taskId: String,
    ): GetTaskResponse
        = service.getTaskById(taskId)

}
