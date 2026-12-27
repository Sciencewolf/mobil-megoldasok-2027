package hu.unideb.inf.habittracker.ui

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import hu.unideb.inf.habittracker.Habit
import hu.unideb.inf.habittracker.ui.theme.HabitTrackerTheme

// A képernyő kisebb, újrahasználható komponensekből épül fel.
@Composable
fun HabitScreen(modifier: Modifier = Modifier) {
    val userName = "Anna"

    val water = Habit(name = "Igyál meg 2 liter vizet", isDone = true)
    val reading = Habit(name = "Olvass 20 percet", isDone = false)
    val walking = Habit(name = "Sétálj egyet", isDone = false)

    Column(
        modifier = modifier.padding(16.dp),
        // Egységes, 12 dp-s térköz az elemek között.
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        // A betűméretet nem kézzel adjuk meg, hanem a Material 3 téma stílusaiból választunk.
        Text(
            text = "Szokáskövető",
            style = MaterialTheme.typography.headlineMedium
        )
        Text(text = "Szia, $userName!")
        // A számokat most még kézzel írjuk be. A 3. órán a listából számoljuk ki őket.
        SummaryCard(doneCount = 1, totalCount = 3)
        HabitCard(habit = water)
        HabitCard(habit = reading)
        HabitCard(habit = walking)
    }
}

@Preview(showBackground = true)
@Composable
fun HabitScreenPreview() {
    HabitTrackerTheme {
        HabitScreen()
    }
}
