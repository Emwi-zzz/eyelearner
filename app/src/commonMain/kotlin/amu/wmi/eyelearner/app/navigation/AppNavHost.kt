package amu.wmi.eyelearner.app.navigation

import amu.wmi.eyelearner.app.auth.presentation.login.LoginRoute
import amu.wmi.eyelearner.app.auth.presentation.profile.ProfileRoute
import amu.wmi.eyelearner.app.auth.presentation.profile.ProfileRoute
import amu.wmi.eyelearner.app.stories.StoryDetailsRoute

import amu.wmi.eyelearner.app.auth.presentation.profile.ProfileViewModel
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import amu.wmi.eyelearner.app.navigation.NavigationData
import amu.wmi.eyelearner.app.auth.presentation.profile.ProfileIntent
import amu.wmi.eyelearner.app.home.HomeIntent
import amu.wmi.eyelearner.app.home.HomeRoute
import amu.wmi.eyelearner.app.stories.MyStoriesRoute
import amu.wmi.eyelearner.app.stories.MyStoriesScreen
import amu.wmi.eyelearner.app.stories.SearchStoriesRoute
import amu.wmi.eyelearner.app.stories.MyStoriesScreen
import androidx.navigation.toRoute
import amu.wmi.eyelearner.app.stories.TaskRoute
import androidx.navigation.compose.navigation
import androidx.compose.runtime.remember
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavBackStackEntry
import org.koin.compose.viewmodel.koinViewModel
import amu.wmi.eyelearner.app.navigable.NavigableViewModel
import amu.wmi.eyelearner.app.navigable.NavigableIntent
import amu.wmi.eyelearner.app.navigable.NavigableRoute
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue

@Composable
fun AppNavHost(
    modifier: Modifier = Modifier,
    navController: NavHostController = rememberNavController(),
    startDestination: Route = Route.Login,
) {
    NavHost(
        modifier = modifier,
        navController = navController,
        startDestination = startDestination,
    ) {
        composable<Route.Login> {
            LoginRoute(
                onLoginSuccess = {
                    navController.navigate(Route.Navigable) {
                        popUpTo<Route.Login> { inclusive = true }
                    }
                }
            )
        }

        composable<Route.Navigable> {
            NavigableRoute(
                onLoggedOut = {
                    navController.navigate(Route.Login) {
                        popUpTo<Route.Navigable> { inclusive = true }
                    }
                }
            )
        }
    }
}