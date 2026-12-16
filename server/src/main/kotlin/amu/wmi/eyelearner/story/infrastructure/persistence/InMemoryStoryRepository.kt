package amu.wmi.eyelearner.story.infrastructure.persistence

import amu.wmi.eyelearner.common.RgbColor
import amu.wmi.eyelearner.story.domain.model.Resource
import amu.wmi.eyelearner.story.domain.model.Story
import amu.wmi.eyelearner.story.domain.repository.ResourceRepository
import amu.wmi.eyelearner.story.domain.repository.StoryRepository
import org.springframework.stereotype.Repository
import kotlin.collections.set

import java.util.concurrent.ConcurrentHashMap



@Repository
class InMemoryStoryRepository(
    initialStories: List<Story> = defaultStories()
) : StoryRepository {

    private val storyById = ConcurrentHashMap<String, Story>()

    init {
        initialStories.forEach { storyById[it.id] = it }
    }


//    Story repository
    override suspend fun findById(id: String): Story? =
        storyById[id]

    override suspend fun save(story: Story): Story {
        storyById[story.id] = story
        return story
    }

    override suspend fun deleteById(id: String): Boolean =
        storyById.remove(id) != null

    override suspend fun all(): List<Story> =
        storyById.values.toList()

    fun clear() = storyById.clear()



    companion object {
        fun defaultStories(): List<Story> = listOf(
            Story(
                "1",
                "Zbieranie grzybów 2026/2027",
                "In memory repository of server",
                "2026/2027",
                RgbColor(82, 210, 126).toStorableString(),      // #52D27E
            ),
            Story(
                "2",
                "Pokonywanie Saurona 3001/3021",
                "Gandalf Szary",
                "3001/3021",
                RgbColor(217, 54, 104).toStorableString(),      // #D93668
            ),
            Story(
                "3",
                "Przedmiot do uwalniania studentów 1993/2027",
                "Mateusz Uwalski",
                "1993/2027",
                RgbColor(57, 181, 210).toStorableString(),      // #39B5D2
            ),
            Story(
                "4",
                "Algebra psychiczna 2026/2027",
                "Małgorzata Kowalewska",
                "2026/2027",
                RgbColor(57, 181, 210).toStorableString(),      // #39B5D2
            ),
            Story(
                "5",
                "Podstawy przetrwania na uczelni",
                "Jan Kowalski",
                "2026/2027",
                RgbColor(229, 233, 77).toStorableString(),      // #E5E94D
            ),
            Story(
                "6",
                "Wprowadzenie do magii praktycznej",
                "Merlin Ambroży",
                "2026/2027",
                RgbColor(155, 120, 216).toStorableString(),     // #9B78D8
            )
        )
    }
}