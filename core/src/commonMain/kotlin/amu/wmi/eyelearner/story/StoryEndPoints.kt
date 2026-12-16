package amu.wmi.eyelearner.story


object StoryEndpoints {
    const val BASE = "/stories/all"
    const val ALL = BASE
    const val BY_ID = "$BASE/{storyId}"
    const val BY_USER = "/stories/{userId}"
}