package hu.unideb.inf.habittracker.ui

import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Card
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import hu.unideb.inf.habittracker.Habit
import hu.unideb.inf.habittracker.ui.theme.HabitTrackerTheme

// DRY elv: a kártya kinézetét egyetlen helyen írjuk le, és többször felhasználjuk.
// Ha változtatni kell rajta, elég itt módosítani.
@Composable
fun HabitCard(habit: Habit, modifier: Modifier = Modifier) {
    Card(modifier = modifier.fillMaxWidth()) {
        // A Row egymás mellé rendezi az elemeit.
        Row(
            modifier = Modifier.padding(16.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text(
                text = habit.name,
                style = MaterialTheme.typography.titleMedium,
                // A weight miatt a név kitölti a maradék helyet, a jel a jobb szélre kerül.
                modifier = Modifier.weight(1f)
            )
            Text(text = if (habit.isDone) "✅" else "⬜")
        }
    }
}

@Preview
@Composable
fun HabitCardPreview() {
    HabitTrackerTheme {
        HabitCard(habit = Habit(name = "Olvass 20 percet", isDone = false))
    }
}
