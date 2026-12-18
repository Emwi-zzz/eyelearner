package amu.wmi.eyelearner.app.story.data.remote

import amu.wmi.eyelearner.story.TaskEndpoints
import amu.wmi.eyelearner.story.dto.GetResourcesResponse
import amu.wmi.eyelearner.story.dto.GetStoryResponse
import amu.wmi.eyelearner.story.dto.GetTaskResponse
import amu.wmi.eyelearner.story.dto.ResourceDto
import amu.wmi.eyelearner.story.dto.TaskDto
import io.ktor.client.HttpClient
import io.ktor.client.call.body
import io.ktor.client.request.get
import io.ktor.http.HttpStatusCode
import io.ktor.http.isSuccess


interface TaskRemoteDataSource {
    suspend fun getTask(taskId : String): TaskDto
}

class TaskRemoteDataSourceImpl(
    private val httpClient: HttpClient,
) : TaskRemoteDataSource {


    override suspend fun getTask(taskId : String): TaskDto =
        httpClient.get(TaskEndpoints.BY_ID.replace("{taskId}", taskId)) {}.taskBody()


        private suspend fun io.ktor.client.statement.HttpResponse.taskBody(): TaskDto {
            ensureSuccess()
            return body<GetTaskResponse.Success>().task
        }
            private suspend fun io.ktor.client.statement.HttpResponse.ensureSuccess() {
                if (!status.isSuccess()) {
                    if (status == HttpStatusCode.Unauthorized) throw ResourceUnauthorizedException()
                    val message = runCatching { body<GetStoryResponse.Error>().message }
                        .getOrDefault("Story request failed (${status.value})")
                    throw ResourceRequestException(message)
                }
            }

}


class TaskRequestException(message: String) : Exception(message)
class TaskUnauthorizedException : Exception("Session expired")