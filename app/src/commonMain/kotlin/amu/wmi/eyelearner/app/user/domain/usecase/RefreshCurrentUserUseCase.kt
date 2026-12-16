package amu.wmi.eyelearner.app.user.domain.usecase

import amu.wmi.eyelearner.app.user.domain.model.User
import amu.wmi.eyelearner.app.user.domain.repository.UserRepository

class RefreshCurrentUserUseCase(private val userRepository: UserRepository) {
    suspend operator fun invoke(): Result<User> = userRepository.refreshCurrentUser()
}
