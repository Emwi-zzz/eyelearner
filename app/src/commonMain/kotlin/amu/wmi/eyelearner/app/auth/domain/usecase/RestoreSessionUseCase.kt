package amu.wmi.eyelearner.app.auth.domain.usecase

import amu.wmi.eyelearner.app.auth.domain.entities.Session
import amu.wmi.eyelearner.app.auth.domain.repository.SessionRepository
import amu.wmi.eyelearner.auth.dto.AuthSessionResponse

class RestoreSessionUseCase(private val sessionRepository: SessionRepository) {
    suspend operator fun invoke(): Result<Session?> = runCatching {
        val session = sessionRepository.getSession() ?: return@runCatching null
        when (sessionRepository.refreshSession()) {
            is AuthSessionResponse.Success -> sessionRepository.getSession()
            else -> {
                sessionRepository.clearSession()
                null
            }
        }
    }.onFailure {
        runCatching { sessionRepository.clearSession() }
    }
}
