package amu.wmi.eyelearner.app.core.di

import amu.wmi.eyelearner.app.auth.di.authModule
import amu.wmi.eyelearner.app.home.homeModule
import amu.wmi.eyelearner.app.stories.storiesModule
import org.koin.dsl.module

val appModule = module {
    includes(authModule)
    includes(homeModule)
    includes(storiesModule)
}