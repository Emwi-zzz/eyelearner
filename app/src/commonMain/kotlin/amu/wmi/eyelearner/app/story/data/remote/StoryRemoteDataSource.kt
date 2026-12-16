package amu.wmi.eyelearner.app.story.data.remote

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
    suspend fun getCurrentUser(accessToken: String): UserDto
    suspend fun updateCurrentUser(accessToken: String, request: UpdateUserRequest): UserDto
}

class UserRemoteDataSourceImpl(
    private val httpClient: HttpClient,
) : UserRemoteDataSource {
    override suspend fun getCurrentUser(accessToken: String): UserDto =
        httpClient.get(UserEndpoints.ME) {
            header(HttpHeaders.Authorization, "Bearer $accessToken")
        }.userBody()

    override suspend fun updateCurrentUser(
        accessToken: String,
        request: UpdateUserRequest,
    ): UserDto = httpClient.put(UserEndpoints.ME) {
        header(HttpHeaders.Authorization, "Bearer $accessToken")
        setBody(request)
    }.userBody()

    private suspend fun io.ktor.client.statement.HttpResponse.userBody(): UserDto {
        if (!status.isSuccess()) {
            if (status == HttpStatusCode.Unauthorized) throw UserUnauthorizedException()
            val message = runCatching { body<UserProfileResponse.InvalidProfile>().message }
                .getOrDefault("User request failed (${status.value})")
            throw UserRequestException(message)
        }
        return body<UserProfileResponse.Success>().user
    }
}

class UserRequestException(message: String) : Exception(message)

class UserUnauthorizedException : Exception("Session expired")
