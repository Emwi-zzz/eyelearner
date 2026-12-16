package amu.wmi.eyelearner.user.presentation

import amu.wmi.eyelearner.auth.domain.token.repository.TokenStorage
import amu.wmi.eyelearner.auth.infrastructure.token.InMemoryTokenStorage
import amu.wmi.eyelearner.user.UserEndpoints
import amu.wmi.eyelearner.user.domain.model.User
import amu.wmi.eyelearner.user.domain.repository.UserRepository
import amu.wmi.eyelearner.user.dto.UpdateUserRequest
import amu.wmi.eyelearner.user.infrastructure.persistence.InMemoryUserRepository
import kotlinx.coroutines.runBlocking
import org.junit.jupiter.api.BeforeEach
import org.junit.jupiter.api.Test
import org.springframework.beans.factory.annotation.Autowired
import org.springframework.boot.test.context.SpringBootTest
import org.springframework.http.HttpHeaders
import org.springframework.http.MediaType
import org.springframework.test.web.reactive.server.WebTestClient
import java.time.Duration

@SpringBootTest(webEnvironment = SpringBootTest.WebEnvironment.RANDOM_PORT)
class UserControllerIntegrationTest {
    @Autowired
    private lateinit var webTestClient: WebTestClient

    @Autowired
    private lateinit var userRepository: UserRepository

    @Autowired
    private lateinit var tokenStorage: TokenStorage

    @BeforeEach
    fun setUp() {
        (userRepository as InMemoryUserRepository).clear()
        (tokenStorage as InMemoryTokenStorage).clear()
        runBlocking {
            userRepository.save(User("user-1", "usos-1", "Jan", "Kowalski"))
            userRepository.save(User("user-2", "usos-2", "Anna", "Nowak"))
            tokenStorage.storeAccessToken("user-token", "user-1", Duration.ofMinutes(15))
        }
    }

    @Test
    fun `GET me returns profile belonging to bearer token`() {
        webTestClient.get()
            .uri(UserEndpoints.ME)
            .header(HttpHeaders.AUTHORIZATION, "Bearer user-token")
            .exchange()
            .expectStatus().isOk
            .expectBody()
            .jsonPath("$.user.id").isEqualTo("user-1")
            .jsonPath("$.user.name").isEqualTo("Jan Kowalski")
            .jsonPath("$.user.avatarUrl").doesNotExist()
    }

    @Test
    fun `PUT me persists profile in memory`() {
        webTestClient.put()
            .uri(UserEndpoints.ME)
            .header(HttpHeaders.AUTHORIZATION, "Bearer user-token")
            .contentType(MediaType.APPLICATION_JSON)
            .bodyValue(UpdateUserRequest("New name", "https://example.com/avatar.png"))
            .exchange()
            .expectStatus().isOk
            .expectBody()
            .jsonPath("$.user.name").isEqualTo("New name")
            .jsonPath("$.user.avatarUrl").isEqualTo("https://example.com/avatar.png")

        val user = runBlocking { userRepository.findById("user-1") }
        org.junit.jupiter.api.Assertions.assertEquals("New name", user?.displayName)
        org.junit.jupiter.api.Assertions.assertEquals("Anna Nowak", runBlocking { userRepository.findById("user-2") }?.displayName)
    }

    @Test
    fun `profile endpoints reject missing and invalid credentials`() {
        webTestClient.get().uri(UserEndpoints.ME).exchange().expectStatus().isUnauthorized
        webTestClient.get()
            .uri(UserEndpoints.ME)
            .header(HttpHeaders.AUTHORIZATION, "Bearer unknown")
            .exchange()
            .expectStatus().isUnauthorized
    }

    @Test
    fun `PUT me rejects invalid input`() {
        webTestClient.put()
            .uri(UserEndpoints.ME)
            .header(HttpHeaders.AUTHORIZATION, "Bearer user-token")
            .contentType(MediaType.APPLICATION_JSON)
            .bodyValue(UpdateUserRequest("", "not a URL"))
            .exchange()
            .expectStatus().isBadRequest
            .expectBody()
            .jsonPath("$.message").isEqualTo("Name must not be blank")
    }
}
