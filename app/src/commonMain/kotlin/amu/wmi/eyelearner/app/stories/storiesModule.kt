package amu.wmi.eyelearner.app.stories


import amu.wmi.eyelearner.app.auth.data.local.SessionLocalDataSource
import amu.wmi.eyelearner.app.auth.data.local.SessionLocalDataSourceImpl
import amu.wmi.eyelearner.app.auth.data.remote.AuthRemoteDataSource
import amu.wmi.eyelearner.app.auth.data.remote.AuthRemoteDataSourceImpl
import amu.wmi.eyelearner.app.auth.data.repository.SessionRepositoryImpl
import amu.wmi.eyelearner.app.auth.domain.repository.SessionRepository
import amu.wmi.eyelearner.app.core.network.HttpClientFactory
import amu.wmi.eyelearner.app.home.HomeViewModel
import amu.wmi.eyelearner.app.repository.story.StoryLocalDataSource
import amu.wmi.eyelearner.app.repository.story.StoryLocalDataSourceImpl
import amu.wmi.eyelearner.app.repository.story.StoryRepository
import amu.wmi.eyelearner.app.repository.user.UserRepository
import amu.wmi.eyelearner.app.repository.user.UserRepository_ImplLocal
import amu.wmi.eyelearner.app.repository.story.StoryRepository_ImplLocal
import amu.wmi.eyelearner.app.repository.user.UserLocalDataSource
import amu.wmi.eyelearner.app.repository.user.UserLocalDataSourceImpl
import io.ktor.client.HttpClient
import org.koin.core.module.dsl.viewModel
import org.koin.dsl.module

val storiesModule = module {
    single<HttpClient> { HttpClientFactory.create() }
    single<AuthRemoteDataSource> { AuthRemoteDataSourceImpl(get()) }
    single<SessionLocalDataSource> { SessionLocalDataSourceImpl() }
    single<SessionRepository> { SessionRepositoryImpl(get(), get()) }

    single<UserLocalDataSource> { UserLocalDataSourceImpl() }
    single<UserRepository> { UserRepository_ImplLocal(get()) }
    single<StoryLocalDataSource> { StoryLocalDataSourceImpl() }
    single<StoryRepository> { StoryRepository_ImplLocal(get()) }


    viewModel<MyStoriesViewModel> {
        MyStoriesViewModel(
            observeSessionUseCase = get(),
            logoutUseCase = get(),
            userRepository = get(),
            storyRepository = get()
        )
    }

    viewModel<SearchStoriesViewModel> {
        SearchStoriesViewModel(
            observeSessionUseCase = get(),
            logoutUseCase = get(),
            userRepository = get(),
            storyRepository = get()
        )
    }

    viewModel<TaskViewModel> {
        TaskViewModel(storyRepository = get(), userRepository = get())
    }
    viewModel<StoryDetailsViewModel> {
        StoryDetailsViewModel(storyRepository = get(), userRepository = get())
    }

}