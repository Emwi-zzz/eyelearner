package amu.wmi.eyelearner.app.core.di

import amu.wmi.eyelearner.app.auth.di.authModule
import amu.wmi.eyelearner.app.presentation.navigable.presentationModule
import amu.wmi.eyelearner.app.network.DEFAULT_API_BASE_URL
import amu.wmi.eyelearner.app.network.networkModule
import amu.wmi.eyelearner.app.story.di.storyModule
import amu.wmi.eyelearner.app.user.di.userModule
import org.koin.core.module.Module
import org.koin.dsl.module

fun appModule(apiBaseUrl: String = DEFAULT_API_BASE_URL): Module = module {
    includes(
        networkModule(apiBaseUrl),
        authModule,
        userModule,
        storyModule,
        presentationModule,
    )
}
