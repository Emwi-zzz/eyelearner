package amu.wmi.eyelearner.story.infrastructure.persistence

import amu.wmi.eyelearner.story.domain.model.Resource
import amu.wmi.eyelearner.story.domain.repository.ResourceRepository
import amu.wmi.eyelearner.user.domain.model.User
import org.springframework.stereotype.Repository
import java.util.concurrent.ConcurrentHashMap
import kotlin.collections.set
import kotlin.text.set


@Repository
class InMemoryResourceRepository : ResourceRepository {
    private val resourceById = ConcurrentHashMap<String, Resource>()

    override suspend fun findById(id: String): Resource? =
        resourceById[id]

    override suspend fun save(resource: Resource): Resource {
        resourceById[resource.id] = resource
        return resource
    }

    override suspend fun deleteById(id: String): Boolean =
        resourceById.remove(id) != null

    fun clear() = resourceById.clear()
}

