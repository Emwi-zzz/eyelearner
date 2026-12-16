package amu.wmi.eyelearner.app.presentation.calendar

import androidx.lifecycle.ViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update

data class CalendarDate(val year: Int, val month: Int, val day: Int)

data class CalendarEvent(
    val id: Int,
    val date: CalendarDate,
    val title: String,
    val description: String,
    val source: String,
    val colorHex: String,
)

data class CalendarScreenState(
    val displayedYear: Int = 2026,
    val displayedMonth: Int = 10,
    val selectedDate: CalendarDate = CalendarDate(2026, 10, 20),
    val events: List<CalendarEvent> = emptyList(),
)

sealed interface CalendarIntent {
    data object PreviousMonth : CalendarIntent
    data object NextMonth : CalendarIntent
    data class SelectDate(val date: CalendarDate) : CalendarIntent
}

class CalendarViewModel : ViewModel() {
    private val mockEvents = listOf(
        CalendarEvent(1, CalendarDate(2026, 10, 4), "Grzybobranie", "Idziemy na grzyby na morską. Szczególnie nie jestem pewien czy jakiekolwiek grzyby są znajdowane w tym lesie, a i tak potrafię rozpoznać tylko kurki.", "Zbieranie grzybów 2026/2027", "#D4E85A"),
        CalendarEvent(2, CalendarDate(2026, 10, 11), "Obsługa myszki i klawiatury – Kolokwium", "Test bojowy z obsługi myszki, będziecie musieli przejść celeste bez śmierci, a następnie wykonać 200 kliknięć na sekundę.", "Przedmiot do uwalenia 1993/2027", "#50D58A"),
        CalendarEvent(3, CalendarDate(2026, 10, 18), "Powtórka materiału", "Przygotowanie do nadchodzącego zaliczenia i uporządkowanie notatek.", "Podstawy informatyki 2026/2027", "#50D58A"),
        CalendarEvent(4, CalendarDate(2026, 10, 20), "Grzybobranie", "Idziemy na grzyby na morską, szczególnie nie jestem pewien czy jakiekolwiek grzyby są znajdowane w tym lesie.", "Zbieranie grzybów 2026/2027", "#D4E85A"),
        CalendarEvent(5, CalendarDate(2026, 10, 20), "Obsługa myszki i klawiatury – Kolokwium", "Test bojowy z obsługi myszki i klawiatury.", "Przedmiot do uwalenia 1993/2027", "#50D58A"),
        CalendarEvent(6, CalendarDate(2026, 10, 24), "Termin oddania projektu", "Ostateczny termin przesłania projektu zespołowego.", "Projekt zespołowy 2026/2027", "#D83E78"),
        CalendarEvent(7, CalendarDate(2026, 10, 28), "Drużyna pierścienia – Wyprawa", "Zostaliśmy zrekrutowani przez tajemniczego szarego czarodzieja do wyprawy.", "Pokonywanie Saurona 3001/3021", "#D83E78"),
        CalendarEvent(8, CalendarDate(2026, 10, 28), "Egzamin 1", "Pierwszy termin egzaminu.", "Prawo w informatyce 2026/2027", "#55BDE8"),
    )

    private val _state = MutableStateFlow(CalendarScreenState(events = mockEvents))
    val state = _state.asStateFlow()

    fun handleIntent(intent: CalendarIntent) {
        when (intent) {
            CalendarIntent.PreviousMonth -> changeMonth(-1)
            CalendarIntent.NextMonth -> changeMonth(1)
            is CalendarIntent.SelectDate -> _state.update { it.copy(selectedDate = intent.date) }
        }
    }

    private fun changeMonth(delta: Int) {
        _state.update { current ->
            val newMonth = current.displayedMonth + delta
            val year = if (newMonth < 1) current.displayedYear - 1 else if (newMonth > 12) current.displayedYear + 1 else current.displayedYear
            val month = when (newMonth) { 0 -> 12; 13 -> 1; else -> newMonth }
            current.copy(displayedYear = year, displayedMonth = month)
        }
    }
}

internal fun daysInMonth(year: Int, month: Int): Int = when (month) {
    2 -> if (isLeapYear(year)) 29 else 28
    4, 6, 9, 11 -> 30
    else -> 31
}

private fun isLeapYear(year: Int) = year % 400 == 0 || (year % 4 == 0 && year % 100 != 0)

/** Monday-first offset for the first day of a month. */
internal fun firstWeekdayOffset(year: Int, month: Int): Int {
    // Gregorian calendar: Sakamoto's algorithm (Sunday = 0).
    val offsets = intArrayOf(0, 3, 2, 5, 0, 3, 5, 1, 4, 6, 2, 4)
    val adjustedYear = if (month < 3) year - 1 else year
    val sundayBased = (adjustedYear + adjustedYear / 4 - adjustedYear / 100 + adjustedYear / 400 + offsets[month - 1] + 1) % 7
    return (sundayBased + 6) % 7
}

internal fun monthName(month: Int): String = listOf(
    "", "Styczeń", "Luty", "Marzec", "Kwiecień", "Maj", "Czerwiec",
    "Lipiec", "Sierpień", "Wrzesień", "Październik", "Listopad", "Grudzień"
)[month]
