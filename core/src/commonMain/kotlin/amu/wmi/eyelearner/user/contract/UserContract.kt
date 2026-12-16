package amu.wmi.eyelearner.user.contract

import amu.wmi.eyelearner.user.dto.UpdateUserRequest
import amu.wmi.eyelearner.user.dto.UserProfileResponse

interface UserContract {
    suspend fun getCurrentUser(accessToken: String): UserProfileResponse

    suspend fun updateCurrentUser(
        accessToken: String,
        request: UpdateUserRequest,
    ): UserProfileResponse
}
