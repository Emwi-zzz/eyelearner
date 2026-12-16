package amu.wmi.eyelearner.user.application.usecase

import amu.wmi.eyelearner.auth.infrastructure.token.InMemoryTokenStorage
import amu.wmi.eyelearner.auth.infrastructure.token.TokenVerifierImpl
import amu.wmi.eyelearner.user.domain.model.User
import amu.wmi.eyelearner.user.dto.UpdateUserRequest
import amu.wmi.eyelearner.user.dto.UserProfileResponse
import amu.wmi.eyelearner.user.infrastructure.persistence.InMemoryUserRepository
import kotlinx.coroutines.test.runTest
import java.time.Duration
import kotlin.test.BeforeTest
import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertIs
import kotlin.test.assertNull

class UserUseCasesTest {
    private val tokenStorage = InMemoryTokenStorage()
    private val userRepository = InMemoryUserRepository()
    private val tokenVerifier = TokenVerifierImpl(tokenStorage)
    private val getCurrentUser = GetCurrentUserUseCase(tokenVerifier, userRepository)
    private val updateCurrentUser = UpdateCurrentUserUseCase(tokenVerifier, userRepository)

    @BeforeTest
    fun setUp() = runTest {
        userRepository.save(User("user-1", "usos-1", "Jan", "Kowalski"))
        tokenStorage.storeAccessToken("valid-token", "user-1", Duration.ofMinutes(15))
    }

    @Test
    fun `gets user identified by access token`() = runTest {
        val response = getCurrentUser.execute("valid-token")

        val success = assertIs<UserProfileResponse.Success>(response)
        assertEquals("user-1", success.user.id)
        assertEquals("Jan Kowalski", success.user.name)
        assertNull(success.user.avatarUrl)
    }

    @Test
    fun `rejects invalid access token`() = runTest {
        assertEquals(UserProfileResponse.Unauthorized, getCurrentUser.execute("invalid-token"))
        assertEquals(
            UserProfileResponse.Unauthorized,
            updateCurrentUser.execute("invalid-token", UpdateUserRequest("New name")),
        )
    }

    @Test
    fun `updates name and avatar without replacing USOS identity`() = runTest {
        val response = updateCurrentUser.execute(
            "valid-token",
            UpdateUserRequest("  Student  ", " https://example.com/avatar.png "),
        )

        val success = assertIs<UserProfileResponse.Success>(response)
        assertEquals("Student", success.user.name)
        assertEquals("https://example.com/avatar.png", success.user.avatarUrl)
        val saved = userRepository.findById("user-1")!!
        assertEquals("usos-1", saved.usosId)
        assertEquals("Jan", saved.firstName)
        assertEquals("Kowalski", saved.lastName)
    }

    @Test
    fun `blank avatar removes existing picture`() = runTest {
        updateCurrentUser.execute("valid-token", UpdateUserRequest("Student", "https://example.com/a.png"))

        val response = updateCurrentUser.execute("valid-token", UpdateUserRequest("Student", " "))

        assertNull(assertIs<UserProfileResponse.Success>(response).user.avatarUrl)
    }

    @Test
    fun `rejects blank name and invalid avatar url`() = runTest {
        assertIs<UserProfileResponse.InvalidProfile>(
            updateCurrentUser.execute("valid-token", UpdateUserRequest(" ", null)),
        )
        assertIs<UserProfileResponse.InvalidProfile>(
            updateCurrentUser.execute("valid-token", UpdateUserRequest("Student", "javascript:alert(1)")),
        )
        assertEquals("Jan Kowalski", userRepository.findById("user-1")?.displayName)
    }
}
