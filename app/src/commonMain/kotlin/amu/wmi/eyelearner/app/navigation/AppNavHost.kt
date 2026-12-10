package amu.wmi.eyelearner.app.navigation

import amu.wmi.eyelearner.app.auth.presentation.login.LoginRoute

import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import amu.wmi.eyelearner.app.navigable.NavigableRoute

@Composable
fun AppNavHost(
    modifier: Modifier = Modifier,
    navController: NavHostController = rememberNavController(),
    startDestination: Route = Route.Login,
) {
    NavHost(modifier = modifier, navController = navController, startDestination = startDestination,) {
        composable<Route.Login> {
            LoginRoute(onLoginSuccess = { navController.navigate(Route.Navigable) { popUpTo<Route.Login> { inclusive = true } }}) }

        composable<Route.Navigable> {
            NavigableRoute(onLoggedOut = { navController.navigate(Route.Login) { popUpTo<Route.Navigable> { inclusive = true } } }) }
    }
}