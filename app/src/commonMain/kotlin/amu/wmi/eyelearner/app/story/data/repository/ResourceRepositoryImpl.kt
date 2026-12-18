package amu.wmi.eyelearner.app.story.data.repository

import amu.wmi.eyelearner.app.story.data.local.ResourceLocalDataSource
import amu.wmi.eyelearner.app.story.data.remote.ResourceRemoteDataSource
import amu.wmi.eyelearner.app.story.domain.model.Story
import amu.wmi.eyelearner.app.story.domain.model.toDomain
import amu.wmi.eyelearner.app.story.domain.repository.ResourceRepository
import amu.wmi.eyelearner.common.Resource
import amu.wmi.eyelearner.common.toDomain


class ResourceRepositoryImpl(
    private val localDataSource: ResourceLocalDataSource,
    private val remoteDataSource: ResourceRemoteDataSource
) : ResourceRepository {


    override suspend fun getResources(resourcesIds : List<String>): List<Resource> {
        val remoteResources: MutableList<Resource> = remoteDataSource
            .getResources(resourcesIds)
            .mapIndexed { index, resource -> resource.toDomain(index) }
            .toMutableList()

        localDataSource.setResources(remoteResources)

        return remoteResources
    }



    override suspend fun getResources(ownerId : String): List<Resource> {
        val remoteResources: MutableList<Resource> = remoteDataSource
            .getResources(ownerId)
            .mapIndexed { index, resource -> resource.toDomain(index) }
            .toMutableList()

        localDataSource.setResources(remoteResources)

        return remoteResources
    }


}

