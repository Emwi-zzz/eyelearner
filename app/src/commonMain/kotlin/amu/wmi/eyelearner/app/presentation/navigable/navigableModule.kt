package amu.wmi.eyelearner.app.presentation.navigable

import amu.wmi.eyelearner.app.auth.presentation.profile.ProfileViewModel
import amu.wmi.eyelearner.app.presentation.calendar.CalendarViewModel
import amu.wmi.eyelearner.app.presentation.home.HomeViewModel
import amu.wmi.eyelearner.app.story.presentation.MyStoriesViewModel
import amu.wmi.eyelearner.app.story.presentation.SearchStoriesViewModel
import amu.wmi.eyelearner.app.story.presentation.StoryViewModel
import amu.wmi.eyelearner.app.story.presentation.TaskViewModel
import org.koin.core.module.dsl.viewModelOf
import org.koin.dsl.module

val presentationModule = module {
    viewModelOf(::NavigableViewModel)
    viewModelOf(::ProfileViewModel)
    viewModelOf(::HomeViewModel)
    viewModelOf(::MyStoriesViewModel)
    viewModelOf(::SearchStoriesViewModel)
    viewModelOf(::TaskViewModel)
    viewModelOf(::StoryViewModel)
    viewModelOf(::CalendarViewModel)
}
