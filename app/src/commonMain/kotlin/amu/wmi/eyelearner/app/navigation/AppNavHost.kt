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
import amu.wmi.eyelearner.app.home.HomeRoute
import amu.wmi.eyelearner.app.stories.MyStoriesRoute
import amu.wmi.eyelearner.app.stories.MyStoriesScreen
import amu.wmi.eyelearner.app.stories.SearchStoriesRoute
import amu.wmi.eyelearner.app.stories.MyStoriesScreen
import androidx.navigation.toRoute
import amu.wmi.eyelearner.app.stories.TaskRoute


@Composable
fun AppNavHost(
    modifier: Modifier = Modifier,
    navController: NavHostController = rememberNavController(),
    startDestination: Route = Route.Login,
) {
    NavHost(modifier = modifier, navController = navController, startDestination = startDestination) {


        val navData: NavigationData = NavigationData(
            onHome = { navController.navigate(Route.Home) },
            onSearchStory = { navController.navigate(Route.SearchStories) },
            onMyStories = { navController.navigate(Route.MyStories) },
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
                onLoggedOut = {
                    navController.navigate(Route.Login) {
                        popUpTo(Route.Home) { inclusive = true }
                    }
                }
            )
        }

        composable<Route.SearchStories> {
            SearchStoriesRoute(
                navData = navData,
                onOpenStory = { storyId ->
                    navController.navigate(StoryDetails(storyId))
                },
                onLoggedOut = {
                    navController.navigate(Route.Login) {
                        popUpTo(Route.Home) { inclusive = true }
                    }
                }
            )
        }

        composable<Route.MyStories> {
            MyStoriesRoute(
                navData = navData,
                onOpenStory = { storyId ->
                    navController.navigate(StoryDetails(storyId))
                },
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
                }
            )
        }

        composable<TaskDetails> { backStackEntry ->
            val route = backStackEntry.toRoute<TaskDetails>()

            TaskRoute(
                storyId = route.storyId,
                navData=navData,
                taskId = route.taskId,
                onBack = {navController.popBackStack()}
            )

        }
        composable<StoryDetails> { backStackEntry ->
            val route = backStackEntry.toRoute<StoryDetails>()

            StoryDetailsRoute(
                storyId = route.storyId,
                navData = navData,
                onOpenTask = { storyId,taskId ->
                    navController.navigate(TaskDetails(storyId,taskId))
                },
                onBack = { navController.popBackStack() }
            )
        }
    }
}