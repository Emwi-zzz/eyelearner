package amu.wmi.eyelearner.app.presentation.navigable

import amu.wmi.eyelearner.app.auth.domain.entities.Session
import amu.wmi.eyelearner.app.auth.domain.usecase.LogoutUseCase
import amu.wmi.eyelearner.app.auth.domain.usecase.ObserveSessionUseCase
import amu.wmi.eyelearner.app.user.domain.model.User
import amu.wmi.eyelearner.app.user.domain.usecase.ObserveCurrentUserUseCase
import amu.wmi.eyelearner.app.user.domain.usecase.RefreshCurrentUserUseCase
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

data class NavigableScreenState(
    val session: Session? = null,
    val isLoading: Boolean = false,
    val isLoggedOut: Boolean = false,
    val user: User = User(),
)

sealed interface NavigableIntent {
    data object Logout : NavigableIntent
}

class NavigableViewModel(
    private val observeSessionUseCase: ObserveSessionUseCase,
    private val logoutUseCase: LogoutUseCase,
    observeCurrentUserUseCase: ObserveCurrentUserUseCase,
    refreshCurrentUserUseCase: RefreshCurrentUserUseCase,
) : ViewModel() {
    private val _state = MutableStateFlow(NavigableScreenState())
    val state = _state.asStateFlow()

    init {
        viewModelScope.launch {
            observeSessionUseCase().collect { session ->
                _state.update {
                    it.copy(session = session, isLoggedOut = session == null)
                }
            }
        }
        viewModelScope.launch {
            observeCurrentUserUseCase().collect { user ->
                _state.update { it.copy(user = user ?: User()) }
            }
        }
        viewModelScope.launch { refreshCurrentUserUseCase() }
    }

    fun handleIntent(intent: NavigableIntent) {
        when (intent) {
            NavigableIntent.Logout -> viewModelScope.launch { logout() }
        }
    }

    private suspend fun logout() {
        _state.update { it.copy(isLoading = true) }
        try {
            logoutUseCase()
        } finally {
            _state.update { it.copy(isLoading = false, isLoggedOut = true) }
        }
    }
}
