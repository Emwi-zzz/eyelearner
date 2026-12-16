package amu.wmi.eyelearner.app.navigable

import amu.wmi.eyelearner.app.auth.presentation.profile.ProfileViewModel
import amu.wmi.eyelearner.app.calendar.CalendarViewModel
import amu.wmi.eyelearner.app.home.HomeViewModel
import amu.wmi.eyelearner.app.story.MyStoriesViewModel
import amu.wmi.eyelearner.app.story.SearchStoriesViewModel
import amu.wmi.eyelearner.app.story.StoryViewModel
import amu.wmi.eyelearner.app.task.TaskViewModel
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
