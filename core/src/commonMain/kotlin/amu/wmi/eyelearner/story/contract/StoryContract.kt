package amu.wmi.eyelearner.story.contract

import amu.wmi.eyelearner.story.dto.GetStoriesResponse
import amu.wmi.eyelearner.story.dto.GetStoryResponse

interface StoryContract {
    suspend fun getAllStories(): GetStoriesResponse

    suspend fun getUserStories(userID : String): GetStoriesResponse

    suspend fun getStory(storyID: String, ): GetStoryResponse

}


