package amu.wmi.eyelearner.story.infrastructure.persistence

import amu.wmi.eyelearner.story.domain.model.Resource
import amu.wmi.eyelearner.story.domain.model.Story
import amu.wmi.eyelearner.story.domain.repository.ResourceRepository
import amu.wmi.eyelearner.story.domain.repository.StoryRepository
import org.springframework.stereotype.Repository
import kotlin.collections.set

import java.util.concurrent.ConcurrentHashMap


@Repository
class InMemoryStoryRepository : StoryRepository {
    private val storyById = ConcurrentHashMap<String, Story>()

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
}