package amu.wmi.eyelearner.app.story.domain.repository

import amu.wmi.eyelearner.common.Resource


interface ResourceRepository {

    suspend fun getResources(resourcesIds : List<String>): List<Resource>
    suspend fun getResources(ownerId : String): List<Resource>

}