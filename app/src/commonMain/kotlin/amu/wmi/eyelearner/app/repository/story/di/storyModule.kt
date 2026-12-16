package amu.wmi.eyelearner.app.repository.story.di

import amu.wmi.eyelearner.app.repository.resource.ResourceLocalDataSource
import amu.wmi.eyelearner.app.repository.resource.ResourceLocalDataSourceImpl
import amu.wmi.eyelearner.app.repository.resource.ResourceRepository
import amu.wmi.eyelearner.app.repository.resource.ResourceRepository_ImplLocal
import amu.wmi.eyelearner.app.repository.story.StoryLocalDataSource
import amu.wmi.eyelearner.app.repository.story.StoryLocalDataSourceImpl
import amu.wmi.eyelearner.app.repository.story.StoryRepository
import amu.wmi.eyelearner.app.repository.story.StoryRepository_ImplLocal
import org.koin.core.module.dsl.bind
import org.koin.core.module.dsl.singleOf
import org.koin.dsl.module

val storyModule = module {
    singleOf(::StoryLocalDataSourceImpl) { bind<StoryLocalDataSource>() }
    singleOf(::StoryRepository_ImplLocal) { bind<StoryRepository>() }

    singleOf(::ResourceLocalDataSourceImpl) { bind<ResourceLocalDataSource>() }
    singleOf(::ResourceRepository_ImplLocal) { bind<ResourceRepository>() }

}
