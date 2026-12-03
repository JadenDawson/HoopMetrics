# Hooptistics

Hooptistics is a console-based Java application that helps basketball coaches and trainers manage team rosters, record game statistics, run tryout lines, and undo recent actions.

## Project Structure

All classes live under the `org.csu.cpsc.hooptistics` package:

* `Main.java` — Interactive console menu and user input loop.
* `HooptisticsManager.java` — Core manager holding the collections (`List`, `Map`, `Queue`, `Stack`), custom insertion sort, and action handlers.
* `Player.java` — Models a team player with ID, name, position, jersey number, and active status.
* `GameStats.java` — Models a single-game performance (`Comparable<GameStats>`) with composite performance scoring and double-double detection.
* `Prospect.java` — Models a tryout candidate with name, position, vertical leap, and athletic readiness tier.
* `ActionCommand.java` — Records recent actions so they can be reversed from the undo stack.

## Requirements

* Java 17 or higher (uses switch expressions)
* A terminal or IDE (such as VS Code or IntelliJ IDEA)

## How to Compile and Run

From your project root directory (assuming your source files are under `src/main/java`):

1. **Compile:**
   ```bash
   javac -d out src/main/java/org/csu/cpsc/hooptistics/*.java
