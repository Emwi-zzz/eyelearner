package amu.wmi.eyelearner.story.infrastructure.persistence

import amu.wmi.eyelearner.common.getUUID
import amu.wmi.eyelearner.story.domain.model.TaskDb
import amu.wmi.eyelearner.story.domain.repository.TaskRepository
import org.springframework.stereotype.Repository
import java.util.concurrent.ConcurrentHashMap
import kotlin.collections.set


//#region seed data
val zg_task1_Id = getUUID()
val zg_task2_Id = getUUID()
val zg_task3_Id = getUUID()

val ap_task1_Id = getUUID()
val ap_task2_Id = getUUID()

val wdmp_task1_Id = getUUID()
val wdmp_task2_Id = getUUID()


private val _initialTasks = listOf(
    TaskDb(id = zg_task1_Id, name = "Zbieranie podgrzybków"),
    TaskDb(id = zg_task2_Id, name = "Zbieranie kurek"),
    TaskDb(id = zg_task3_Id, name = "Zbieranie muchomorów"),

    TaskDb(id = ap_task1_Id, name = "Rozwiązywanie macierzy za pomocą intuicji"),
    TaskDb(id = ap_task2_Id, name = "Operacje mnożenia za pomocą humoru"),

    TaskDb(id = wdmp_task1_Id, name = "Zamienianie w żaby"),
    TaskDb(id = wdmp_task2_Id, name = "Wymazywanie pamięci"),
)
//#endregion


@Repository
class InMemoryTaskRepository(initialTasks : List<TaskDb> = _initialTasks) : TaskRepository {
    private val taskById = ConcurrentHashMap<String, TaskDb>()

    init { initialTasks.forEach { taskById[it.id] = it } }

    override suspend fun findById(id: String): TaskDb? = taskById[id]

    override suspend fun save(task: TaskDb): TaskDb {
        taskById[task.id] = task
        return task
    }

    override suspend fun deleteById(id: String): Boolean = taskById.remove(id) != null

    fun clear() = taskById.clear()
}
