import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Scanner;

/**
 * Console application for the Hooptistics basketball management system,
 * supporting player registration, ID lookup, roster display, and game stat logging.
 */
public class HooptisticsApp {
    private final Map<String, Player> playerMap = new HashMap<>();
    private final List<Player> playerList = new ArrayList<>();
    private final List<GameStats> statsList = new ArrayList<>();
    private final Scanner scanner = new Scanner(System.in);

    /**
     * Launches Hooptistics, seeds sample roster players, and starts the interactive menu loop.
     *
     * @param args command-line arguments (not used)
     */
    public static void main(String[] args) {
        HooptisticsApp app = new HooptisticsApp();
        app.seedSampleData();
        app.runMenu();
    }

    /**
     * Populates the initial roster with sample players so the app can be tested immediately.
     */
    private void seedSampleData() {
        Player p1 = new Player("P001", "Jordan Vance", "PG", 3);
        Player p2 = new Player("P002", "Devon Brooks", "SG", 11);
        addPlayerInternal(p1);
        addPlayerInternal(p2);
    }

    /**
     * Adds a {@link Player} to both the ordered roster list and the ID lookup map.
     *
     * @param player the player instance to store
     */
    private void addPlayerInternal(Player player) {
        playerList.add(player);
        playerMap.put(player.getPlayerId(), player);
    }

    /**
     * Prompts the user for player details, validates that the ID is non-empty and unique,
     * and adds the new {@link Player} to the roster.
     */
    public void registerPlayer() {
        System.out.print("Enter Player ID: ");
        String playerId = scanner.nextLine().trim();

        if (playerId.isEmpty()) {
            System.out.println("Player ID cannot be empty.");
            return;
        }
        if (playerMap.containsKey(playerId)) {
            System.out.println("A player with ID '" + playerId + "' already exists.");
            return;
        }

        System.out.print("Enter Player Name: ");
        String name = scanner.nextLine().trim();

        System.out.print("Enter Position (PG/SG/SF/PF/C): ");
        String position = scanner.nextLine().trim().toUpperCase();

        int jerseyNumber = readInt("Enter Jersey Number: ");

        Player newPlayer = new Player(playerId, name, position, jerseyNumber);
        addPlayerInternal(newPlayer);
        System.out.println("Registered: " + newPlayer);
    }

    /**
     * Retrieves a registered player by their unique ID.
     *
     * @param playerId the ID to look up
     * @return the matching {@link Player}, or {@code null} if no match exists
     */
    public Player findPlayerById(String playerId) {
        return playerMap.get(playerId);
    }

    /**
     * Prints all players currently in the roster list, or a message if the roster is empty.
     */
    public void displayRoster() {
        if (playerList.isEmpty()) {
            System.out.println("Roster is currently empty.");
            return;
        }
        System.out.println("\n--- Team Roster ---");
        for (Player player : playerList) {
            System.out.println(player);
        }
    }

    /**
     * Prompts for a registered player ID, game or opponent label, points, and rebounds,
     * then records a new {@link GameStats} entry if the player exists.
     */
    public void logGameStats() {
        System.out.print("Enter Player ID: ");
        String playerId = scanner.nextLine().trim();

        Player player = findPlayerById(playerId);
        if (player == null) {
            System.out.println("No player found with ID '" + playerId + "'. Register the player first.");
            return;
        }

        System.out.print("Enter Game / Opponent Label: ");
        String gameLabel = scanner.nextLine().trim();

        int points = readInt("Enter Points: ");
        int rebounds = readInt("Enter Rebounds: ");

        GameStats entry = new GameStats(playerId, gameLabel, points, rebounds);
        statsList.add(entry);
        System.out.println("Logged stats for " + player.getName() + " -> " + entry);
    }

    /**
     * Prints all logged {@link GameStats} entries along with each player's name
     * (or {@code "Unknown"} if the player ID is not in {@code playerMap}).
     */
    private void viewAllStats() {
        if (statsList.isEmpty()) {
            System.out.println("No game stats logged yet.");
            return;
        }
        System.out.println("\n--- Logged Game Stats ---");
        for (GameStats stats : statsList) {
            Player player = findPlayerById(stats.getPlayerId());
            String playerName = (player != null) ? player.getName() : "Unknown";
            System.out.println(playerName + " | " + stats);
        }
    }

    /**
     * Runs the interactive console menu until the user selects option {@code 0} to exit,
     * then closes the {@link Scanner}.
     */
    private void runMenu() {
        boolean running = true;
        while (running) {
            printMenu();
            int choice = readInt("Select an option: ");

            switch (choice) {
                case 1 -> registerPlayer();
                case 2 -> {
                    System.out.print("Enter Player ID to search: ");
                    String id = scanner.nextLine().trim();
                    Player found = findPlayerById(id);
                    if (found != null) {
                        System.out.println("Found: " + found);
                    } else {
                        System.out.println("Player with ID '" + id + "' not found.");
                    }
                }
                case 3 -> displayRoster();
                case 4 -> logGameStats();
                case 5 -> viewAllStats();
                case 0 -> {
                    running = false;
                    System.out.println("Exiting Hooptistics. Good luck at practice!");
                }
                default -> System.out.println("Invalid option. Try again.");
            }
        }
        scanner.close();
    }

    /**
     * Displays the menu options for Hooptistics in the console.
     */
    private void printMenu() {
        System.out.println("\n=== HOOPTISTICS - MILESTONE 1 MENU ===");
        System.out.println("1. Register Player");
        System.out.println("2. Find Player by ID");
        System.out.println("3. Display Roster");
        System.out.println("4. Log Game Stats");
        System.out.println("5. View Logged Game Stats");
        System.out.println("0. Exit");
    }

    /**
     * Repeatedly prompts the user until a valid integer is entered.
     *
     * @param prompt the message displayed before reading input
     * @return the parsed integer value
     */
    private int readInt(String prompt) {
        while (true) {
            System.out.print(prompt);
            String input = scanner.nextLine().trim();
            try {
                return Integer.parseInt(input);
            } catch (NumberFormatException e) {
                System.out.println("Please enter a valid whole number.");
            }
        }
    }
}
