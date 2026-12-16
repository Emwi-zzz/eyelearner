package amu.wmi.eyelearner.app.presentation

import amu.wmi.eyelearner.app.story.domain.model.Resource


class ResourceNavigator(
    private val storyId: String,
    private val onOpenTask: (taskId: String) -> Unit,
) {

    fun handleIntent(intent: ResourceIntent) {

        when (intent) {
            is ResourceIntent.Click -> {
                val (index, buttonType) = intent


                if (buttonType == Resource.ButtonType.OPEN_TASK) {
                    //                    Get task ID based on resource ID as the resource wil be accesbile here
                    onOpenTask("")
                }
            }


            is ResourceIntent.Input -> {
                val (index, value) = intent
                //                handleInput(index, value)
            }
        }
    }

}
sealed interface ResourceIntent {
    data class Click(val index: Int, val buttonType: Resource.ButtonType) : ResourceIntent

    data class Input(val index: Int, val value: String) : ResourceIntent
}

