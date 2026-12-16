package amu.wmi.eyelearner.user.presentation

import amu.wmi.eyelearner.common.web.evaluateErrorCode
import amu.wmi.eyelearner.common.web.orThrowIfError
import amu.wmi.eyelearner.user.UserEndpoints
import amu.wmi.eyelearner.user.contract.UserContract
import amu.wmi.eyelearner.user.dto.UpdateUserRequest
import amu.wmi.eyelearner.user.dto.UserProfileResponse
import org.springframework.beans.factory.annotation.Qualifier
import org.springframework.http.HttpHeaders
import org.springframework.web.bind.annotation.GetMapping
import org.springframework.web.bind.annotation.PutMapping
import org.springframework.web.bind.annotation.RequestBody
import org.springframework.web.bind.annotation.RequestHeader
import org.springframework.web.bind.annotation.RestController

@RestController
class UserController(
    @Qualifier("userService") private val service: UserContract,
) : UserContract {
    @GetMapping(UserEndpoints.ME)
    suspend fun get(
        @RequestHeader(HttpHeaders.AUTHORIZATION, required = false) authorization: String?,
    ): UserProfileResponse = service.getCurrentUser(authorization.bearerToken()).orThrowIfError()

    @PutMapping(UserEndpoints.ME)
    suspend fun update(
        @RequestHeader(HttpHeaders.AUTHORIZATION, required = false) authorization: String?,
        @RequestBody request: UpdateUserRequest,
    ): UserProfileResponse = service.updateCurrentUser(authorization.bearerToken(), request).orThrowIfError()

    override suspend fun getCurrentUser(accessToken: String): UserProfileResponse =
        service.getCurrentUser(accessToken)

    override suspend fun updateCurrentUser(
        accessToken: String,
        request: UpdateUserRequest,
    ): UserProfileResponse = service.updateCurrentUser(accessToken, request)

    private fun String?.bearerToken(): String {
        val value = this ?: throw evaluateErrorCode(UserProfileResponse.Unauthorized)
        val token = value.removePrefix("Bearer ").trim()
        if (token == value || token.isEmpty()) {
            throw evaluateErrorCode(UserProfileResponse.Unauthorized)
        }
        return token
    }
}
