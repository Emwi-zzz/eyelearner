package amu.wmi.eyelearner.app.auth.presentation.profile

import amu.wmi.eyelearner.app.user.domain.model.User
import amu.wmi.eyelearner.app.user.domain.usecase.ObserveCurrentUserUseCase
import amu.wmi.eyelearner.app.user.domain.usecase.UpdateCurrentUserUseCase
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

data class ProfileScreenState(
    val isEditing: Boolean = false,
    val editedName: String = "",
    val editedAvatarUrl: String = "",
    val isSaving: Boolean = false,
    val errorMessage: String? = null,
    val user: User = User(),
)

sealed interface ProfileIntent {
    data object StartEditing : ProfileIntent
    data object CancelEditing : ProfileIntent
    data class UpdateName(val name: String) : ProfileIntent
    data class UpdateAvatar(val url: String) : ProfileIntent
    data object SaveProfile : ProfileIntent
}

class ProfileViewModel(
    observeCurrentUserUseCase: ObserveCurrentUserUseCase,
    private val updateCurrentUserUseCase: UpdateCurrentUserUseCase,
) : ViewModel() {
    private val _state = MutableStateFlow(ProfileScreenState())
    val state = _state.asStateFlow()

    init {
        viewModelScope.launch {
            observeCurrentUserUseCase().collect { user ->
                _state.update { current ->
                    current.copy(
                        user = user ?: User(),
                        editedName = if (current.isEditing) current.editedName else user?.name.orEmpty(),
                        editedAvatarUrl = if (current.isEditing) current.editedAvatarUrl else user?.avatarUrl.orEmpty(),
                    )
                }
            }
        }
    }

    fun handleIntent(intent: ProfileIntent) {
        when (intent) {
            ProfileIntent.StartEditing -> _state.update {
                it.copy(
                    isEditing = true,
                    editedName = it.user.name,
                    editedAvatarUrl = it.user.avatarUrl.orEmpty(),
                    errorMessage = null,
                )
            }
            ProfileIntent.CancelEditing -> _state.update {
                it.copy(
                    isEditing = false,
                    editedName = it.user.name,
                    editedAvatarUrl = it.user.avatarUrl.orEmpty(),
                    errorMessage = null,
                )
            }
            is ProfileIntent.UpdateName -> _state.update { it.copy(editedName = intent.name) }
            is ProfileIntent.UpdateAvatar -> _state.update { it.copy(editedAvatarUrl = intent.url) }
            ProfileIntent.SaveProfile -> viewModelScope.launch { saveProfile() }
        }
    }

    private suspend fun saveProfile() {
        if (_state.value.isSaving) return
        _state.update { it.copy(isSaving = true, errorMessage = null) }
        val current = _state.value
        updateCurrentUserUseCase(
            name = current.editedName,
            avatarUrl = current.editedAvatarUrl.trim().ifEmpty { null },
        ).onSuccess { user ->
            _state.update {
                it.copy(
                    user = user,
                    editedName = user.name,
                    editedAvatarUrl = user.avatarUrl.orEmpty(),
                    isSaving = false,
                    isEditing = false,
                )
            }
        }.onFailure { error ->
            _state.update {
                it.copy(isSaving = false, errorMessage = error.message ?: "Nie udało się zapisać profilu.")
            }
        }
    }
}
