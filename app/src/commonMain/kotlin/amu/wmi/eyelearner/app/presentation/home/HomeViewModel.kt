package amu.wmi.eyelearner.app.presentation.home

import androidx.lifecycle.ViewModel


//data class HomeScreenState()

sealed interface HomeIntent {}

class HomeViewModel() : ViewModel() {

    init {}

    fun handleIntent(intent: HomeIntent) {}
}