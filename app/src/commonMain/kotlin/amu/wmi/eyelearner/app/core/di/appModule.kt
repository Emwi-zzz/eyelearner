package amu.wmi.eyelearner.app.core.di

import amu.wmi.eyelearner.app.auth.di.authModule
import amu.wmi.eyelearner.app.navigable.navigableModule
import amu.wmi.eyelearner.app.network.networkModule
import org.koin.dsl.module

val appModule = module {
    includes(networkModule)
    includes(authModule)
    includes(navigableModule)
}