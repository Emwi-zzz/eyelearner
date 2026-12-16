package amu.wmi.eyelearner.app.auth.presentation

import amu.wmi.eyelearner.app.auth.domain.entities.Session
import amu.wmi.eyelearner.app.auth.domain.usecase.FinalizeLoginUseCase
import amu.wmi.eyelearner.app.auth.domain.usecase.ObserveSessionUseCase
import amu.wmi.eyelearner.app.auth.domain.usecase.RestoreSessionUseCase
import amu.wmi.eyelearner.app.core.platform.clearAuthCallbackParams
import amu.wmi.eyelearner.app.core.platform.getAuthCallbackParams
import amu.wmi.eyelearner.auth.dto.AuthSessionResponse
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

data class AppAuthState(
    val isRestoring: Boolean = true,
    val session: Session? = null,
    val errorMessage: String? = null,
)

class AppAuthViewModel(
    private val restoreSessionUseCase: RestoreSessionUseCase,
    private val observeSessionUseCase: ObserveSessionUseCase,
    private val finalizeLoginUseCase: FinalizeLoginUseCase,
) : ViewModel() {
    private val _state = MutableStateFlow(AppAuthState())
    val state = _state.asStateFlow()

    init {
        viewModelScope.launch {
            observeSessionUseCase().collect { session ->
                _state.update { it.copy(session = session) }
            }
        }
        viewModelScope.launch {
            val (oauthToken, oauthVerifier) = getAuthCallbackParams()
            if (!oauthToken.isNullOrBlank() && !oauthVerifier.isNullOrBlank()) {
                finalizeLogin(oauthToken, oauthVerifier)
            } else {
                val session = restoreSessionUseCase().getOrNull()
                _state.update { it.copy(isRestoring = false, session = session) }
            }
        }
    }

    private suspend fun finalizeLogin(oauthToken: String, oauthVerifier: String) {
        when (val response = finalizeLoginUseCase(oauthToken, oauthVerifier)) {
            is AuthSessionResponse.Success -> {
                clearAuthCallbackParams()
                _state.update { it.copy(isRestoring = false, errorMessage = null) }
            }
            is AuthSessionResponse.InvalidOrExpiredToken -> {
                _state.update {
                    it.copy(isRestoring = false, session = null, errorMessage = "Invalid or expired token")
                }
            }
            is AuthSessionResponse.Error -> {
                _state.update {
                    it.copy(isRestoring = false, session = null, errorMessage = response.message)
                }
            }
        }
    }
}
