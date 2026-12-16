package amu.wmi.eyelearner.app.calendar

import amu.wmi.eyelearner.app.theme.LocalThemeManager
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import org.koin.compose.viewmodel.koinViewModel

@Composable
fun CalendarRoute(viewModel: CalendarViewModel = koinViewModel()) {
    val state by viewModel.state.collectAsState()
    CalendarScreen(state = state, onIntent = viewModel::handleIntent)
}

@Composable
fun CalendarScreen(state: CalendarScreenState, onIntent: (CalendarIntent) -> Unit) {
    val theme = LocalThemeManager.current
    Row(
        modifier = Modifier.fillMaxSize().padding(horizontal = 30.dp, vertical = 24.dp),
        horizontalArrangement = Arrangement.spacedBy(22.dp)
    ) {
        Column(modifier = Modifier.weight(0.32f).fillMaxHeight(), verticalArrangement = Arrangement.spacedBy(14.dp)) {
            Card(
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(24.dp),
                colors = CardDefaults.cardColors(containerColor = theme.appTheme.mainPanel_color)
            ) {
                Column(modifier = Modifier.fillMaxWidth().padding(vertical = 12.dp), horizontalAlignment = Alignment.CenterHorizontally) {
                    Text("${state.selectedDate.day}.${state.selectedDate.month.toString().padStart(2, '0')}.${state.selectedDate.year}", fontFamily = theme.appTheme.titleFontFamily, color = theme.appTheme.text_color, fontSize = 21.sp, fontWeight = FontWeight.Bold, letterSpacing = 2.sp)
                    Text(weekdayName(state.selectedDate), fontFamily = theme.appTheme.textFontFamily, color = theme.appTheme.secondaryText_color, fontSize = 12.sp, fontWeight = FontWeight.SemiBold)
                }
            }
            Column(modifier = Modifier.weight(1f).fillMaxWidth().verticalScroll(rememberScrollState()), verticalArrangement = Arrangement.spacedBy(10.dp)) {
                val selectedEvents = state.events.filter { it.date == state.selectedDate }
                if (selectedEvents.isEmpty()) {
                    Card(colors = CardDefaults.cardColors(containerColor = theme.appTheme.secondaryPanel_color), shape = RoundedCornerShape(18.dp)) {
                        Text("Brak wydarzeń w tym dniu.", fontFamily = theme.appTheme.textFontFamily, modifier = Modifier.padding(18.dp), color = theme.appTheme.secondaryText_color)
                    }
                }
                selectedEvents.forEach { event -> EventCard(event) }
            }
        }

        Column(
            modifier = Modifier.weight(0.68f).fillMaxHeight().clip(RoundedCornerShape(26.dp)).background(theme.appTheme.mainPanel_color).padding(horizontal = 20.dp, vertical = 14.dp),
            verticalArrangement = Arrangement.spacedBy(10.dp)
        ) {
            Row(modifier = Modifier.fillMaxWidth(), verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.Center) {
                Text("‹", fontFamily = theme.appTheme.titleFontFamily, modifier = Modifier.clip(CircleShape).clickable { onIntent(CalendarIntent.PreviousMonth) }.padding(horizontal = 16.dp, vertical = 2.dp), color = theme.appTheme.secondaryText_color, fontSize = 34.sp)
                Text("${monthName(state.displayedMonth)} ${state.displayedYear}", fontFamily = theme.appTheme.titleFontFamily, color = theme.appTheme.text_color, fontSize = 21.sp, fontWeight = FontWeight.Bold, letterSpacing = 2.sp)
                Text("›", fontFamily = theme.appTheme.titleFontFamily, modifier = Modifier.clip(CircleShape).clickable { onIntent(CalendarIntent.NextMonth) }.padding(horizontal = 16.dp, vertical = 2.dp), color = theme.appTheme.secondaryText_color, fontSize = 34.sp)
            }
            val weekdays = listOf("PON", "WT", "ŚR", "CZW", "PIĄT", "SOB", "NIEDZ")
            Row(modifier = Modifier.fillMaxWidth()) {
                weekdays.forEach { day ->
                    Text(day, fontFamily = theme.appTheme.textFontFamily, modifier = Modifier.weight(1f), color = theme.appTheme.tertiaryText_color, fontSize = 11.sp, fontWeight = FontWeight.Bold, textAlign = androidx.compose.ui.text.style.TextAlign.Center)
                }
            }
            Column(modifier = Modifier.weight(1f), verticalArrangement = Arrangement.spacedBy(6.dp)) {
                val offset = firstWeekdayOffset(state.displayedYear, state.displayedMonth)
                val days = daysInMonth(state.displayedYear, state.displayedMonth)
                repeat(6) { week ->
                    Row(modifier = Modifier.weight(1f), horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                        repeat(7) { weekday ->
                            val dayNumber = week * 7 + weekday - offset + 1
                            if (dayNumber in 1..days) {
                                val date = CalendarDate(state.displayedYear, state.displayedMonth, dayNumber)
                                DayCell(date, state.events.filter { it.date == date }, date == state.selectedDate, onClick = { onIntent(CalendarIntent.SelectDate(date)) }, modifier = Modifier.weight(1f).fillMaxHeight())
                            } else {
                                Box(modifier = Modifier.weight(1f).fillMaxHeight().clip(RoundedCornerShape(14.dp)).background(theme.appTheme.secondaryPanel_color))
                            }
                        }
                    }
                }
            }
        }
    }
}

@Composable
private fun DayCell(date: CalendarDate, events: List<CalendarEvent>, selected: Boolean, onClick: () -> Unit, modifier: Modifier = Modifier) {
    val theme = LocalThemeManager.current
    Column(
        modifier = modifier.clip(RoundedCornerShape(14.dp)).background(if (selected) theme.appTheme.mainPanel_color else theme.appTheme.interactiblePanel_color).clickable(onClick = onClick).padding(7.dp),
        verticalArrangement = Arrangement.spacedBy(4.dp)
    ) {
        Text(date.day.toString(), fontFamily = theme.appTheme.textFontFamily, color = if (selected) theme.appTheme.mainText_color else theme.appTheme.text_color, fontSize = 13.sp, fontWeight = if (selected) FontWeight.Bold else FontWeight.Medium)
        events.take(3).forEach { event ->
            Box(modifier = Modifier.fillMaxWidth().height(6.dp).clip(RoundedCornerShape(50)).background(parseColor(event.colorHex)))
        }
        if (events.isNotEmpty()) {
            Row(horizontalArrangement = Arrangement.spacedBy(3.dp), verticalAlignment = Alignment.CenterVertically) {
                repeat(events.size.coerceAtMost(3)) { Box(Modifier.size(6.dp).clip(CircleShape).background(theme.appTheme.secondaryText_color)) }
            }
        }
    }
}

@Composable
private fun EventCard(event: CalendarEvent) {
    val theme = LocalThemeManager.current
    Card(modifier = Modifier.fillMaxWidth(), shape = RoundedCornerShape(18.dp), colors = CardDefaults.cardColors(containerColor = theme.appTheme.secondaryPanel_color)) {
        Column(modifier = Modifier.padding(15.dp), verticalArrangement = Arrangement.spacedBy(7.dp)) {
            Text(event.title, fontFamily = theme.appTheme.titleFontFamily, color = parseColor(event.colorHex), fontSize = 16.sp, fontWeight = FontWeight.Bold)
            Text(event.description, fontFamily = theme.appTheme.textFontFamily, color = theme.appTheme.text_color, fontSize = 11.sp, lineHeight = 16.sp)
            Row {
                Text("źródło: ", fontFamily = theme.appTheme.textFontFamily, color = theme.appTheme.tertiaryText_color, fontSize = 10.sp)
                Text(event.source, fontFamily = theme.appTheme.textFontFamily, color = theme.appTheme.secondaryText_color, fontSize = 10.sp, fontWeight = FontWeight.SemiBold, maxLines = 1, overflow = TextOverflow.Ellipsis)
            }
        }
    }
}

private fun parseColor(hex: String): Color = Color(hex.removePrefix("#").toLong(16) or 0xFF000000)

private fun weekdayName(date: CalendarDate): String {
    val names = listOf("poniedziałek", "wtorek", "środa", "czwartek", "piątek", "sobota", "niedziela")
    return names[firstWeekdayOffset(date.year, date.month).let { (it + date.day - 1) % 7 }]
}
