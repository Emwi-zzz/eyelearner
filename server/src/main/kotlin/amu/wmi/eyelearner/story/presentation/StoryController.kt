package amu.wmi.eyelearner.story.presentation

import amu.wmi.eyelearner.story.StoryEndpoints
import amu.wmi.eyelearner.story.contract.StoryContract
import amu.wmi.eyelearner.story.dto.GetStoriesResponse
import amu.wmi.eyelearner.story.dto.GetStoryResponse
import org.springframework.beans.factory.annotation.Qualifier
import org.springframework.web.bind.annotation.GetMapping
import org.springframework.web.bind.annotation.PathVariable
import org.springframework.web.bind.annotation.RestController


@RestController
class StoryController(
    @Qualifier("storyService")
    private val service: StoryContract,
) : StoryContract {

    @GetMapping(StoryEndpoints.ALL)
    override suspend fun getAllStories(): GetStoriesResponse =
        service.getAllStories()

    @GetMapping(StoryEndpoints.BY_USER)
    override suspend fun getUserStories(
        @PathVariable userId: String,
    ): GetStoriesResponse =
        service.getUserStories(userId)

    @GetMapping(StoryEndpoints.BY_ID)
    override suspend fun getStory(
        @PathVariable storyId: String,
    ): GetStoryResponse =
        service.getStory(storyId)
}
