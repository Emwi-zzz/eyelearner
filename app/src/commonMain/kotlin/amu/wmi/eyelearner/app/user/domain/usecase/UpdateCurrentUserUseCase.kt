package amu.wmi.eyelearner.app.user.domain.usecase

import amu.wmi.eyelearner.app.user.domain.model.User
import amu.wmi.eyelearner.app.user.domain.repository.UserRepository

class UpdateCurrentUserUseCase(private val userRepository: UserRepository) {
    suspend operator fun invoke(name: String, avatarUrl: String?): Result<User> =
        userRepository.updateCurrentUser(name, avatarUrl)
}
