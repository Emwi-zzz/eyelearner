package amu.wmi.eyelearner.app.home

import amu.wmi.eyelearner.app.auth.domain.entities.Session
import amu.wmi.eyelearner.app.auth.domain.usecase.LogoutUseCase
import amu.wmi.eyelearner.app.auth.domain.usecase.ObserveSessionUseCase
import amu.wmi.eyelearner.app.repository.user.User
import amu.wmi.eyelearner.app.repository.user.UserRepository
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch


data class HomeScreenState(
    val session: Session? = null,
    val isLoading: Boolean = false,
    val isLoggedOut: Boolean = false,
    val user: User = User()
)

sealed interface HomeIntent {
    data object Logout : HomeIntent

}

class HomeViewModel(
    private val observeSessionUseCase: ObserveSessionUseCase,
    private val logoutUseCase: LogoutUseCase,
    private val userRepository: UserRepository

) : ViewModel() {
    val defaultUserId = "1"

    private val _state = MutableStateFlow(HomeScreenState())
    val state = _state.asStateFlow()

    init {
        // Session
        viewModelScope.launch {
            observeSessionUseCase().collect { session ->
                _state.update { it.copy(session = session) }
            }
        }

        // User
        viewModelScope.launch {
            var user = userRepository.getUser(defaultUserId)          // suspend or not, depending on your repo
            if(user == null){
                userRepository.addUser(User(defaultUserId, "szydab", ""))
                user = userRepository.getUser(defaultUserId)
            }
            if(user == null)
                user = User()

            _state.update {
                it.copy(
                    user = user ?: User(),
                )
            }
        }

    }

    fun handleIntent(intent: HomeIntent) {
        when (intent) {
            is HomeIntent.Logout -> viewModelScope.launch { logout() }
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