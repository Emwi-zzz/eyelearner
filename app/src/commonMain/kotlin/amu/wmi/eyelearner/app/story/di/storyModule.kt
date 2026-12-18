package amu.wmi.eyelearner.app.story.di

import amu.wmi.eyelearner.app.story.data.local.ResourceLocalDataSource
import amu.wmi.eyelearner.app.story.data.local.ResourceLocalDataSourceImpl
import amu.wmi.eyelearner.app.story.domain.repository.ResourceRepository
import amu.wmi.eyelearner.app.story.data.repository.ResourceRepositoryImpl
import amu.wmi.eyelearner.app.story.data.local.StoryLocalDataSource
import amu.wmi.eyelearner.app.story.data.local.StoryLocalDataSourceImpl
import amu.wmi.eyelearner.app.story.data.local.TaskLocalDataSource
import amu.wmi.eyelearner.app.story.data.local.TaskLocalDataSourceImpl
import amu.wmi.eyelearner.app.story.data.remote.ResourceRemoteDataSource
import amu.wmi.eyelearner.app.story.data.remote.ResourceRemoteDataSourceImpl
import amu.wmi.eyelearner.app.story.data.remote.StoryRemoteDataSource
import amu.wmi.eyelearner.app.story.data.remote.StoryRemoteDataSourceImpl
import amu.wmi.eyelearner.app.story.data.remote.TaskRemoteDataSource
import amu.wmi.eyelearner.app.story.data.remote.TaskRemoteDataSourceImpl
import amu.wmi.eyelearner.app.story.domain.repository.StoryRepository
import amu.wmi.eyelearner.app.story.data.repository.StoryRepositoryImpl
import amu.wmi.eyelearner.app.story.data.repository.TaskRepositoryImpl
import amu.wmi.eyelearner.app.story.domain.repository.TaskRepository
import amu.wmi.eyelearner.app.story.domain.usecase.GetAllStoriesUseCase
import amu.wmi.eyelearner.app.story.domain.usecase.GetResourcesByIdsUseCase
import amu.wmi.eyelearner.app.story.domain.usecase.GetResourcesByOwnerIdUseCase
import amu.wmi.eyelearner.app.story.domain.usecase.GetStoryByIdUseCase
import amu.wmi.eyelearner.app.story.domain.usecase.GetStoriesByUserIdUseCase
import amu.wmi.eyelearner.app.story.domain.usecase.GetTaskByIdUseCase
import org.koin.core.module.dsl.bind
import org.koin.core.module.dsl.factoryOf
import org.koin.core.module.dsl.singleOf
import org.koin.dsl.module


val storyModule = module {


    singleOf(::StoryLocalDataSourceImpl) { bind<StoryLocalDataSource>() }
    singleOf(::StoryRemoteDataSourceImpl) { bind<StoryRemoteDataSource>() }
    singleOf(::StoryRepositoryImpl) { bind<StoryRepository>() }

    singleOf(::ResourceLocalDataSourceImpl) { bind<ResourceLocalDataSource>() }
    singleOf(::ResourceRemoteDataSourceImpl) { bind<ResourceRemoteDataSource>() }
    singleOf(::ResourceRepositoryImpl) { bind<ResourceRepository>() }


    singleOf(::TaskLocalDataSourceImpl) { bind<TaskLocalDataSource>() }
    singleOf(::TaskRemoteDataSourceImpl) { bind<TaskRemoteDataSource>() }
    singleOf(::TaskRepositoryImpl) { bind<TaskRepository>() }


    factoryOf(::GetAllStoriesUseCase)
    factoryOf(::GetStoriesByUserIdUseCase)
    factoryOf(::GetStoryByIdUseCase)

    factoryOf(::GetResourcesByOwnerIdUseCase)
    factoryOf(::GetResourcesByIdsUseCase)

    factoryOf(::GetTaskByIdUseCase)

}
