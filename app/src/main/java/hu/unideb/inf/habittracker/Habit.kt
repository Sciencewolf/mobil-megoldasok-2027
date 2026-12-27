package hu.unideb.inf.habittracker

// A data class adatok tárolására való: egy szokás neve és az, hogy ma elkészült-e.
// A felületről semmit sem tud, csak az adatot írja le.
data class Habit(
    val name: String,
    val isDone: Boolean
)
