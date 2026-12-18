package amu.wmi.eyelearner.app.story.data.remote

import amu.wmi.eyelearner.story.ResourceEndpoints
import amu.wmi.eyelearner.story.dto.GetResourcesResponse
import amu.wmi.eyelearner.story.dto.GetStoriesResponse
import amu.wmi.eyelearner.story.dto.GetStoryResponse
import amu.wmi.eyelearner.story.dto.ResourceDto
import amu.wmi.eyelearner.story.dto.StoryDto
import io.ktor.client.HttpClient
import io.ktor.client.call.body
import io.ktor.client.request.get
import io.ktor.http.HttpStatusCode
import io.ktor.http.encodeURLPathPart
import io.ktor.http.isSuccess



interface ResourceRemoteDataSource {
    suspend fun getResources(resourcesIds : List<String>): List<ResourceDto>
    suspend fun getResources(ownerIds : String): List<ResourceDto>
}

class ResourceRemoteDataSourceImpl(
    private val httpClient: HttpClient,
) : ResourceRemoteDataSource {


    override suspend fun getResources(resourcesIds: List<String>): List<ResourceDto> {
        val idsSegment = resourcesIds.joinToString(",") { it.encodeURLPathPart() }
        return httpClient.get(ResourceEndpoints.BY_IDS.replace("{ids}", idsSegment)) {}
            .resourcesBody()
    }

    override suspend fun getResources(ownerId: String): List<ResourceDto> =
        httpClient.get(ResourceEndpoints.BY_OWNER.replace("{ownerId}", ownerId)) {}
            .resourcesBody()


    private suspend fun io.ktor.client.statement.HttpResponse.resourcesBody(): List<ResourceDto> {
        ensureSuccess()
        return body<GetResourcesResponse.Success>().resources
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


class ResourceRequestException(message: String) : Exception(message)
class ResourceUnauthorizedException : Exception("Session expired")