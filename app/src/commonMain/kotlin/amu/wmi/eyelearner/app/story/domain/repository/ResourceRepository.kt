package amu.wmi.eyelearner.app.story.domain.repository

import amu.wmi.eyelearner.app.story.domain.model.Resource


interface ResourceRepository {
    suspend fun getResource(storyID : String): Resource?
    suspend fun getResources(): List<Resource>
    suspend fun addResource(story: Resource)
}