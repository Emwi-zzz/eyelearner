package amu.wmi.eyelearner.app.presentation

import amu.wmi.eyelearner.common.Resource


class ResourceNavigator(
    private val storyId: String,
    private val onOpenTask: (taskId: String) -> Unit,
) {

    fun handleIntent(intent: ResourceIntent) {

        when (intent) {
            is ResourceIntent.Interaction -> {
                val (index, buttonType, value) = intent


                if (buttonType == Resource.ButtonType.OPEN_TASK)
                    onOpenTask(value)

            }
        }
    }

}
sealed interface ResourceIntent {
    data class Interaction(val index: Int, val buttonType: Resource.ButtonType, val value : String) : ResourceIntent
}

