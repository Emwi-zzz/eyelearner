package amu.wmi.eyelearner.user.application.usecase

import amu.wmi.eyelearner.auth.domain.token.service.TokenVerifier
import amu.wmi.eyelearner.user.domain.model.User
import amu.wmi.eyelearner.user.domain.repository.UserRepository
import amu.wmi.eyelearner.user.dto.UserProfileResponse
import amu.wmi.eyelearner.user.dto.UserResponse
import org.springframework.stereotype.Component

@Component
class GetCurrentUserUseCase(
    private val tokenVerifier: TokenVerifier,
    private val userRepository: UserRepository,
) {
    suspend fun execute(accessToken: String): UserProfileResponse {
        val userId = tokenVerifier.verifyAccessToken(accessToken)?.userId
            ?: return UserProfileResponse.Unauthorized
        val user = userRepository.findById(userId) ?: return UserProfileResponse.NotFound
        return UserProfileResponse.Success(user.toResponse())
    }
}

internal fun User.toResponse() = UserResponse(
    id = id,
    name = displayName,
    avatarUrl = avatarUrl,
)
