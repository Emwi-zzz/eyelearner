package amu.wmi.eyelearner.app.auth.di

import amu.wmi.eyelearner.app.auth.data.local.BrowserSessionStorage
import amu.wmi.eyelearner.app.auth.data.local.SessionStorage
import org.koin.core.module.Module
import org.koin.core.module.dsl.bind
import org.koin.core.module.dsl.singleOf
import org.koin.dsl.module

actual val sessionStorageModule: Module = module {
    singleOf(::BrowserSessionStorage) { bind<SessionStorage>() }
}
