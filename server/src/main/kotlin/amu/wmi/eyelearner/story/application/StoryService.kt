package amu.wmi.eyelearner.story.application

import amu.wmi.eyelearner.story.contract.StoryContract
import amu.wmi.eyelearner.story.dto.GetStoriesResponse
import amu.wmi.eyelearner.story.dto.GetStoryResponse
import amu.wmi.eyelearner.story.application.usecase.GetStoryByIdUseCase
import amu.wmi.eyelearner.story.application.usecase.GetUserStoriesUseCase
import amu.wmi.eyelearner.story.application.usecase.GetAllStoriesUseCase
import org.springframework.stereotype.Service

//@Service
//class StoryService {
//    private val getStoryByIdUseCase: GetStoryByIdUseCase,
//    private val getUserStoriesUseCase: GetUserStoriesUseCase,
//    private val getAllStoriesUseCase: GetAllStoriesUseCase
//
//    ) : StoryContract {
//
//        suspend fun getAllStories(): GetStoriesResponse
//            = getAllStoriesUseCase.execute()
//
//        suspend fun getUserStories(userId : String): GetStoriesResponse
//            =  getUserStoriesUseCase.execute(userId)
//
//        suspend fun getStory(storyID: String): GetStoryResponse
//            = getStoryByIdUseCase.execute(storyID)
//    }
//
//

    @Service
    class StoryService(
        private val getStoryByIdUseCase: GetStoryByIdUseCase,
        private val getUserStoriesUseCase: GetUserStoriesUseCase,
        private val getAllStoriesUseCase: GetAllStoriesUseCase
    ) : StoryContract {

        override suspend fun getAllStories(): GetStoriesResponse =
            getAllStoriesUseCase.execute()

        override suspend fun getUserStories(userId: String): GetStoriesResponse =
            getUserStoriesUseCase.execute(userId)

        override suspend fun getStory(storyID: String): GetStoryResponse =
            getStoryByIdUseCase.execute(storyID)
    }