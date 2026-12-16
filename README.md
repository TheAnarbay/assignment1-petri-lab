# Petri Dish Simulation (Assignment 1)

## 1. About the Program
This Java console application simulates a colony of microbes living inside a fixed-capacity Petri dish. Each `Microbe` manages its own energy, size, metabolism, survival, and binary division, while `PetriDish` stores the microbes in a plain array and runs simulation ticks. During each tick, microbes consume energy to survive, divide when they have enough energy, and dead microbes can be removed from the dish.

## 2. How to Compile and Run
From the repository root, run:

```bash
javac -d out src/*.java
java -cp out Main
java -cp out PetriTests
```

## 3. Diagrams and Screenshots
- Class diagram: `docs/classes.jpeg`
- Simulation & test screenshots: `docs/screenshots/`

![Class Diagram](docs/classes.jpeg)

## 4. Reflection Questions
- **Why there are no setters for `species`, `energy`, and `generation`:** A microbe's species is fixed at birth (`final`), while `energy` and `generation` represent internal state that must only change through controlled lifecycle actions (`eat`, `live`, `divide`) so outside code cannot break invariants.
- **Why `tick()` saves `int before = count;` before the loops:** New daughter microbes born during `divide()` are added to the end of the array, increasing `count`. Using `before` ensures that newborn microbes do not immediately live or divide again within the same tick.
- **A bug encountered and how it was fixed:** In `PetriDish`, missing array indexing in `feedAll` (`slots[].eat(portion)`) and a typo in `removeDead` (`int i = o`) caused compilation errors. Fixing them to `slots[i].eat(portion)` and `int i = 0` resolved the issue and allowed the simulation to run cleanly.

## 5. AI Usage Disclosure
- **Tool:** AI
- **Purpose:** Used for learning OOP/Java concepts, understanding Git errors, and checking grammar in documentation.