package hu.unideb.inf.habittracker

// A data class adatok tárolására való. A felületről semmit sem tud, csak az adatot írja le.
// Az id egyértelműen azonosítja a szokást, mert két szokásnak lehet ugyanaz a neve.
data class Habit(
    val id: Int,
    val name: String,
    val isDone: Boolean

)
