package hu.unideb.inf.habittracker.ui

import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Checkbox
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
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
    // Állapot: ha megváltozik, a Compose újrarajzolja azt, ami használja (recomposition).
    // A remember miatt az érték az újrarajzolások között is megmarad.
    // Figyeld meg: a kártya átvált, de az összesítő nem, mert nem tud erről az állapotról.
    var isDone by remember { mutableStateOf(habit.isDone) }

    // A színt is a témából vesszük, így sötét módban is olvasható marad.
    val containerColor = if (isDone) {
        MaterialTheme.colorScheme.primaryContainer
    } else {
        MaterialTheme.colorScheme.surfaceVariant
    }

    Card(
        modifier = modifier.fillMaxWidth(),
        colors = CardDefaults.cardColors(containerColor = containerColor)
    ) {
        // A Row egymás mellé rendezi az elemeit.
        Row(
            modifier = Modifier.padding(16.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text(
                text = habit.name,
                style = MaterialTheme.typography.titleMedium,
                // A weight miatt a név kitölti a maradék helyet, a jelölőnégyzet a jobb szélre kerül.
                modifier = Modifier.weight(1f)
            )
            Checkbox(
                checked = isDone,
                onCheckedChange = { checked -> isDone = checked }
            )
        }
    }
}

@Preview
@Composable
fun HabitCardPreview() {
    HabitTrackerTheme {
        HabitCard(habit = Habit(id = 1, name = "Olvass 20 percet", isDone = false))
    }
}

@Preview
@Composable
fun HabitCardDonePreview() {
    HabitTrackerTheme {
        HabitCard(habit = Habit(id = 1, name = "Olvass 20 percet", isDone = true))
    }
}

@Preview
@Composable
fun HabitCardDarkPreview() {
    HabitTrackerTheme(darkTheme = true) {
        HabitCard(habit = Habit(id = 1, name = "Olvass 20 percet", isDone = true))
    }
}
