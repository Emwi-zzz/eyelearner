package amu.wmi.eyelearner.app

import amu.wmi.eyelearner.Story.StoryEndpoints
import amu.wmi.eyelearner.Story.dto.StoryDto
import amu.wmi.eyelearner.auth.AuthEndpoints
import amu.wmi.eyelearner.auth.dto.AuthSessionResponse
import amu.wmi.eyelearner.auth.dto.FinalizeLoginRequest
import amu.wmi.eyelearner.auth.dto.InitLoginRequest
import amu.wmi.eyelearner.auth.dto.InitLoginResponse
import amu.wmi.eyelearner.auth.dto.LogoutRequest
import amu.wmi.eyelearner.auth.dto.LogoutResponse
import amu.wmi.eyelearner.auth.dto.RefreshSessionRequest
import io.ktor.client.HttpClient
import io.ktor.client.call.body
import io.ktor.client.request.post
import io.ktor.client.request.setBody
import io.ktor.http.HttpStatusCode
import io.ktor.http.isSuccess


//interface StoryRemoteDataSource {
//    suspend fun getStories(): ApiResponse<List<StoryDto>>
//    suspend fun getStory(id: String): ApiResponse<StoryDto>
//    suspend fun createStory(story: StoryDto): ApiResponse<StoryDto>
//    suspend fun updateStory(id: String, story: StoryDto): ApiResponse<StoryDto>
//    suspend fun deleteStory(id: String): ApiResponse<Unit>
//}
//
//
//class StoryRemoteDataSourceImpl(
//    private val httpClient: HttpClient
//) : StoryRemoteDataSource {
//
//    override suspend fun getStories(): ApiResponse<List<StoryDto>> {
//        return safeApiCall {
//            val response = httpClient.get(StoryEndpoints.GET_ALL)
//            response.body()
//        }
//    }
//
//    override suspend fun getStory(id: String): ApiResponse<StoryDto> {
//        return safeApiCall {
//            val response = httpClient.get(StoryEndpoints.GET_BY_ID.replace("{id}", id))
//            response.body()
//        }
//    }
//
//    override suspend fun createStory(story: StoryDto): ApiResponse<StoryDto> {
//        return safeApiCall {
//            val response = httpClient.post(StoryEndpoints.CREATE) {
//                setBody(story)
//            }
//            response.body()
//        }
//    }
//
//    override suspend fun updateStory(id: String, story: StoryDto): ApiResponse<StoryDto> {
//        return safeApiCall {
//            val response = httpClient.put(StoryEndpoints.UPDATE.replace("{id}", id)) {
//                setBody(story)
//            }
//            response.body()
//        }
//    }
//
//    override suspend fun deleteStory(id: String): ApiResponse<Unit> {
//        return safeApiCall {
//            val response = httpClient.delete(StoryEndpoints.DELETE.replace("{id}", id))
//            // Usually a 204 No Content, so we don't parse the body
//            if (response.status.isSuccess()) Unit else throw Exception("Failed to delete (${response.status.value})")
//        }
//    }
//}