package amu.wmi.eyelearner.app.presentation.home

//region imports
import androidx.compose.runtime.Composable
import org.koin.compose.viewmodel.koinViewModel

//my imports

//import amu.wmi.eyelearner.app.home.HomeScreenState

//endregion



@Composable
fun HomeRoute(viewModel: HomeViewModel = koinViewModel()){
//    val state by viewModel.state.collectAsState()

    HomeScreen(
//        state = state,
//        onIntent = viewModel::handleIntent
    )
}


@Composable
fun HomeScreen(
//    state: HomeScreenState,
//   onIntent: (HomeIntent) -> Unit
) {

}



