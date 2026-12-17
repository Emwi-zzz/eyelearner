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
        .toResource(zg_Id, ResourceOwnerType.STORY)

    ,ResourceDb.Text(text = "Po tym kursie skończysz w psychiatryku.")
        .toResource(ap_Id, ResourceOwnerType.STORY)

    ,ResourceDb.Text(text = "Zda ten kto zamieni dziekana w żabę.")
        .toResource(wdmp_Id, ResourceOwnerType.STORY)

    // Tasks
    ,ResourceDb.Text(text = "Nauczysz sie rozpoznować i zbierać podgrzybki to twojego żąłądka.")
        .toResource(zg_task1_Id, ResourceOwnerType.TASK)
    ,ResourceDb.Text(text = "Kurka a kurka a kurka.")
        .toResource(zg_task2_Id, ResourceOwnerType.TASK)
    ,ResourceDb.Text(text = "Zbieramy muchomory na zajęcia z magii praktycznej.")
        .toResource(zg_task3_Id, ResourceOwnerType.TASK)


    ,ResourceDb.Text(text = "Zapytajcie chata gpt.")
        .toResource(ap_task1_Id, ResourceOwnerType.TASK)
    ,ResourceDb.Text(text = "Zapytajcie deep seek.")
        .toResource(ap_task2_Id, ResourceOwnerType.TASK)


    ,ResourceDb.Text(text = "Poćwicz zaklęcie zamieniejące w żabę.")
        .toResource(wdmp_task1_Id, ResourceOwnerType.TASK)
    ,ResourceDb.Text(text = "Wymazywanie pamięci, niezwykle użyteczne na współstudentach przed kolokwium.")
        .toResource(wdmp_task2_Id, ResourceOwnerType.TASK)


)
//#endregion


@Repository
class InMemoryResourceRepository : ResourceRepository {
    private val resourceById = ConcurrentHashMap<String, ResourceDb>()

    override suspend fun findById(id: String): ResourceDb? =
        resourceById[id]

    override suspend fun findByOwnerId(ownerId: String): List<ResourceDb> =
        resourceById.values.filter { it.ownerId == ownerId }

    override suspend fun save(resource: ResourceDb): ResourceDb {
        resourceById[resource.id] = resource
        return resource
    }

    override suspend fun deleteById(id: String): Boolean =
        resourceById.remove(id) != null

    fun clear() = resourceById.clear()
}

