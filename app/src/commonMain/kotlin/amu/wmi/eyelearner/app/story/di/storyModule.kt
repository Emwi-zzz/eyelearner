package amu.wmi.eyelearner.app.story.di

import amu.wmi.eyelearner.app.story.data.local.ResourceLocalDataSource
import amu.wmi.eyelearner.app.story.data.local.ResourceLocalDataSourceImpl
import amu.wmi.eyelearner.app.story.domain.repository.ResourceRepository
import amu.wmi.eyelearner.app.story.data.repository.ResourceRepository_ImplLocal
import amu.wmi.eyelearner.app.story.data.local.StoryLocalDataSource
import amu.wmi.eyelearner.app.story.data.local.StoryLocalDataSourceImpl
import amu.wmi.eyelearner.app.story.data.remote.StoryRemoteDataSource
import amu.wmi.eyelearner.app.story.data.remote.StoryRemoteDataSourceImpl
import amu.wmi.eyelearner.app.story.domain.repository.StoryRepository
import amu.wmi.eyelearner.app.story.data.repository.StoryRepositoryImpl
import amu.wmi.eyelearner.app.story.domain.usecase.GetAllStoriesUseCase
import amu.wmi.eyelearner.app.story.domain.usecase.GetStoryByIdUseCase
import amu.wmi.eyelearner.app.story.domain.usecase.GetUserStoriesUseCase
import amu.wmi.eyelearner.app.user.domain.usecase.RefreshCurrentUserUseCase
import amu.wmi.eyelearner.app.user.domain.usecase.UpdateCurrentUserUseCase
import org.koin.core.module.dsl.bind
import org.koin.core.module.dsl.factoryOf
import org.koin.core.module.dsl.singleOf
import org.koin.dsl.module


val storyModule = module {

    singleOf(::StoryLocalDataSourceImpl) { bind<StoryLocalDataSource>() }
    singleOf(::StoryRemoteDataSourceImpl) { bind<StoryRemoteDataSource>() }
    singleOf(::StoryRepositoryImpl) { bind<StoryRepository>() }

    singleOf(::ResourceLocalDataSourceImpl) { bind<ResourceLocalDataSource>() }
    singleOf(::ResourceRepository_ImplLocal) { bind<ResourceRepository>() }


    factoryOf(::GetAllStoriesUseCase)
    factoryOf(::GetUserStoriesUseCase)
    factoryOf(::GetStoryByIdUseCase)
}
