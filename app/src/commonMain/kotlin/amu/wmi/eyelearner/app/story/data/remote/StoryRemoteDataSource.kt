package amu.wmi.eyelearner.app.story.data.remote


//interface StoryRemoteDataSource {
//    suspend fun getStories(): ApiResponse<List<StoryDto>>
//    suspend fun getStory(id: String): ApiResponse<StoryDto>
//    suspend fun createStory(story: StoryDto): ApiResponse<StoryDto>
//    suspend fun updateStory(id: String, story: StoryDto): ApiResponse<StoryDto>
//    suspend fun deleteStory(id: String): ApiResponse<Unit>
//}
//
//
//class StoryRemoteDataSourceImpl(
//    private val httpClient: HttpClient
//) : StoryRemoteDataSource {
//
//    override suspend fun getStories(): ApiResponse<List<StoryDto>> {
//        return safeApiCall {
//            val response = httpClient.get(StoryEndpoints.GET_ALL)
//            response.body()
//        }
//    }
//
//    override suspend fun getStory(id: String): ApiResponse<StoryDto> {
//        return safeApiCall {
//            val response = httpClient.get(StoryEndpoints.GET_BY_ID.replace("{id}", id))
//            response.body()
//        }
//    }
//
//    override suspend fun createStory(story: StoryDto): ApiResponse<StoryDto> {
//        return safeApiCall {
//            val response = httpClient.post(StoryEndpoints.CREATE) {
//                setBody(story)
//            }
//            response.body()
//        }
//    }
//
//    override suspend fun updateStory(id: String, story: StoryDto): ApiResponse<StoryDto> {
//        return safeApiCall {
//            val response = httpClient.put(StoryEndpoints.UPDATE.replace("{id}", id)) {
//                setBody(story)
//            }
//            response.body()
//        }
//    }
//
//    override suspend fun deleteStory(id: String): ApiResponse<Unit> {
//        return safeApiCall {
//            val response = httpClient.delete(StoryEndpoints.DELETE.replace("{id}", id))
//            // Usually a 204 No Content, so we don't parse the body
//            if (response.status.isSuccess()) Unit else throw Exception("Failed to delete (${response.status.value})")
//        }
//    }
//}