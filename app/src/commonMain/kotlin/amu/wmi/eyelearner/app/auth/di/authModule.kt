package amu.wmi.eyelearner.app.auth.di

import amu.wmi.eyelearner.app.auth.data.local.SessionLocalDataSource
import amu.wmi.eyelearner.app.auth.data.local.SessionLocalDataSourceImpl
import amu.wmi.eyelearner.app.auth.data.remote.AuthRemoteDataSource
import amu.wmi.eyelearner.app.auth.data.remote.AuthRemoteDataSourceImpl
import amu.wmi.eyelearner.app.auth.data.repository.SessionRepositoryImpl
import amu.wmi.eyelearner.app.auth.domain.repository.SessionRepository
import amu.wmi.eyelearner.app.auth.domain.usecase.FinalizeLoginUseCase
import amu.wmi.eyelearner.app.auth.domain.usecase.GetSessionUseCase
import amu.wmi.eyelearner.app.auth.domain.usecase.InitLoginUseCase
import amu.wmi.eyelearner.app.auth.domain.usecase.LogoutUseCase
import amu.wmi.eyelearner.app.auth.domain.usecase.ObserveSessionUseCase
import amu.wmi.eyelearner.app.auth.domain.usecase.RefreshSessionUseCase
import amu.wmi.eyelearner.app.auth.domain.usecase.RestoreSessionUseCase
import amu.wmi.eyelearner.app.auth.presentation.AppAuthViewModel
import amu.wmi.eyelearner.app.auth.presentation.login.LoginViewModel
import amu.wmi.eyelearner.app.core.platform.openUrl
import org.koin.core.module.dsl.bind
import org.koin.core.module.dsl.factoryOf
import org.koin.core.module.dsl.singleOf
import org.koin.core.module.dsl.viewModel
import org.koin.core.module.dsl.viewModelOf
import org.koin.dsl.module

val authModule = module {
    includes(sessionStorageModule)
    singleOf(::AuthRemoteDataSourceImpl) { bind<AuthRemoteDataSource>() }
    singleOf(::SessionLocalDataSourceImpl) { bind<SessionLocalDataSource>() }
    singleOf(::SessionRepositoryImpl) { bind<SessionRepository>() }

    factoryOf(::InitLoginUseCase)
    factoryOf(::FinalizeLoginUseCase)
    factoryOf(::GetSessionUseCase)
    factoryOf(::ObserveSessionUseCase)
    factoryOf(::LogoutUseCase)
    factoryOf(::RefreshSessionUseCase)
    factoryOf(::RestoreSessionUseCase)

    viewModel { AppAuthViewModel(get(), get(), get()) }
    viewModel {
        LoginViewModel(get(), get(), get()) { url -> openUrl(url) }
    }
}
