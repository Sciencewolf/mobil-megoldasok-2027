# Szokáskövető (HabitTracker)

A Mobil megoldások pilot Kotlin csoport mintaprojektje. Egyetlen alkalmazás, amely óráról órára bővül.

## Órák

| Óra | Kiinduló állapot | Végállapot | Mi készül el? |
|---|---|---|---|
| 1. | `ora-01-start` | `ora-01-vege` | Statikus képernyő, Kotlin alapok |
| 2. | `ora-02-start` | `ora-02-vege` | Újrahasználható kártyák, Material 3 téma |
| 3. | `ora-03-start` | `ora-03-vege` | Szokások listázása, kipipálása, hozzáadása |

Minden óra az előző végállapotából indul, és minden lépés külön commit.

## Ugrás egy óra állapotára

Lépések listázása: `git log --oneline`

Saját munka indítása az 1. óra elejéről: `git switch -c sajat-ora-01 ora-01-start`

Vissza a legfrissebb állapotra: `git switch main`

## Futtatás

Nyisd meg a `HabitTracker` mappát Android Studióban, várd meg a Gradle-szinkronizálást, majd indítsd el az appot emulátoron vagy telefonon (legalább Android 11).
