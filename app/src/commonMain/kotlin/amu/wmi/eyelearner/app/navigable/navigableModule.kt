package amu.wmi.eyelearner.app.navigable

import amu.wmi.eyelearner.app.auth.data.local.SessionLocalDataSource
import amu.wmi.eyelearner.app.auth.data.local.SessionLocalDataSourceImpl
import amu.wmi.eyelearner.app.auth.data.remote.AuthRemoteDataSource
import amu.wmi.eyelearner.app.auth.data.remote.AuthRemoteDataSourceImpl
import amu.wmi.eyelearner.app.auth.data.repository.SessionRepositoryImpl
import amu.wmi.eyelearner.app.auth.domain.repository.SessionRepository
import amu.wmi.eyelearner.app.auth.presentation.profile.ProfileViewModel
import amu.wmi.eyelearner.app.repository.story.StoryLocalDataSource
import amu.wmi.eyelearner.app.repository.story.StoryLocalDataSourceImpl
import amu.wmi.eyelearner.app.repository.story.StoryRepository
import amu.wmi.eyelearner.app.repository.user.UserRepository
import amu.wmi.eyelearner.app.repository.user.UserRepository_ImplLocal
import amu.wmi.eyelearner.app.repository.story.StoryRepository_ImplLocal
import amu.wmi.eyelearner.app.repository.user.UserLocalDataSource
import amu.wmi.eyelearner.app.repository.user.UserLocalDataSourceImpl
import org.koin.core.module.dsl.viewModel
import org.koin.dsl.module
import amu.wmi.eyelearner.app.home.HomeViewModel
import amu.wmi.eyelearner.app.repository.resource.ResourceLocalDataSource
import amu.wmi.eyelearner.app.repository.resource.ResourceLocalDataSourceImpl
import amu.wmi.eyelearner.app.repository.resource.ResourceRepository
import amu.wmi.eyelearner.app.repository.resource.ResourceRepository_ImplLocal
import amu.wmi.eyelearner.app.resource.ResourceViewModel
import amu.wmi.eyelearner.app.stories.MyStoriesViewModel
import amu.wmi.eyelearner.app.stories.SearchStoriesViewModel
//import amu.wmi.eyelearner.app.stories.StoryDetailsViewModel
//import amu.wmi.eyelearner.app.tasks.TaskViewModel

val navigableModule = module {
    single<AuthRemoteDataSource> { AuthRemoteDataSourceImpl(get()) }

    single<SessionLocalDataSource> { SessionLocalDataSourceImpl() }
    single<SessionRepository> { SessionRepositoryImpl(get(), get()) }

    single<UserLocalDataSource> { UserLocalDataSourceImpl() }
    single<UserRepository> { UserRepository_ImplLocal(get()) }

    single<StoryLocalDataSource> { StoryLocalDataSourceImpl() }
    single<StoryRepository> { StoryRepository_ImplLocal(get()) }

    single<ResourceLocalDataSource> { ResourceLocalDataSourceImpl() }
    single<ResourceRepository> { ResourceRepository_ImplLocal(get()) }


    viewModel<NavigableViewModel> {
        NavigableViewModel(
            observeSessionUseCase = get(),
            logoutUseCase = get(),
            userRepository = get()
        )
    }

    viewModel<ProfileViewModel> { ProfileViewModel(userRepository = get())}

    viewModel<HomeViewModel> { HomeViewModel() }

    viewModel<MyStoriesViewModel> {
        MyStoriesViewModel(
            userRepository = get(), storyRepository = get()) }

    viewModel<SearchStoriesViewModel> { SearchStoriesViewModel(userRepository = get(), storyRepository = get()) }

    viewModel<ResourceViewModel> { ResourceViewModel(userRepository = get(), storyRepository = get(), resourceRepository = get()) }
//    viewModel<StoryDetailsViewModel> { StoryDetailsViewModel(storyRepository = get(), userRepository = get()) }


}