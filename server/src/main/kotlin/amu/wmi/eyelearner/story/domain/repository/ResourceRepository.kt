package amu.wmi.eyelearner.story.domain.repository

import amu.wmi.eyelearner.story.domain.model.Resource

interface ResourceRepository {
    suspend fun findById(id: String): Resource?
    suspend fun save(resource: Resource): Resource
    suspend fun deleteById(id: String): Boolean
}
