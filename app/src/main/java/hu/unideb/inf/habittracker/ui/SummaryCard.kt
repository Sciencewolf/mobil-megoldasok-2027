package hu.unideb.inf.habittracker.ui

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Card
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import hu.unideb.inf.habittracker.ui.theme.HabitTrackerTheme

// Single Responsibility: ez a komponens csak a napi haladást jeleníti meg.
// Nem tudja, honnan jönnek a számok, paraméterként kapja őket.
@Composable
fun SummaryCard(doneCount: Int, totalCount: Int, modifier: Modifier = Modifier) {
    // Nullával nem osztunk: ha még nincs szokás, a haladás 0.
    val progress = if (totalCount == 0) 0f else doneCount.toFloat() / totalCount

    Card(modifier = modifier.fillMaxWidth()) {
        Column(
            modifier = Modifier.padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            Text(
                text = "Mai haladás: $doneCount / $totalCount",
                style = MaterialTheme.typography.titleLarge
            )
            LinearProgressIndicator(
                progress = { progress },
                modifier = Modifier.fillMaxWidth()
            )
        }
    }
}

@Preview
@Composable
fun SummaryCardPreview() {
    HabitTrackerTheme {
        SummaryCard(doneCount = 1, totalCount = 3)
    }
}
