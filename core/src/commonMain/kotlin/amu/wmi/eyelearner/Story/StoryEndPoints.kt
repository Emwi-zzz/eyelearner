package amu.wmi.eyelearner.Story


object StoryEndpoints {
    const val BASE = "/api/stories"
    const val GET_ALL = BASE
    const val GET_BY_ID = "$BASE/{id}"
    const val CREATE = BASE
    const val UPDATE = "$BASE/{id}"
    const val DELETE = "$BASE/{id}"
}