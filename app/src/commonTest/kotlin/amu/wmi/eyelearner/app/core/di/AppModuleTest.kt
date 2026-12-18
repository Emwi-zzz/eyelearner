package amu.wmi.eyelearner.app.core.di

import amu.wmi.eyelearner.app.auth.domain.repository.SessionRepository
import amu.wmi.eyelearner.app.network.DEFAULT_API_BASE_URL
import amu.wmi.eyelearner.app.network.apiBaseUrlQualifier
import amu.wmi.eyelearner.app.story.domain.repository.StoryRepository
import amu.wmi.eyelearner.app.user.domain.repository.UserRepository
import org.koin.core.context.startKoin
import org.koin.core.context.stopKoin
import org.koin.dsl.koinApplication
import org.koin.test.check.checkModules
import kotlin.test.AfterTest
import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertSame

class AppModuleTest {
    @AfterTest
    fun tearDown() = stopKoin()

    @Test
    fun `all dependencies can be resolved`() {
        koinApplication { modules(appModule()) }.checkModules()
    }

    @Test
    fun `singletons are shared and api url is configurable`() {
        val koin = startKoin { modules(appModule("https://api.example.com/")) }.koin

        assertEquals("https://api.example.com", koin.get(apiBaseUrlQualifier))
        assertSame(koin.get<SessionRepository>(), koin.get<SessionRepository>())
        assertSame(koin.get<UserRepository>(), koin.get<UserRepository>())
        assertSame(koin.get<StoryRepository>(), koin.get<StoryRepository>())
        assertEquals("http://localhost:8080", DEFAULT_API_BASE_URL)
    }
}
