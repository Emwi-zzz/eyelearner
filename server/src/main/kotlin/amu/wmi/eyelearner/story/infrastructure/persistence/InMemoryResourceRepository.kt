package amu.wmi.eyelearner.story.infrastructure.persistence

import ResourceDb
import amu.wmi.eyelearner.common.Resource
import amu.wmi.eyelearner.common.getUUID
import amu.wmi.eyelearner.story.domain.model.TaskDb
import amu.wmi.eyelearner.story.domain.repository.ResourceRepository
import org.springframework.stereotype.Repository
import toDb
import java.util.concurrent.ConcurrentHashMap
import kotlin.collections.set


//#region seed data

private val _initialResources = listOf(

    // Stories resources
    Resource.Text(text = "Ten kurs nauczy cię zbierać grzyby.")
        .toResource().toDb(getUUID(), zg_Id, ResourceOwnerType.STORY)

    ,Resource.Text(text = "Po tym kursie skończysz w psychiatryku.")
        .toResource().toDb(getUUID(), ap_Id, ResourceOwnerType.STORY)

    ,Resource.Text(text = "Zda ten kto zamieni dziekana w żabę.")
        .toResource().toDb(getUUID(), wdmp_Id, ResourceOwnerType.STORY)

    // Tasks
    ,Resource.Text(text = "Nauczysz sie rozpoznować i zbierać podgrzybki to twojego żąłądka.")
        .toResource().toDb(getUUID(), zg_task1_Id, ResourceOwnerType.STORY)
    ,Resource.Text(text = "Kurka a kurka a kurka.")
        .toResource().toDb(getUUID(), zg_task2_Id, ResourceOwnerType.STORY)
    ,Resource.Text(text = "Zbieramy muchomory na zajęcia z magii praktycznej.")
        .toResource().toDb(getUUID(), zg_task3_Id, ResourceOwnerType.STORY)


    ,Resource.Text(text = "Zapytajcie chata gpt.")
        .toResource().toDb(getUUID(), ap_task1_Id, ResourceOwnerType.STORY)
    ,Resource.Text(text = "Zapytajcie deep seek.")
        .toResource().toDb(getUUID(), ap_task2_Id, ResourceOwnerType.STORY)


    ,Resource.Text(text = "Poćwicz zaklęcie zamieniejące w żabę.")
        .toResource().toDb(getUUID(), wdmp_task1_Id, ResourceOwnerType.STORY)
    ,Resource.Text(text = "Wymazywanie pamięci, niezwykle użyteczne na współstudentach przed kolokwium.")
        .toResource().toDb(getUUID(), wdmp_task2_Id, ResourceOwnerType.STORY)


)
//#endregion


@Repository
class InMemoryResourceRepository(initialResources : List<ResourceDb> = _initialResources) : ResourceRepository {
    private val resourceById = ConcurrentHashMap<String, ResourceDb>()

    init { initialResources.forEach { resourceById[it.id] = it } }

    override suspend fun findById(id: String): ResourceDb? =
        resourceById[id]

    override suspend fun findByOwnerId(ownerId: String): List<ResourceDb> {
        println("\n".repeat(20))
        println(ownerId)
        println(resourceById.values.any { it.ownerId == ownerId })
        var i = 0
        for(resource in resourceById.values) {
            println(" "+i+":"+ resource.ownerId + " " + (resource.ownerId == ownerId))
            println("   " + resource.value)
            i++
        }

        println("\n".repeat(20))

        return resourceById.values.filter { it.ownerId == ownerId }
    }


    override suspend fun save(resource: ResourceDb): ResourceDb {
        resourceById[resource.id] = resource
        return resource
    }

    override suspend fun deleteById(id: String): Boolean =
        resourceById.remove(id) != null

    fun clear() = resourceById.clear()
}

