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
import amu.wmi.eyelearner.app.theme.MenuCreature
import androidx.compose.foundation.layout.Box
import amu.wmi.eyelearner.app.home.HomeIntent
import amu.wmi.eyelearner.app.home.HomeViewModel
import androidx.navigation.NavHost
import amu.wmi.eyelearner.app.navigation.Route
import amu.wmi.eyelearner.app.navigation.StoryDetails
import amu.wmi.eyelearner.app.navigation.TaskDetails
import amu.wmi.eyelearner.app.auth.presentation.login.LoginRoute
import amu.wmi.eyelearner.app.auth.presentation.profile.ProfileRoute
import amu.wmi.eyelearner.app.auth.presentation.profile.ProfileRoute
import amu.wmi.eyelearner.app.stories.StoryDetailsRoute

import amu.wmi.eyelearner.app.auth.presentation.profile.ProfileViewModel
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import amu.wmi.eyelearner.app.auth.presentation.profile.ProfileIntent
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
import androidx.compose.foundation.layout.padding
import amu.wmi.eyelearner.app.auth.presentation.profile.ProfileRoute
import amu.wmi.eyelearner.app.home.HomeRoute
import amu.wmi.eyelearner.app.stories.MyStoriesRoute
import amu.wmi.eyelearner.app.stories.SearchStoriesRoute
import amu.wmi.eyelearner.app.stories.StoryDetailsRoute
import amu.wmi.eyelearner.app.stories.TaskRoute
import amu.wmi.eyelearner.app.theme.MenuCreature
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.toRoute
import org.koin.compose.viewmodel.koinViewModel
import androidx.compose.foundation.layout.PaddingValues
import androidx.navigation.NavDestination.Companion.hasRoute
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

    val navData = remember(innerNavController) {
        NavigationData(
            onHome        = { innerNavController.navigate(Route.Home) },
            onSearchStory = { innerNavController.navigate(Route.SearchStories) },
            onMyStories   = { innerNavController.navigate(Route.MyStories) },
            onCalendar    = { innerNavController.navigate(Route.Calendar) },
            onSettings    = { /* TODO */ },
            onProfile     = { innerNavController.navigate(Route.Profile) },
            onLoggedOut   = { navigableViewModel.handleIntent(NavigableIntent.Logout) },
            profileName   = "",
            profileAvatarUrl = "",
        )
    }

    val entry by innerNavController.currentBackStackEntryAsState()
    val openMenu = menuTypeOf(entry)

    NavigableScreen(
        navData = navData,
        userName = state.user.userName,
        openMenu = openMenu
    ) { padding ->
        NavHost(
            navController = innerNavController,
            startDestination = Route.Home,
            modifier = Modifier.padding(padding),
        ) {
            composable<Route.Home> {
                HomeRoute()
            }
            composable<Route.SearchStories> {
                SearchStoriesRoute(
                    onOpenStory = { id -> innerNavController.navigate(StoryDetails(id)) },
                )
            }
            composable<Route.MyStories> {
                MyStoriesRoute(
                    onOpenStory = { id -> innerNavController.navigate(StoryDetails(id)) },
                )
            }
            composable<Route.Profile> {
                ProfileRoute()
            }
            composable<Route.Calendar> {
                amu.wmi.eyelearner.app.calendar.CalendarRoute()
            }
            composable<StoryDetails> { entry ->
                val route = entry.toRoute<StoryDetails>()
                StoryDetailsRoute(
                    storyId = route.storyId,
                    onOpenTask = { sid, tid -> innerNavController.navigate(TaskDetails(sid, tid)) },
                    onBack = { innerNavController.popBackStack() },
                )
            }
            composable<TaskDetails> { entry ->
                val route = entry.toRoute<TaskDetails>()
                TaskRoute(
                    storyId = route.storyId,
                    taskId = route.taskId,
                    onBack = { innerNavController.popBackStack() },
                )
            }
        }
    }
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
