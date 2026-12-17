package amu.wmi.eyelearner.story.domain.repository

import amu.wmi.eyelearner.story.domain.model.StoryDb


interface StoryRepository {
    suspend fun all(): List<StoryDb>
    suspend fun findById(id: String): StoryDb?
    suspend fun save(story: StoryDb): StoryDb
    suspend fun deleteById(id: String): Boolean
}