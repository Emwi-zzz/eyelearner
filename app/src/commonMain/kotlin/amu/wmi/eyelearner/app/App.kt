package amu.wmi.eyelearner.app

import amu.wmi.eyelearner.app.core.di.appModule
import amu.wmi.eyelearner.app.navigation.AppNavHost
import amu.wmi.eyelearner.app.network.DEFAULT_API_BASE_URL
import amu.wmi.eyelearner.app.presentation.theme.AppThemeProvider
import androidx.compose.runtime.Composable
import androidx.navigation.NavController
import androidx.navigation.compose.rememberNavController
import org.koin.compose.KoinApplication
import org.koin.dsl.koinConfiguration

@Composable
internal fun App(
    apiBaseUrl: String = DEFAULT_API_BASE_URL,
    onNavHostReady: suspend (NavController) -> Unit = {},
) {
    KoinApplication(configuration = koinConfiguration { modules(appModule(apiBaseUrl)) }) {
        val navController = rememberNavController()

        AppThemeProvider {
            AppNavHost(
                navController = navController,
                onNavHostReady = onNavHostReady,
            )
        }
    }
}
