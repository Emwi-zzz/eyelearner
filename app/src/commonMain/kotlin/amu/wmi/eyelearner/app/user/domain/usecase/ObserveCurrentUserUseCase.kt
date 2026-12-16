package amu.wmi.eyelearner.app.user.domain.usecase

import amu.wmi.eyelearner.app.user.domain.model.User
import amu.wmi.eyelearner.app.user.domain.repository.UserRepository
import kotlinx.coroutines.flow.Flow

class ObserveCurrentUserUseCase(private val userRepository: UserRepository) {
    operator fun invoke(): Flow<User?> = userRepository.observeCurrentUser()
}
