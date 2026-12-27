package hu.unideb.inf.habittracker

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import hu.unideb.inf.habittracker.ui.HabitCard
import hu.unideb.inf.habittracker.ui.theme.HabitTrackerTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            HabitTrackerTheme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    // Az innerPadding miatt a tartalom nem csúszik a rendszersávok alá.
                    HabitScreen(modifier = Modifier.padding(innerPadding))
                }
            }
        }
    }
}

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
