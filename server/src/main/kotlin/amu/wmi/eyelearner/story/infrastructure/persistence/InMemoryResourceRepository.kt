package amu.wmi.eyelearner.story.infrastructure.persistence

import amu.wmi.eyelearner.common.getUUID
import amu.wmi.eyelearner.story.domain.model.ResourcableDb
import amu.wmi.eyelearner.story.domain.model.ResourceDb
import amu.wmi.eyelearner.story.domain.model.ResourceOwnerType
import amu.wmi.eyelearner.story.domain.model.TaskDb
import amu.wmi.eyelearner.story.domain.repository.ResourceRepository
import org.springframework.stereotype.Repository
import java.util.concurrent.ConcurrentHashMap
import kotlin.collections.set


//#region seed data

private val _initialResources = listOf<ResourceDb>(

    // Stories resources
    ResourceDb.Text(text = "Ten kurs nauczy cię zbierać grzyby.")
        .toResource(getUUID(), zg_Id, ResourceOwnerType.STORY)

    ,ResourceDb.Text(text = "Po tym kursie skończysz w psychiatryku.")
        .toResource(getUUID(), ap_Id, ResourceOwnerType.STORY)

    ,ResourceDb.Text(text = "Zda ten kto zamieni dziekana w żabę.")
        .toResource(getUUID(), wdmp_Id, ResourceOwnerType.STORY)

    // Tasks
    ,ResourceDb.Text(text = "Nauczysz sie rozpoznować i zbierać podgrzybki to twojego żąłądka.")
        .toResource(getUUID(), zg_task1_Id, ResourceOwnerType.TASK)
    ,ResourceDb.Text(text = "Kurka a kurka a kurka.")
        .toResource(getUUID(), zg_task2_Id, ResourceOwnerType.TASK)
    ,ResourceDb.Text(text = "Zbieramy muchomory na zajęcia z magii praktycznej.")
        .toResource(getUUID(), zg_task3_Id, ResourceOwnerType.TASK)


    ,ResourceDb.Text(text = "Zapytajcie chata gpt.")
        .toResource(getUUID(), ap_task1_Id, ResourceOwnerType.TASK)
    ,ResourceDb.Text(text = "Zapytajcie deep seek.")
        .toResource(getUUID(), ap_task2_Id, ResourceOwnerType.TASK)


    ,ResourceDb.Text(text = "Poćwicz zaklęcie zamieniejące w żabę.")
        .toResource(getUUID(), wdmp_task1_Id, ResourceOwnerType.TASK)
    ,ResourceDb.Text(text = "Wymazywanie pamięci, niezwykle użyteczne na współstudentach przed kolokwium.")
        .toResource(getUUID(), wdmp_task2_Id, ResourceOwnerType.TASK)


)
//#endregion


@Repository
class InMemoryResourceRepository(initialResources : List<ResourceDb> = _initialResources) : ResourceRepository {
    private val resourceById = ConcurrentHashMap<String, ResourceDb>()

    init { initialResources.forEach { resourceById[it.id] = it } }

    override suspend fun findById(id: String): ResourceDb? =
        resourceById[id]

    override suspend fun findByOwnerId(ownerId: String): List<ResourceDb> =
        resourceById.values.filter { it.ownerId == ownerId }
//        resourceById.values.toList()

//    override suspend fun findByOwnerId(ownerId: String): List<ResourceDb> {
//        val owned = resourceById.values.filter { it.ownerId == ownerId }
//        println("findByOwnerId($ownerId) -> owned=${owned.size}; known owners=${resourceById.values.map { it.ownerId }.distinct()}")
//        return owned.ifEmpty { resourceById.values.toList() } // temp debug
//    }

    override suspend fun save(resource: ResourceDb): ResourceDb {
        resourceById[resource.id] = resource
        return resource
    }

    override suspend fun deleteById(id: String): Boolean =
        resourceById.remove(id) != null

    fun clear() = resourceById.clear()
}

