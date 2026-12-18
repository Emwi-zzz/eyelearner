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


                if (buttonType == Resource.ClickType.OPEN_TASK)
                    onOpenTask(value)

            }
        }
    }

}
sealed interface ResourceIntent {
    data class Interaction(val resourceId: String, val buttonType: Resource.ClickType, val value : String) : ResourceIntent
}

