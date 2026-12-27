package hu.unideb.inf.habittracker.ui

import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Card
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import hu.unideb.inf.habittracker.Habit
import hu.unideb.inf.habittracker.ui.theme.HabitTrackerTheme

// DRY elv: a kártya kinézetét egyetlen helyen írjuk le, és többször felhasználjuk.
// Ha változtatni kell rajta, elég itt módosítani.
@Composable
fun HabitCard(habit: Habit, modifier: Modifier = Modifier) {
    val mark = if (habit.isDone) "✅" else "⬜"

    Card(modifier = modifier) {
        Text(
            text = "$mark ${habit.name}",
            modifier = Modifier.padding(16.dp)
        )
    }
}

@Preview
@Composable
fun HabitCardPreview() {
    HabitTrackerTheme {
        HabitCard(habit = Habit(name = "Olvass 20 percet", isDone = false))
    }
}
