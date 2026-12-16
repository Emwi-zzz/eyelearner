package amu.wmi.eyelearner.app.navigable


import amu.wmi.eyelearner.app.navigation.GenericMenu
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import org.koin.compose.viewmodel.koinViewModel
import androidx.compose.ui.BiasAlignment

//my imports

import amu.wmi.eyelearner.app.navigation.NavigationData
import amu.wmi.eyelearner.app.navigation.MenuType
import androidx.compose.foundation.layout.Box
import amu.wmi.eyelearner.app.navigation.Route
import amu.wmi.eyelearner.app.auth.presentation.profile.ProfileRoute

import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import amu.wmi.eyelearner.app.home.HomeRoute
import amu.wmi.eyelearner.app.repository.resource.ResourceNavigator
import amu.wmi.eyelearner.app.story.MyStoriesRoute
import amu.wmi.eyelearner.app.story.SearchStoriesRoute
import amu.wmi.eyelearner.app.story.StoryRoute
import amu.wmi.eyelearner.app.task.TaskRoute
import androidx.navigation.toRoute
import androidx.compose.runtime.remember
import androidx.navigation.NavBackStackEntry
import org.koin.compose.viewmodel.koinViewModel
import amu.wmi.eyelearner.app.navigable.NavigableViewModel
import amu.wmi.eyelearner.app.navigable.NavigableIntent
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.PaddingValues
import androidx.navigation.NavDestination.Companion.hasRoute
import androidx.navigation.NavHostController
import androidx.navigation.compose.currentBackStackEntryAsState


@Composable
fun NavigableRoute(
    onLoggedOut: () -> Unit,
    navigableViewModel: NavigableViewModel = koinViewModel(),
) {
    val state by navigableViewModel.state.collectAsState()

    LaunchedEffect(state.isLoggedOut) {
        if (state.isLoggedOut) onLoggedOut()
    }

    val innerNavController = rememberNavController()

    val navData = remember(innerNavController, state.user) {
        NavigationData(
            onHome        = { innerNavController.navigate(Route.Home) },
            onSearchStory = { innerNavController.navigate(Route.SearchStories) },
            onMyStories   = { innerNavController.navigate(Route.MyStories) },
            onCalendar    = { innerNavController.navigate(Route.Calendar) },
            onSettings    = { /* TODO */ },
            onProfile     = { innerNavController.navigate(Route.Profile) },
            onLoggedOut   = { navigableViewModel.handleIntent(NavigableIntent.Logout) },
            profileName = state.user.name,
            profileAvatarUrl = state.user.avatarUrl.orEmpty(),
        )
    }

    val entry by innerNavController.currentBackStackEntryAsState()
    val openMenu = menuTypeOf(entry)



    NavigableScreen(
        navData = navData,
        userName = state.user.name,
        openMenu = openMenu
    ) { padding ->
        NavHost(
            navController = innerNavController,
            startDestination = Route.Home,
            modifier = Modifier.padding(padding),
        ) {
            composable<Route.Home> { HomeRoute() }

            composable<Route.Profile> { ProfileRoute() }

            composable<Route.SearchStories> {
                SearchStoriesRoute(
                    onOpenStory = { id -> innerNavController.navigate(Route.Story(id)) },
                )
            }

            composable<Route.MyStories> {
                MyStoriesRoute(
                    onOpenStory = { id -> innerNavController.navigate(Route.Story(id)) },
                )
            }

            composable<Route.Profile> {
                ProfileRoute()
            }

            composable<Route.Calendar> {
                amu.wmi.eyelearner.app.calendar.CalendarRoute()
            }

//          Resource navigation
            composable<Route.Story> { entry ->
                val route = entry.toRoute<Route.Story>()
                StoryRoute(
                    storyId = route.storyId,
                    onBack = { innerNavController.popBackStack() },
                    rememberResourceNavigator(route.storyId, innerNavController)::handleIntent,
                )
            }

            composable<Route.Task> { entry ->
                val route = entry.toRoute<Route.Task>()
                TaskRoute(
                    storyId = route.storyId,
                    taskId = route.taskId,
                    onBack = { innerNavController.popBackStack() },
                    rememberResourceNavigator(route.storyId, innerNavController)::handleIntent,
                )
            }

        }
    }
}
@Composable
private fun rememberResourceNavigator(
    storyId: String,
    navController: NavHostController,
): ResourceNavigator = remember(navController, storyId) {
    ResourceNavigator(
        storyId,
        onOpenTask = { taskId ->
            navController.navigate(Route.Task(storyId, taskId))
        },
    )
}



@Composable
fun NavigableScreen(
    navData: NavigationData,
    userName: String,
    openMenu: MenuType,
    content: @Composable (PaddingValues) -> Unit,
) {
    Box(modifier = Modifier.fillMaxSize()) {
        GenericMenu(
            navData = navData,
            openedMenu = openMenu,
            userName = userName,
        ) {
            content(PaddingValues.Zero)
        }
    }
}


private fun menuTypeOf(entry: NavBackStackEntry?): MenuType {
    val dest = entry?.destination ?: return MenuType.home
    return when {
        dest.hasRoute<Route.Home>()          -> MenuType.home
        dest.hasRoute<Route.SearchStories>() -> MenuType.searchStory
        dest.hasRoute<Route.MyStories>()     -> MenuType.myStories
        dest.hasRoute<Route.Profile>()       -> MenuType.profile
        dest.hasRoute<Route.Calendar>()      -> MenuType.calendar
        else                                 -> MenuType.home
    }
}
