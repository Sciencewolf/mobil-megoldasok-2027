package hu.unideb.inf.habittracker

// Single Responsibility: a lista módosításának logikája a felülettől külön él.
// A függvények nem a kapott listát írják át, hanem új listát adnak vissza.
// A Compose az új listából veszi észre, hogy változott az állapot.

fun toggleHabit(habits: List<Habit>, id: Int): List<Habit> {
    return habits.map { habit ->
        // A copy lemásolja az objektumot, és csak a megadott mezőt változtatja meg.
        if (habit.id == id) habit.copy(isDone = !habit.isDone) else habit
    }
}

fun addHabit(habits: List<Habit>, name: String): List<Habit> {
    // Az új azonosító eggyel nagyobb az eddigi legnagyobbnál. Üres listánál 1 lesz.
    val lastId = habits.maxOfOrNull { habit -> habit.id } ?: 0
    return habits + Habit(id = lastId + 1, name = name, isDone = false)
}
