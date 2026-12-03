package org.csu.cpsc.hooptistics;

import java.util.List;
import java.util.Scanner;

/**
 * Console entry point for the Hooptistics basketball management application,
 * providing an interactive text menu for roster, stats, tryout queue, and undo operations.
 */
public class Main {

    /**
     * Launches the interactive console loop and dispatches menu selections ({@code 0}–{@code 9})
     * to {@link HooptisticsManager}.
     *
     * @param args command-line arguments (not used)
     */
    public static void main(String[] args) {
        HooptisticsManager manager = new HooptisticsManager();
        Scanner scanner = new Scanner(System.in);
        boolean running = true;

        System.out.println("=== Welcome to Hooptistics ===");

        while (running) {
            printMenu();
            System.out.print("Choose an option: ");
            String choice = scanner.nextLine().trim();

            switch (choice) {
                case "1" -> {
                    System.out.print("Player ID: ");
                    String id = scanner.nextLine().trim();
                    System.out.print("Name: ");
                    String name = scanner.nextLine().trim();
                    System.out.print("Position (PG/SG/SF/PF/C): ");
                    String pos = scanner.nextLine().trim();
                    System.out.print("Jersey #: ");
                    int jersey = Integer.parseInt(scanner.nextLine().trim());

                    if (manager.registerPlayer(id, name, pos, jersey)) {
                        System.out.println("Player registered.");
                    } else {
                        System.out.println("Could not register player (ID may already exist or be blank).");
                    }
                }
                case "2" -> {
                    System.out.print("Enter Player ID to look up: ");
                    String id = scanner.nextLine().trim();
                    Player found = manager.findPlayerById(id);
                    System.out.println(found != null ? found : "Player not found.");
                }
                case "3" -> {
                    List<Player> roster = manager.getRoster();
                    if (roster.isEmpty()) {
                        System.out.println("Roster is empty.");
                    } else {
                        System.out.println("--- Team Roster ---");
                        for (Player p : roster) {
                            System.out.println(p);
                        }
                    }
                }
                case "4" -> {
                    System.out.print("Player ID: ");
                    String id = scanner.nextLine().trim();
                    System.out.print("Opponent: ");
                    String opp = scanner.nextLine().trim();
                    System.out.print("Points: ");
                    int pts = Integer.parseInt(scanner.nextLine().trim());
                    System.out.print("Rebounds: ");
                    int reb = Integer.parseInt(scanner.nextLine().trim());
                    System.out.print("Assists: ");
                    int ast = Integer.parseInt(scanner.nextLine().trim());

                    if (manager.logGameStats(id, opp, pts, reb, ast)) {
                        System.out.println("Game stats logged.");
                    } else {
                        System.out.println("Player ID not found. Register the player first.");
                    }
                }
                case "5" -> {
                    List<GameStats> sorted = manager.customSortStats();
                    if (sorted.isEmpty()) {
                        System.out.println("No game stats recorded yet.");
                    } else {
                        System.out.println("--- Stats Ranked (Highest to Lowest) ---");
                        for (int i = 0; i < sorted.size(); i++) {
                            System.out.println((i + 1) + ". " + sorted.get(i));
                        }
                        System.out.println("Top Performer: " + manager.getTopPerformer());
                    }
                }
                case "6" -> {
                    System.out.print("Prospect Name: ");
                    String name = scanner.nextLine().trim();
                    System.out.print("Position: ");
                    String pos = scanner.nextLine().trim();
                    System.out.print("Vertical Leap (inches): ");
                    double vert = Double.parseDouble(scanner.nextLine().trim());
                    manager.enqueueProspect(name, pos, vert);
                    System.out.println("Prospect added to tryout queue.");
                }
                case "7" -> {
                    Prospect next = manager.processNextProspect();
                    System.out.println(next != null ? "Now evaluating: " + next : "Tryout queue is empty.");
                }
                case "8" -> {
                    List<Prospect> queue = manager.viewTryoutQueue();
                    if (queue.isEmpty()) {
                        System.out.println("No prospects waiting in line.");
                    } else {
                        System.out.println("--- Tryout Waitlist ---");
                        for (Prospect pr : queue) {
                            System.out.println(pr);
                        }
                    }
                }
                case "9" -> System.out.println(manager.undoLastAction());
                case "0" -> {
                    running = false;
                    System.out.println("Exiting Hooptistics. Good luck with the season!");
                }
                default -> System.out.println("Invalid option. Try again.");
            }
            System.out.println();
        }
        scanner.close();
    }

    /**
     * Prints the available console menu options to standard output.
     */
    private static void printMenu() {
        System.out.println("1. Register Player");
        System.out.println("2. Find Player by ID");
        System.out.println("3. Display Roster");
        System.out.println("4. Log Game Stats");
        System.out.println("5. View Sorted Stats & Top Performer");
        System.out.println("6. Add Prospect to Tryout Queue");
        System.out.println("7. Process Next Prospect in Queue");
        System.out.println("8. View Tryout Queue");
        System.out.println("9. Undo Last Action");
        System.out.println("0. Exit");
    }
}
