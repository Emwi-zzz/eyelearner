package amu.wmi.eyelearner.app.auth.presentation.profile

import amu.wmi.eyelearner.app.auth.domain.entities.Session
import amu.wmi.eyelearner.app.auth.domain.usecase.LogoutUseCase
import amu.wmi.eyelearner.app.auth.domain.usecase.ObserveSessionUseCase
import amu.wmi.eyelearner.app.auth.domain.repository.SessionRepository
import amu.wmi.eyelearner.app.core.platform.loadProfileUsername
import amu.wmi.eyelearner.app.core.platform.saveProfileUsername
import amu.wmi.eyelearner.app.core.platform.loadProfileAvatarUrl
import amu.wmi.eyelearner.app.core.platform.saveProfileAvatarUrl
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
    val editedUsername: String = "Użytkownik",
    val editedAvatarUri: String? = null,   // was Uri?
    val isSaving: Boolean = false,
    val username: String = "Użytkownik",
    val saveError: String? = null,

    val avatarUrl: String? = null,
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
    private val sessionRepository: SessionRepository

) : ViewModel() {
    private val _state = MutableStateFlow(ProfileScreenState())
    val state = _state.asStateFlow()

    init {
        viewModelScope.launch {
            val storedUsername = loadProfileUsername()?.takeIf { it.isNotBlank() }

            observeSessionUseCase().collect { session -> val username = storedUsername ?: session?.username?.takeIf { it.isNotBlank() } ?: "Użytkownik"
                _state.update {  currentState ->currentState.copy(
                    session=session,
                    isLoggedOut = if (session != null) false else currentState.isLoggedOut,
                    username=username,
                    editedUsername = if (currentState.isEditing) {
                        currentState.editedUsername
                    } else {
                        username
                    })
            }
        }
        }
        val storedAvatarUrl = loadProfileAvatarUrl()?.takeIf { it.isNotBlank() }
        _state.update {
            it.copy(
                avatarUrl = storedAvatarUrl,
                editedAvatarUri = storedAvatarUrl
            )
        }
    }
    fun handleIntent(intent: ProfileIntent) {
        when (intent) {
            is ProfileIntent.Logout -> viewModelScope.launch { logout() }

            is ProfileIntent.UpdateUsername -> {
                _state.update { it.copy(editedUsername = intent.name) }
            }
            is ProfileIntent.UpdateAvatar -> {
                _state.update { it.copy(editedAvatarUri = intent.uri) }
            }
            is ProfileIntent.SaveProfile -> {
                viewModelScope.launch {
                    _state.update { it.copy(isSaving = true) }
                    try {
                        // 1. If avatar is local URI, upload to cloud first and get URL
                        // 2. Save username and avatar URL to Repository/DataStore
                        // 3. Update state and exit edit mode
                        val current = _state.value
                        val username = current.editedUsername.trim()
                        if (username.isBlank()) {
                            _state.update {
                                it.copy(isSaving = false, saveError = "Nazwa nie może być pusta")
                            }
                            return@launch
                        }
                        val avatarUrl = current.editedAvatarUri?.trim().orEmpty()

                        if (avatarUrl.isNotEmpty() &&
                            !avatarUrl.startsWith("https://", ignoreCase = true) &&
                            !avatarUrl.startsWith("http://", ignoreCase = true)
                        ) {
                            _state.update {
                                it.copy(isSaving = false, saveError = "Link musi zaczynać się od http:// lub https://")
                            }
                            return@launch
                        }

                        saveProfileUsername(username)
                        saveProfileAvatarUrl(avatarUrl)
                        val updatedSession = current.session?.copy(username = username)

                        if (updatedSession != null) {

                            sessionRepository.saveSession(updatedSession)
                        }


                        _state.update {
                            it.copy(
                                session = updatedSession ?: it.session,
                                username = username,
                                editedUsername = username,
                                isSaving = false,
                                isEditing = false,
                                saveError = null,
                                avatarUrl = avatarUrl.ifBlank { null },
                                editedAvatarUri = avatarUrl.ifBlank { null },
                            )
                        }
                    } catch (e: Exception) {
                        _state.update {
                            it.copy(
                                isSaving = false,
                                saveError = e.message ?: "Nie udało się zapisać profilu"
                            )
                        }
                    }
                }
            }

            is ProfileIntent.StartEditing -> {
                _state.update { it.copy(
                    isEditing = true,
                    editedAvatarUri = it.avatarUrl)

                }

            }
            is ProfileIntent.CancelEditing -> {
                _state.update {
                    it.copy(
                        isEditing = false,
                        editedUsername = it.username,
                        editedAvatarUri = it.avatarUrl
                    )
                }
            }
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