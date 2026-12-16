package amu.wmi.eyelearner.story.domain.repository

import amu.wmi.eyelearner.story.domain.model.Story


interface StoryRepository {
    suspend fun all(): List<Story>
    suspend fun findById(id: String): Story?
    suspend fun save(story: Story): Story
    suspend fun deleteById(id: String): Boolean
}