package amu.wmi.eyelearner.story.infrastructure.persistence

import amu.wmi.eyelearner.story.domain.model.Resource
import amu.wmi.eyelearner.story.domain.repository.ResourceRepository
import amu.wmi.eyelearner.user.domain.model.User
import java.util.concurrent.ConcurrentHashMap
import kotlin.collections.set

class InMemoryResourceRepository : ResourceRepository {
    private val resourceById = ConcurrentHashMap<String, Resource>()


    override suspend fun findById(id: String): Resource? = resourceById[id]

    override suspend fun save(resource: Resource): Resource {
        resourceById[resource.id] = resource
        return resource
    }

    override suspend fun deleteById(id: String): Boolean {
        val user = resourceById.remove(id) ?: return false
        return true
    }

    fun clear() = resourceById.clear()
}
