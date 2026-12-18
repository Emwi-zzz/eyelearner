package amu.wmi.eyelearner.story


object StoryEndpoints {
    private const val BASE = "/stories"

    const val ALL = BASE
    const val BY_ID = "$BASE/{storyId}"
    const val BY_USER = "$BASE/user/{userId}"
}