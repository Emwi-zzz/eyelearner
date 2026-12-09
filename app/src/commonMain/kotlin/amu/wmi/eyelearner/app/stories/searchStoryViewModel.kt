package amu.wmi.eyelearner.app.stories

import amu.wmi.eyelearner.app.auth.domain.entities.Session
import amu.wmi.eyelearner.app.auth.domain.usecase.LogoutUseCase
import amu.wmi.eyelearner.app.auth.domain.usecase.ObserveSessionUseCase
import amu.wmi.eyelearner.app.repository.story.Story
import amu.wmi.eyelearner.app.repository.story.StoryRepository
import amu.wmi.eyelearner.app.repository.user.User
import amu.wmi.eyelearner.app.repository.user.UserRepository
import androidx.compose.ui.graphics.Color
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch


data class SearchStoriesScreenState(
    val session: Session? = null,
    val isLoading: Boolean = false,
    val isLoggedOut: Boolean = false,
    val user: User = User(),
    val stories: MutableList<Story> = mutableListOf<Story>()
)

sealed interface SearchStoriesIntent {
    data object Logout : SearchStoriesIntent
}

class SearchStoriesViewModel(
    private val observeSessionUseCase: ObserveSessionUseCase,
    private val logoutUseCase: LogoutUseCase,
    private val userRepository: UserRepository,
    private val storyRepository: StoryRepository

) : ViewModel() {
    val defaultUserId = "1"

    private val _state = MutableStateFlow(SearchStoriesScreenState())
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

        // Stories
        viewModelScope.launch {
            var stories = storyRepository.getStories()          // suspend or not, depending on your repo
            if(stories.isEmpty()){
                stories = mutableListOf(
                    Story(
                        "1",
                        "Zbieranie grzybów 2026/2027",
                        "Tomasz Grzybialski",
                        "2026/2027",
                        Color(0xFF52D27E),
                    ),
                    Story(
                        "2",
                        "Pokonywanie Saurona 3001/3021",
                        "Gandalf Szary",
                        "3001/3021",
                        Color(0xFFD93668),
                    ),
                    Story(
                        "3",
                        "Przedmiot do uwalniania studentów 1993/2027",
                        "Mateusz Uwalski",
                        "1993/2027",
                        Color(0xFF39B5D2)),
                    Story(
                        "4",
                        "Algebra psychiczna 2026/2027",
                        "Małgorzata Kowalewska",
                        "2026/2027",
                        Color(0xFF39B5D2)),
                    Story(
                        "5",
                        "Podstawy przetrwania na uczelni",
                        "Jan Kowalski",
                        "2026/2027", Color(0xFFE5E94D)
                    ),
                    Story(
                        "6",
                        "Wprowadzenie do magii praktycznej",
                        "Merlin Ambroży",
                        "2026/2027",
                        Color(0xFF9B78D8),
                    )
                )
            }

            _state.update {
                it.copy(
                    stories = stories,
                )
            }
        }
    }

    fun handleIntent(intent: SearchStoriesIntent) {
        when (intent) {
            is SearchStoriesIntent.Logout -> viewModelScope.launch { logout() }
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