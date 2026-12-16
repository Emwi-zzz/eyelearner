package amu.wmi.eyelearner.app.user.data.remote

import amu.wmi.eyelearner.user.UserEndpoints
import amu.wmi.eyelearner.user.dto.UpdateUserRequest
import io.ktor.client.HttpClient
import io.ktor.client.engine.mock.MockEngine
import io.ktor.client.engine.mock.MockRequestHandleScope
import io.ktor.client.engine.mock.respond
import io.ktor.client.plugins.contentnegotiation.ContentNegotiation
import io.ktor.client.plugins.defaultRequest
import io.ktor.client.request.HttpRequestData
import io.ktor.client.request.HttpResponseData
import io.ktor.http.ContentType
import io.ktor.http.HttpHeaders
import io.ktor.http.HttpMethod
import io.ktor.http.HttpStatusCode
import io.ktor.http.contentType
import io.ktor.http.headersOf
import io.ktor.serialization.kotlinx.json.json
import kotlinx.coroutines.test.runTest
import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertFailsWith

class UserRemoteDataSourceImplTest {
    @Test
    fun `sends bearer token and deserializes current profile`() = runTest {
        lateinit var authorization: String
        lateinit var path: String
        val remote = UserRemoteDataSourceImpl(client { request ->
            authorization = request.headers[HttpHeaders.Authorization]!!
            path = request.url.encodedPath
            respond(
                """{"user":{"id":"user-1","name":"Student","avatarUrl":null}}""",
                headers = headersOf(HttpHeaders.ContentType, ContentType.Application.Json.toString()),
            )
        })

        val response = remote.getCurrentUser("secret-token")

        assertEquals("Bearer secret-token", authorization)
        assertEquals(UserEndpoints.ME, path)
        assertEquals("Student", response.name)
    }

    @Test
    fun `sends profile update and exposes validation error`() = runTest {
        var method: HttpMethod? = null
        val remote = UserRemoteDataSourceImpl(client { request ->
            method = request.method
            respond(
                """{"message":"Name must not be blank"}""",
                status = HttpStatusCode.BadRequest,
                headers = headersOf(HttpHeaders.ContentType, ContentType.Application.Json.toString()),
            )
        })

        val error = assertFailsWith<UserRequestException> {
            remote.updateCurrentUser("token", UpdateUserRequest(""))
        }
        assertEquals(HttpMethod.Put, method)
        assertEquals("Name must not be blank", error.message)
    }

    private fun client(handler: suspend MockRequestHandleScope.(HttpRequestData) -> HttpResponseData) =
        HttpClient(MockEngine(handler)) {
            install(ContentNegotiation) { json() }
            defaultRequest { contentType(ContentType.Application.Json) }
        }
}
