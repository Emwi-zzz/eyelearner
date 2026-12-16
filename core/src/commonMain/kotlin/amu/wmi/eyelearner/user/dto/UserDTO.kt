package amu.wmi.eyelearner.user.dto

import amu.wmi.eyelearner.common.contract.ContractError
import kotlinx.serialization.Serializable

@Serializable
data class UserResponse(
    val id: String,
    val name: String,
    val avatarUrl: String? = null,
)

@Serializable
data class UpdateUserRequest(
    val name: String,
    val avatarUrl: String? = null,
)

@Serializable
sealed interface UserProfileResponse {
    @Serializable
    data class Success(val user: UserResponse) : UserProfileResponse

    @Serializable
    data object Unauthorized : UserProfileResponse, ContractError.Unauthorized {
        override val message: String = "Invalid or expired access token"
    }

    @Serializable
    data object NotFound : UserProfileResponse, ContractError.NotFound {
        override val message: String = "User profile not found"
    }

    @Serializable
    data class InvalidProfile(
        override val message: String,
    ) : UserProfileResponse, ContractError.BadRequest
}
