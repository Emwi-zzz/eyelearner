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


val zg_Task1 = TaskDb(id = zg_task1_Id, name = "Zbieranie podgrzybków")
val zg_Task2 = TaskDb(id = zg_task2_Id, name = "Zbieranie kurek")
val zg_Task3 = TaskDb(id = zg_task3_Id, name = "Zbieranie muchomorów")
val ap_Task1 = TaskDb(id = ap_task1_Id, name = "Rozwiązywanie macierzy za pomocą intuicji")
val ap_Task2 = TaskDb(id = ap_task2_Id, name = "Operacje mnożenia za pomocą humoru")
val wdmp_Task1 = TaskDb(id = wdmp_task1_Id, name = "Zamienianie w żaby")
val wdmp_Task2 = TaskDb(id = wdmp_task2_Id, name = "Wymazywanie pamięci")

private val _initialTasks = listOf(
    zg_Task1,
    zg_Task2,
    zg_Task3,
    ap_Task1,
    ap_Task2,
    wdmp_Task1,
    wdmp_Task2,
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
