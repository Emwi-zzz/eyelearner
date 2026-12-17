package amu.wmi.eyelearner.app.story.data.repository

import amu.wmi.eyelearner.app.story.data.local.ResourceLocalDataSource
import amu.wmi.eyelearner.app.story.data.local.TaskLocalDataSource
import amu.wmi.eyelearner.app.story.data.remote.ResourceRemoteDataSource
import amu.wmi.eyelearner.app.story.data.remote.TaskRemoteDataSource
import amu.wmi.eyelearner.app.story.domain.model.Resource
import amu.wmi.eyelearner.app.story.domain.model.Story
import amu.wmi.eyelearner.app.story.domain.model.Task
import amu.wmi.eyelearner.app.story.domain.model.toDomain
import amu.wmi.eyelearner.app.story.domain.repository.ResourceRepository
import amu.wmi.eyelearner.app.story.domain.repository.TaskRepository


class TaskRepositoryImpl(
    private val localDataSource: TaskLocalDataSource,
    private val remoteDataSource: TaskRemoteDataSource
) : TaskRepository {

    override suspend fun getTask(taskId: String): Task {
        return localDataSource.getTask(taskId) ?: remoteDataSource.getTask(taskId).toDomain()
    }

}

