# 🎄 Advent of Code 2026 - Day 2: Fulminating Farmland

Ez a repository az **Advent of Code 2026 - 2. nap** feladatainak saját, Kotlin nyelven készített megoldásait tartalmazza.

A feladat két részből állt, amelyek során egy robot útvonalát kellett megtervezni egy ismétlődő, hat színből álló útvonalon.

## ⭐ Első rész

Az első részben a megadott utasításokat kellett végrehajtani a kapott sorrendben. A robot mindig előrefelé haladt a következő, utasításban megadott színű állomásig.

A feladat végén össze kellett adni a robot által megtett lépések számát.

## ⭐⭐ Második rész

A második részben már nem kellett követni az eredeti utasítások sorrendjét. Ehelyett minden lépésnél azt a még fel nem használt színt kellett kiválasztani, amelynek eléréséhez a robotnak a legtöbbet kellett előrefelé haladnia.

Minden utasítást pontosan egyszer kellett felhasználni, majd össze kellett adni a megtett lépések számát.

---

## 🛠 Megoldás

A projekt Kotlin nyelven készült.

A teljes forráskód a `src/main/kotlin` mappában található.

A megoldás főbb lépései:

- Beolvassa a bemeneti fájlban található utasításokat.
- A robot útvonalát egy `String` segítségével tárolja (`roygbv`).
- Az első részben az utasítások sorrendjében halad végig az útvonalon.
- A második részben `MutableMap` segítségével megszámolja az egyes színek előfordulásait.
- Minden lépésnél megkeresi a még elérhető színek közül a legtávolabbi állomást.
- Frissíti a robot pozícióját, és összesíti a megtett távolságot.

A saját Advent of Code input fájlomat **nem** tartalmazza a repository.

---

## 🚀 Futtatás

A program a `main()` függvényből indítható.

A bemeneti fájl elérési útvonala:

```text
src/main/resources/input.txt
```

A fájlt a saját Advent of Code inputoddal kell feltölteni a program futtatása előtt.

---

## 📝 Megjegyzések

A feladat két része külön commitként került a repository-ba:

- `Advent of Code 2026 - Day2/1`
- `Advent of Code 2026 - Day2/2`

Ez lehetővé teszi a megoldás fejlődésének és a két rész közötti változtatásoknak a nyomon követését.

---

## 🎄 Advent of Code

További információk és a feladatok az Advent of Code hivatalos oldalán:

[Advent of Code - Day 2: Fulminating Farmland](https://adventofcode.com/2026/day/2)