package amu.wmi.eyelearner.app.story.data.remote

import amu.wmi.eyelearner.story.StoryEndpoints
import amu.wmi.eyelearner.story.dto.GetStoriesResponse
import amu.wmi.eyelearner.story.dto.GetStoryResponse
import amu.wmi.eyelearner.story.dto.StoryDto
import amu.wmi.eyelearner.user.UserEndpoints
import amu.wmi.eyelearner.user.dto.UpdateUserRequest
import amu.wmi.eyelearner.user.dto.UserDto
import amu.wmi.eyelearner.user.dto.UserProfileResponse
import io.ktor.client.HttpClient
import io.ktor.client.call.body
import io.ktor.client.request.get
import io.ktor.client.request.header
import io.ktor.client.request.put
import io.ktor.client.request.setBody
import io.ktor.http.HttpHeaders
import io.ktor.http.HttpStatusCode
import io.ktor.http.isSuccess


interface StoryRemoteDataSource {
    suspend fun getStoryById(storyId: String): StoryDto
    suspend fun getStories(): List<StoryDto>
    suspend fun getUserStories(userId : String): List<StoryDto>
}

class StoryRemoteDataSourceImpl(
    private val httpClient: HttpClient,
) : StoryRemoteDataSource {

    override suspend fun getStoryById(storyId: String): StoryDto =
        httpClient.get(StoryEndpoints.BY_ID.replace("{storyId}", storyId)) {
        }.storyBody()

    override suspend fun getStories(): List<StoryDto> =
        httpClient.get(StoryEndpoints.ALL) {}.storiesBody()

    override suspend fun getUserStories(userId: String): List<StoryDto> =
        httpClient.get(StoryEndpoints.BY_USER.replace("{userId}", userId)) {}.storiesBody()



    private suspend fun io.ktor.client.statement.HttpResponse.storyBody(): StoryDto {
        ensureSuccess()
        return body<GetStoryResponse.Success>().story
    }

    private suspend fun io.ktor.client.statement.HttpResponse.storiesBody(): List<StoryDto> {
        ensureSuccess()
        return body<GetStoriesResponse.Success>().stories
    }

    private suspend fun io.ktor.client.statement.HttpResponse.ensureSuccess() {
        if (!status.isSuccess()) {
            if (status == HttpStatusCode.Unauthorized) throw StoryUnauthorizedException()
            val message = runCatching { body<GetStoryResponse.Error>().message }
                .getOrDefault("Story request failed (${status.value})")
            throw StoryRequestException(message)
        }
    }
}


class StoryRequestException(message: String) : Exception(message)
class StoryUnauthorizedException : Exception("Session expired")