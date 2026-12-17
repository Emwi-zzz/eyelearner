package amu.wmi.eyelearner.story.application


import amu.wmi.eyelearner.story.application.usecase.GetResourcesByIdsUseCase
import amu.wmi.eyelearner.story.application.usecase.GetResourcesByOwnerIdUseCase
import amu.wmi.eyelearner.story.application.usecase.GetTaskByIdUseCase
import amu.wmi.eyelearner.story.contract.ResourceContract
import amu.wmi.eyelearner.story.contract.TaskContract
import amu.wmi.eyelearner.story.dto.GetResourcesResponse
import amu.wmi.eyelearner.story.dto.GetTaskResponse
import org.springframework.beans.factory.annotation.Autowired
import org.springframework.stereotype.Service

@Service
class TaskService(
    private val getTaskByIdUseCase: GetTaskByIdUseCase
) : TaskContract {

    override suspend fun getTaskById(taskId: String): GetTaskResponse
        = getTaskByIdUseCase.execute(taskId)

}