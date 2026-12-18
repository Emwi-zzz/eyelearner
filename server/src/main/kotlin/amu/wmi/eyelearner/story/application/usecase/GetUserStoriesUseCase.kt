package amu.wmi.eyelearner.story.application.usecase

import amu.wmi.eyelearner.story.dto.GetStoriesResponse
import amu.wmi.eyelearner.story.domain.repository.StoryRepository
import amu.wmi.eyelearner.user.domain.model.User
import amu.wmi.eyelearner.user.dto.UserDto
import org.springframework.stereotype.Component


@Component
class GetUserStoriesUseCase(
    private val storyRepository: StoryRepository,
) {
    suspend fun execute(userID: String): GetStoriesResponse {
        return GetStoriesResponse.NotImplemented(listOf())
    }
}

internal fun User.toResponse() = UserDto(
    id = id,
    name = displayName,
    avatarUrl = avatarUrl,
)
