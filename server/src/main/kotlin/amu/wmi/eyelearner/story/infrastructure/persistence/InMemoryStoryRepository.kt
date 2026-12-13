package amu.wmi.eyelearner.story.infrastructure.persistence

import amu.wmi.eyelearner.story.domain.model.Resource
import amu.wmi.eyelearner.story.domain.model.Story
import amu.wmi.eyelearner.story.domain.repository.ResourceRepository
import amu.wmi.eyelearner.story.domain.repository.StoryRepository
import java.util.concurrent.ConcurrentHashMap
import kotlin.collections.set

class InMemoryStoryRepository : StoryRepository {
    private val storyById = ConcurrentHashMap<String, Story>()


    override suspend fun findById(id: String): Story? = storyById[id]

    override suspend fun save(story: Story): Story {
        storyById[story.id] = story
        return story
    }

    override suspend fun deleteById(id: String): Boolean {
        val user = storyById.remove(id) ?: return false
        return true
    }

    fun clear() = storyById.clear()
}
