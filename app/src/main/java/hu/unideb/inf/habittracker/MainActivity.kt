package hu.unideb.inf.habittracker

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.ui.Modifier
import hu.unideb.inf.habittracker.ui.HabitTrackerApp
import hu.unideb.inf.habittracker.ui.theme.HabitTrackerTheme

// Single Responsibility: az Activity csak elindítja a felületet,
// a képernyő tartalmáért a HabitTrackerApp felel.
class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            HabitTrackerTheme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    // Az innerPadding miatt a tartalom nem csúszik a rendszersávok alá.
                    HabitTrackerApp(modifier = Modifier.padding(innerPadding))
                }
            }
        }
    }
}
