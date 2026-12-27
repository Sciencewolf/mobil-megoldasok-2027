package hu.unideb.inf.habittracker.ui

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import hu.unideb.inf.habittracker.Habit
import hu.unideb.inf.habittracker.addHabit
import hu.unideb.inf.habittracker.toggleHabit
import hu.unideb.inf.habittracker.ui.theme.HabitTrackerTheme

val sampleHabits = listOf(
    Habit(id = 1, name = "Igyál meg 2 liter vizet", isDone = true),
    Habit(id = 2, name = "Olvass 20 percet", isDone = false),
    Habit(id = 3, name = "Sétálj egyet", isDone = false)
)

// Állapotot tároló rész: itt él a lista, és csak itt változhat meg.
// Elforgatáskor a lista még visszaáll az eredetire. Ezt az 5. órán a ViewModel oldja meg.
@Composable
fun HabitTrackerApp(modifier: Modifier = Modifier) {
    var habits by remember { mutableStateOf(sampleHabits) }

    HabitScreen(
        habits = habits,
        onToggleHabit = { id -> habits = toggleHabit(habits, id) },
        onAddHabit = { name -> habits = addHabit(habits, name) },
        modifier = modifier
    )
}

// Állapot nélküli rész: csak megjelenít. Egyirányú adatfolyam:
// az adat lefelé érkezik (habits), az események felfelé mennek (onToggleHabit, onAddHabit).
@Composable
fun HabitScreen(
    habits: List<Habit>,
    onToggleHabit: (Int) -> Unit,
    onAddHabit: (String) -> Unit,
    modifier: Modifier = Modifier
) {
    Column(
        modifier = modifier.padding(16.dp),
        // Egységes, 12 dp-s térköz az elemek között.
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        Text(
            text = "Szokáskövető",
            style = MaterialTheme.typography.headlineMedium
        )
        // A számokat a listából számoljuk, így nem térhetnek el a valóságtól.
        SummaryCard(
            doneCount = habits.count { habit -> habit.isDone },
            totalCount = habits.size
        )
        AddHabitForm(onAdd = onAddHabit)
        // A LazyColumn görgethető, és csak a képernyőn látható elemeket rajzolja ki.
        LazyColumn(verticalArrangement = Arrangement.spacedBy(12.dp)) {
            // A key alapján a Compose akkor is felismeri az elemet, ha a lista megváltozik.
            items(habits, key = { habit -> habit.id }) { habit ->
                HabitCard(
                    habit = habit,
                    onToggle = { onToggleHabit(habit.id) }
                )
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
fun HabitScreenPreview() {
    HabitTrackerTheme {
        HabitScreen(
            habits = sampleHabits,
            onToggleHabit = {},
            onAddHabit = {}
        )
    }
}

// Mivel a HabitScreen állapot nélküli, az üres lista előnézete is egyszerűen elkészíthető.
@Preview(showBackground = true)
@Composable
fun HabitScreenEmptyPreview() {
    HabitTrackerTheme {
        HabitScreen(
            habits = emptyList(),
            onToggleHabit = {},
            onAddHabit = {}
        )
    }
}
