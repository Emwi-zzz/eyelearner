package amu.wmi.eyelearner.story


object ResourceEndpoints {
    private const val BASE = "/resources"

    const val ALL = BASE
    const val BY_IDS = "$BASE/ids/{ids}"
    const val BY_OWNER = "$BASE/owner/{ownerId}"
}