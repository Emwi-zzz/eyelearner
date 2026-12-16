package amu.wmi.eyelearner.story.domain.model


data class Story(
    val id: String,
    val name: String,
    val authors: String,
    val semester: String,
    val color: String,
    val category: String = "Kurs",

)

