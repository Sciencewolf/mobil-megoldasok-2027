package hu.unideb.inf.habittracker

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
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

// A composable függvény a felület egy darabját írja le. A neve nagybetűs főnév.
@Composable
fun HabitScreen(modifier: Modifier = Modifier) {
    // A val értéke nem változtatható meg. Alapból mindig val-t használunk.
    val userName = "Anna"

    val water = Habit(name = "Igyál meg 2 liter vizet", isDone = true)
    val reading = Habit(name = "Olvass 20 percet", isDone = false)
    val walking = Habit(name = "Sétálj egyet", isDone = false)

    // A Column egymás alá rendezi az elemeit.
    Column(modifier = modifier.padding(16.dp)) {
        Text(text = "Szokáskövető", fontSize = 28.sp)
        // Szövegsablon: a $ jel után álló változó értéke bekerül a szövegbe.
        Text(text = "Szia, $userName!")
        Text(text = water.name)
        Text(text = reading.name)
        Text(text = walking.name)
    }
}

@Preview(showBackground = true)
@Composable
fun HabitScreenPreview() {
    HabitTrackerTheme {
        HabitScreen()
    }
}
