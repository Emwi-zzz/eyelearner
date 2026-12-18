package amu.wmi.eyelearner.story.infrastructure.persistence

import ResourceDb
import ResourceOwnerType
import amu.wmi.eyelearner.app.presentation.theme.ThemeColor
import amu.wmi.eyelearner.common.Resourcable
import amu.wmi.eyelearner.common.Resource
import amu.wmi.eyelearner.common.Resource.ButtonType
import amu.wmi.eyelearner.common.getUUID
import amu.wmi.eyelearner.story.domain.model.TaskDb
import amu.wmi.eyelearner.story.domain.repository.ResourceRepository
import org.springframework.aot.hint.TypeReference.listOf
import org.springframework.stereotype.Repository
import toDb
import java.util.Collections
import java.util.concurrent.ConcurrentHashMap
import kotlin.collections.set


//#region seed data

//Helpers
fun OpenTaskResource(task: TaskDb, vararg resources: Resource): Resourcable {
    return Resource.Resources(
        listOf(Resource.Text(task.name).toResource()) + resources,
        putInsideCard = true,
        isButton = true,
        buttonData = Resource.ButtonData(ButtonType.OPEN_TASK, task.id),
    )
}
private fun List<Resourcable>.toDbAll(
    ownerId: String,
    ownerType: ResourceOwnerType
): List<ResourceDb> = map { it.toDb(getUUID(), ownerId, ownerType) }

//region Zbieranie grzybów Fabuła
private val zbieranieGrzybowResources = listOf(

    Resource.Header(text = "Opis."),
    Resource.Text(text = "Naucz się rozpoznawać, zbierać i bezpiecznie przetwarzać grzyby. Kurs prowadzi od podstaw przez praktyczne rozpoznawanie gatunków aż po zaawansowane techniki zbierania w różnych porach roku."),
    Resource.Spacer(40f),

    Resource.Header(text = "Zadania."),
    Resource.Spacer(20f),
    OpenTaskResource(zg_Task1),
    Resource.Spacer(20f),
    OpenTaskResource(zg_Task2),
    Resource.Spacer(20f),
    OpenTaskResource(zg_Task3,
        Resource.Text(text= "Uwaga należy przygotować odpornośc na kosumowanie muchomorów", textColor = ThemeColor.TERTIARY_TEXT).toResource(),
        Resource.Text(text= "Informacja była w sylabusie", textSize = 16f, textColor = ThemeColor.TERTIARY_TEXT).toResource()
    ),
    Resource.Spacer(20f),


).toDbAll(zg_Id, ResourceOwnerType.STORY)
//endregion


//region Algebra psychiczna Fabuła
private val algebraPsychicznaResources = listOf(
    Resource.Text(text = "Po tym kursie skończysz w psychiatryku.")
).toDbAll(ap_Id, ResourceOwnerType.STORY)
//endregion


//region Wprowadzenie do magii praktycznej Fabuła
private val wprowadzenieDoMagiiPraktycznejResources = listOf(
    Resource.Text(text = "Zda ten kto zamieni dziekana w żabę.")
).toDbAll(wdmp_Id, ResourceOwnerType.STORY)
//endregion


//region Zbieranie grzybów Task 1
private val zgTask1Resources = listOf(
    Resource.Text(text = "Nauczysz sie rozpoznować i zbierać podgrzybki to twojego żąłądka.")
).toDbAll(zg_task1_Id, ResourceOwnerType.TASK)
//endregion


//region Zbieranie grzybów Task 2
private val zgTask2Resources = listOf(
    Resource.Text(text = "Kurka a kurka a kurka.")
).toDbAll(zg_task2_Id, ResourceOwnerType.TASK)
//endregion


//region Zbieranie grzybów Task 3
private val zgTask3Resources = listOf(
    Resource.Text(text = "Zbieramy muchomory na zajęcia z magii praktycznej.")
).toDbAll(zg_task3_Id, ResourceOwnerType.TASK)
//endregion


//region Algebra psychiczna Task 1
private val apTask1Resources = listOf(
    Resource.Text(text = "Zapytajcie chata gpt.")
).toDbAll(ap_task1_Id, ResourceOwnerType.TASK)
//endregion


//region Algebra psychiczna Task 2
private val apTask2Resources = listOf(
    Resource.Text(text = "Zapytajcie deep seek.")
).toDbAll(ap_task2_Id, ResourceOwnerType.TASK)
//endregion


//region Wprowadzenie do magii praktycznej Task 1
private val wdmpTask1Resources = listOf(
    Resource.Text(text = "Poćwicz zaklęcie zamieniejące w żabę.")
).toDbAll(wdmp_task1_Id, ResourceOwnerType.TASK)
//endregion


//region Wprowadzenie do magii praktycznej Task 2
private val wdmpTask2Resources = listOf(
    Resource.Text(text = "Wymazywanie pamięci, niezwykle użyteczne na współstudentach przed kolokwium.")
).toDbAll(wdmp_task2_Id, ResourceOwnerType.TASK)
//endregion




private val _initialResources: List<ResourceDb> = buildList {
    addAll(zbieranieGrzybowResources)
    addAll(algebraPsychicznaResources)
    addAll(wprowadzenieDoMagiiPraktycznejResources)
    addAll(zgTask1Resources)
    addAll(zgTask2Resources)
    addAll(zgTask3Resources)
    addAll(apTask1Resources)
    addAll(apTask2Resources)
    addAll(wdmpTask1Resources)
    addAll(wdmpTask2Resources)
}
//#endregion


@Repository
class InMemoryResourceRepository(
    initialResources: List<ResourceDb> = _initialResources
) : ResourceRepository {

    // LinkedHashMap preserves insertion order; synchronizedMap makes it thread-safe
    private val resourceById: MutableMap<String, ResourceDb> =
        Collections.synchronizedMap(LinkedHashMap())

    init {
        initialResources.forEach { resourceById[it.id] = it }
    }

    override suspend fun findById(id: String): ResourceDb? =
        resourceById[id]

    override suspend fun findByOwnerId(ownerId: String): List<ResourceDb> =
        synchronized(resourceById) {
            resourceById.values.filter { it.ownerId == ownerId }
        }

    override suspend fun save(resource: ResourceDb): ResourceDb {
        resourceById[resource.id] = resource
        return resource
    }

    override suspend fun deleteById(id: String): Boolean =
        resourceById.remove(id) != null

    fun clear() = resourceById.clear()
}
