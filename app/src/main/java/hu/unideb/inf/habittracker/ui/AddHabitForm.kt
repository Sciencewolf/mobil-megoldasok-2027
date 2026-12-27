package hu.unideb.inf.habittracker.ui

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.material3.Button
import androidx.compose.material3.OutlinedTextField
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
import hu.unideb.inf.habittracker.ui.theme.HabitTrackerTheme

// A félig beírt szöveg csak ezt az űrlapot érinti, ezért az állapota itt maradhat.
// A kész nevet az onAdd eseménnyel adja tovább.
@Composable
fun AddHabitForm(onAdd: (String) -> Unit, modifier: Modifier = Modifier) {
    var name by remember { mutableStateOf("") }

    Row(
        modifier = modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.spacedBy(8.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        OutlinedTextField(
            value = name,
            onValueChange = { newName -> name = newName },
            label = { Text("Új szokás") },
            singleLine = true,
            modifier = Modifier.weight(1f)
        )
        Button(
            onClick = {
                // A trim levágja a név elejéről és végéről a szóközöket.
                onAdd(name.trim())
                name = ""
            },
            // Üres nevű szokást nem lehet felvenni.
            enabled = name.isNotBlank()
        ) {
            Text("Hozzáadás")
        }
    }
}

@Preview(showBackground = true)
@Composable
fun AddHabitFormPreview() {
    HabitTrackerTheme {
        AddHabitForm(onAdd = {})
    }
}
