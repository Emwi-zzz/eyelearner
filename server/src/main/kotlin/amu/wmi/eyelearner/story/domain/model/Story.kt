package amu.wmi.eyelearner.story.domain.model


data class Story(
    val id: String,
    val name: String,
    val authors: String,
    val semester: String,
    val color: Int,
    val category: String,

    val tasks : List<String>
)

