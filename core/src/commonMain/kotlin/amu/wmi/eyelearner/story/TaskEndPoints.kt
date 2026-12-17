package amu.wmi.eyelearner.story


object TaskEndpoints {
    private const val BASE = "/tasks"

    const val ALL = BASE
    const val BY_ID = "$BASE/{taskId}"
}