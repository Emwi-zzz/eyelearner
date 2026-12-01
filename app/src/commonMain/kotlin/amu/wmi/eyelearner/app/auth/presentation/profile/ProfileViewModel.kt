package amu.wmi.eyelearner.app.auth.presentation.profile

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


data class ProfileScreenState(
    val session: Session? = null,
    val isLoading: Boolean = false,
    val isLoggedOut: Boolean = false,

    val isEditing: Boolean = false,
    val editedUsername: String = "User",
    val editedAvatarUri: String? = null,   // was Uri?
    val isSaving: Boolean = false,

    val user: User = User()
)

sealed interface ProfileIntent {
    data object Logout : ProfileIntent

    data object StartEditing : ProfileIntent
    data object CancelEditing : ProfileIntent
    data class UpdateUsername(val name: String) : ProfileIntent
    data class UpdateAvatar(val uri: String) : ProfileIntent   // was Uri
    data object SaveProfile : ProfileIntent
}

class ProfileViewModel(
    private val observeSessionUseCase: ObserveSessionUseCase,
    private val logoutUseCase: LogoutUseCase,
    private val userRepository: UserRepository
) : ViewModel() {
    val defaultUserId = "1"

    private val _state = MutableStateFlow(ProfileScreenState())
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
                    editedUsername = user.userName ?: "none",
                    editedAvatarUri = user.avatarUri ?: ""
                )
            }
        }

    }

    fun handleIntent(intent: ProfileIntent) {
        when (intent) {
            is ProfileIntent.Logout -> viewModelScope.launch { logout() }

            is ProfileIntent.StartEditing -> {
                _state.update {
                    it.copy(
                        isEditing = true,
                        editedUsername = it.user.userName,
                        editedAvatarUri = it.user.avatarUri
                    )
                }
            }

            is ProfileIntent.CancelEditing -> {
                _state.update {
                    it.copy(
                        isEditing = false,
                        editedUsername = it.user.userName,
                        editedAvatarUri = it.user.avatarUri
                    )
                }
            }

            is ProfileIntent.UpdateUsername ->
                _state.update { it.copy(editedUsername = intent.name) }

            is ProfileIntent.UpdateAvatar ->
                _state.update { it.copy(editedAvatarUri = intent.uri) }

            is ProfileIntent.SaveProfile -> viewModelScope.launch { saveProfile() }
        }
    }

    private suspend fun saveProfile() {
        _state.update { it.copy(isSaving = true) }
        try {
            val current = _state.value

            val updatedUser = current.user.copy(
                userName = current.editedUsername,
                avatarUri = current.editedAvatarUri ?: ""
            ) ?: User()

            userRepository.updateUser(updatedUser)

            _state.update {
                it.copy(
                    user = updatedUser,
                    isSaving = false,
                    isEditing = false
                )
            }

        }
        catch (e: Exception) {
            _state.update { it.copy(isSaving = false) }
        }
    }

    private suspend fun logout() {
        _state.update { it.copy(isLoading = true) }
        try {
            logoutUseCase()
        }
        finally {
            _state.update { it.copy(isLoading = false, isLoggedOut = true) }
        }
    }
}
