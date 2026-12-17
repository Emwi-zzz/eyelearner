package amu.wmi.eyelearner.story.infrastructure.persistence

import amu.wmi.eyelearner.common.RgbColor
import amu.wmi.eyelearner.common.getUUID
import amu.wmi.eyelearner.story.domain.model.StoryDb
import amu.wmi.eyelearner.story.domain.repository.StoryRepository
import org.springframework.stereotype.Repository
import kotlin.collections.set

import java.util.concurrent.ConcurrentHashMap


//#region seed data
val zg_Id : String = getUUID()
val ap_Id : String = getUUID()
val wdmp_Id : String = getUUID()


private val _initialStories = listOf(
    StoryDb(
        id = zg_Id,
        name = "Zbieranie grzybów 2026/2027",
        authors = "In memory repository of server",
        semester = "2026/2027",
        color = RgbColor(82, 210, 126).toStorableString(),      // #52D27E
    ),
    StoryDb(
        id = ap_Id,
        name = "Algebra psychiczna 2026/2027",
        authors = "Małgorzata Kowalewska",
        semester = "2026/2027",
        color = RgbColor(57, 181, 210).toStorableString(),      // #39B5D2
    ),
    StoryDb(
        id = wdmp_Id,
        name = "Wprowadzenie do magii praktycznej",
        authors = "Merlin Ambroży",
        semester = "2026/2027",
        color = RgbColor(155, 120, 216).toStorableString(),     // #9B78D8
    )
)

//#endregion


@Repository
class InMemoryStoryRepository(initialStories: List<StoryDb> = _initialStories) : StoryRepository {


    private val storyById = ConcurrentHashMap<String, StoryDb>()

    init { initialStories.forEach { storyById[it.id] = it } }


//    Story repository
    override suspend fun findById(id: String): StoryDb? =
        storyById[id]

    override suspend fun save(story: StoryDb): StoryDb {
        storyById[story.id] = story
        return story
    }

    override suspend fun deleteById(id: String): Boolean =
        storyById.remove(id) != null

    override suspend fun all(): List<StoryDb> =
        storyById.values.toList()

    fun clear() = storyById.clear()

}





