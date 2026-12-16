package amu.wmi.eyelearner.user.application

import amu.wmi.eyelearner.user.application.usecase.GetCurrentUserUseCase
import amu.wmi.eyelearner.user.application.usecase.UpdateCurrentUserUseCase
import amu.wmi.eyelearner.user.contract.UserContract
import amu.wmi.eyelearner.user.dto.UpdateUserRequest
import amu.wmi.eyelearner.user.dto.UserProfileResponse
import org.springframework.stereotype.Service

@Service
class UserService(
    private val getCurrentUserUseCase: GetCurrentUserUseCase,
    private val updateCurrentUserUseCase: UpdateCurrentUserUseCase,
) : UserContract {
    override suspend fun getCurrentUser(accessToken: String): UserProfileResponse =
        getCurrentUserUseCase.execute(accessToken)

    override suspend fun updateCurrentUser(
        accessToken: String,
        request: UpdateUserRequest,
    ): UserProfileResponse = updateCurrentUserUseCase.execute(accessToken, request)
}
