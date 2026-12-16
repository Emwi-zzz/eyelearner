package amu.wmi.eyelearner.app.user.di

import amu.wmi.eyelearner.app.user.data.local.InMemoryUserLocalDataSource
import amu.wmi.eyelearner.app.user.data.local.UserLocalDataSource
import amu.wmi.eyelearner.app.user.data.remote.UserRemoteDataSource
import amu.wmi.eyelearner.app.user.data.remote.UserRemoteDataSourceImpl
import amu.wmi.eyelearner.app.user.data.repository.UserRepositoryImpl
import amu.wmi.eyelearner.app.user.domain.repository.UserRepository
import amu.wmi.eyelearner.app.user.domain.usecase.ObserveCurrentUserUseCase
import amu.wmi.eyelearner.app.user.domain.usecase.RefreshCurrentUserUseCase
import amu.wmi.eyelearner.app.user.domain.usecase.UpdateCurrentUserUseCase
import org.koin.core.module.dsl.bind
import org.koin.core.module.dsl.factoryOf
import org.koin.core.module.dsl.singleOf
import org.koin.dsl.module

val userModule = module {
    singleOf(::UserRemoteDataSourceImpl) { bind<UserRemoteDataSource>() }
    singleOf(::InMemoryUserLocalDataSource) { bind<UserLocalDataSource>() }
    singleOf(::UserRepositoryImpl) { bind<UserRepository>() }

    factoryOf(::ObserveCurrentUserUseCase)
    factoryOf(::RefreshCurrentUserUseCase)
    factoryOf(::UpdateCurrentUserUseCase)
}
