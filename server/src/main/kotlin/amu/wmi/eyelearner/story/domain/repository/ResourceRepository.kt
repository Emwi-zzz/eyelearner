package amu.wmi.eyelearner.story.domain.repository

import amu.wmi.eyelearner.story.domain.model.ResourceDb

interface ResourceRepository {
    suspend fun findById(id: String): ResourceDb?
    suspend fun findByOwnerId(ownerId: String): List<ResourceDb>
    suspend fun save(resource: ResourceDb): ResourceDb
    suspend fun deleteById(id: String): Boolean
}
