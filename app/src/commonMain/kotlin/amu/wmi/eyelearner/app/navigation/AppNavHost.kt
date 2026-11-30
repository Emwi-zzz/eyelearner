package amu.wmi.eyelearner.app.navigation

import amu.wmi.eyelearner.app.auth.presentation.login.LoginRoute
import amu.wmi.eyelearner.app.auth.presentation.profile.ProfileRoute
import amu.wmi.eyelearner.app.auth.presentation.profile.ProfileViewModel
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import amu.wmi.eyelearner.app.navigation.NavigationData
import amu.wmi.eyelearner.app.auth.presentation.profile.HomeRoute
import org.koin.compose.viewmodel.koinViewModel

@Composable
fun AppNavHost(
    modifier: Modifier = Modifier,
    navController: NavHostController = rememberNavController(),
    startDestination: Route = Route.Login,
) {
    val profileViewModel: ProfileViewModel = koinViewModel()

    NavHost(
        modifier = modifier,
        navController = navController,
        startDestination = startDestination
    ) {

        val navData: NavigationData = NavigationData(
            onHome = { navController.navigate(Route.Home) },
            onSearchStory = { println("on search my story") },
            onMyStories = { println("On my stories") },
            onCalendar = { println("On calendar") },

            onSettings = { println("on settings") },
            onProfile = { navController.navigate(Route.Profile) },
            onLoggedOut = {
                navController.navigate(Route.Login) {
                    popUpTo(Route.Home) { inclusive = true }
                }
            }
        )

        composable<Route.Login> {
            LoginRoute(
                onLoginSuccess = {
                    navController.navigate(Route.Home) {
                        popUpTo(Route.Login) { inclusive = true }
                    }
                }
            )
        }

        composable<Route.Home> {
            HomeRoute(
                navData = navData,
                viewModel = profileViewModel,
                onLoggedOut = {
                    navController.navigate(Route.Login) {
                        popUpTo(Route.Home) { inclusive = true }
                    }
                }
            )
        }

        composable<Route.Profile> {
            ProfileRoute(
                navData = navData,
                onNavigateToLogin = {
                    navController.navigate(Route.Login) {
                        popUpTo(Route.Profile) { inclusive = true }
                    }
                },
                onLoggedOut = {
                    navController.navigate(Route.Login) {
                        popUpTo(Route.Profile) { inclusive = true }
                    }
                },
                viewModel = profileViewModel
            )
        }
    }
}