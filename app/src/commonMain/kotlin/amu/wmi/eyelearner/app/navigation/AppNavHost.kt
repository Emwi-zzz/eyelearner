package amu.wmi.eyelearner.app.navigation

import amu.wmi.eyelearner.app.auth.presentation.AppAuthViewModel
import amu.wmi.eyelearner.app.auth.presentation.login.LoginRoute
import amu.wmi.eyelearner.app.core.platform.getAuthCallbackParams
import amu.wmi.eyelearner.app.navigable.NavigableRoute
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.CircularProgressIndicator

import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import org.koin.compose.viewmodel.koinViewModel

@Composable
fun AppNavHost(
    modifier: Modifier = Modifier,
    navController: NavHostController = rememberNavController(),
    authViewModel: AppAuthViewModel = koinViewModel(),
    onNavHostReady: suspend (NavHostController) -> Unit = {},
) {
    val authState by authViewModel.state.collectAsState()

    if (authState.isRestoring) {
        Box(modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
            CircularProgressIndicator()
        }
        return
    }

    LaunchedEffect(navController) {
        onNavHostReady(navController)
    }

    LaunchedEffect(authState.session) {
        val destination = if (authState.session == null) Route.Login else Route.Navigable
        navController.navigate(destination) {
            popUpTo(navController.graph.id) { inclusive = true }
            launchSingleTop = true
        }
    }

    NavHost(
        modifier = modifier,
        navController = navController,
        startDestination = if (authState.session == null) Route.Login else Route.Navigable,
    ) {
        composable<Route.Login> {
            LoginRoute(initialError = authState.errorMessage)
        }
        composable<Route.Navigable> {
            NavigableRoute(
                onLoggedOut = {
                    navController.navigate(Route.Login) {
                        popUpTo<Route.Navigable> { inclusive = true }
                    }
                },
            )
        }
    }
}
