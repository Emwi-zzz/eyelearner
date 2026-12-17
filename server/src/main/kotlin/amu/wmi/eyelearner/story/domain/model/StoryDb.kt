package amu.wmi.eyelearner.story.domain.model

import amu.wmi.eyelearner.story.dto.StoryDto


data class StoryDb(
    val id: String = "",
    val name: String,
    val authors: String,
    val semester: String,
    val color: String,
    val category: String = "Kurs",

)



