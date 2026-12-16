package amu.wmi.eyelearner.user.application.usecase

import amu.wmi.eyelearner.auth.domain.token.service.TokenVerifier
import amu.wmi.eyelearner.user.domain.repository.UserRepository
import amu.wmi.eyelearner.user.dto.UpdateUserRequest
import amu.wmi.eyelearner.user.dto.UserProfileResponse
import org.springframework.stereotype.Component
import java.net.URI
import java.time.Instant

@Component
class UpdateCurrentUserUseCase(
    private val tokenVerifier: TokenVerifier,
    private val userRepository: UserRepository,
) {
    suspend fun execute(accessToken: String, request: UpdateUserRequest): UserProfileResponse {
        val userId = tokenVerifier.verifyAccessToken(accessToken)?.userId
            ?: return UserProfileResponse.Unauthorized
        val user = userRepository.findById(userId) ?: return UserProfileResponse.NotFound
        val name = request.name.trim()
        if (name.isEmpty()) {
            return UserProfileResponse.InvalidProfile("Name must not be blank")
        }
        if (name.length > 100) {
            return UserProfileResponse.InvalidProfile("Name must not exceed 100 characters")
        }
        val avatarUrl = request.avatarUrl?.trim()?.takeIf { it.isNotEmpty() }
        if (avatarUrl != null && !avatarUrl.isHttpUrl()) {
            return UserProfileResponse.InvalidProfile("Avatar URL must use HTTP or HTTPS")
        }
        if (avatarUrl != null && avatarUrl.length > 2048) {
            return UserProfileResponse.InvalidProfile("Avatar URL must not exceed 2048 characters")
        }

        val updated = userRepository.save(
            user.copy(
                displayName = name,
                avatarUrl = avatarUrl,
                updatedAt = Instant.now(),
            )
        )
        return UserProfileResponse.Success(updated.toResponse())
    }

    private fun String.isHttpUrl(): Boolean = runCatching {
        val uri = URI(this)
        (uri.scheme == "http" || uri.scheme == "https") && !uri.host.isNullOrBlank()
    }.getOrDefault(false)
}
