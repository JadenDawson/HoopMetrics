package org.csu.cpsc.hooptistics;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.Queue;
import java.util.Stack;

/**
 * Central service manager for Hooptistics, coordinating roster storage
 * ({@link List} and {@link Map}), box score tracking with custom sorting,
 * a FIFO tryout {@link Queue}, and a LIFO undo {@link Stack}.
 */
public class HooptisticsManager {
    private final List<Player> playerList = new ArrayList<>();
    private final Map<String, Player> playerMap = new HashMap<>();
    private final List<GameStats> statsList = new ArrayList<>();
    private final Queue<Prospect> tryoutQueue = new LinkedList<>();
    private final Stack<ActionCommand> undoStack = new Stack<>();

    /**
     * Registers a new player onto the roster and records the action on the undo stack.
     * Fails if {@code id} is {@code null}, blank, or already assigned to another player.
     *
     * @param id           the unique player ID
     * @param name         the player's name
     * @param position     the player's court position
     * @param jerseyNumber the player's jersey number
     * @return {@code true} if the player was registered; {@code false} if the ID is invalid or duplicate
     */
    public boolean registerPlayer(String id, String name, String position, int jerseyNumber) {
        if (id == null || id.isBlank() || playerMap.containsKey(id)) {
            return false;
        }
        Player player = new Player(id, name, position, jerseyNumber);
        playerList.add(player);
        playerMap.put(id, player);
        undoStack.push(ActionCommand.forPlayer(player));
        return true;
    }

    /**
     * Looks up a registered player by their unique ID in constant average time.
     *
     * @param id the player ID to search for
     * @return the matching {@link Player}, or {@code null} if not found
     */
    public Player findPlayerById(String id) {
        return playerMap.get(id);
    }

    /**
     * Returns a defensive copy of the team roster in registration order.
     *
     * @return a {@link List} of all registered {@link Player} objects
     */
    public List<Player> getRoster() {
        return new ArrayList<>(playerList);
    }

    /**
     * Records a single-game stat line for an existing player and pushes the action
     * onto the undo stack.
     *
     * @param playerId the ID of an already registered player
     * @param opponent the opposing team name
     * @param points   points scored
     * @param rebounds rebounds collected
     * @param assists  assists recorded
     * @return {@code true} if the stats were logged; {@code false} if {@code playerId} was not found
     */
    public boolean logGameStats(String playerId, String opponent, int points, int rebounds, int assists) {
        Player player = playerMap.get(playerId);
        if (player == null) {
            return false;
        }
        GameStats stats = new GameStats(player.getPlayerId(), player.getName(), opponent, points, rebounds, assists);
        statsList.add(stats);
        undoStack.push(ActionCommand.forStats(stats));
        return true;
    }

    /**
     * Returns a new list of all recorded {@link GameStats} sorted from highest to
     * lowest performance using a custom insertion sort built on {@link GameStats#compareTo(GameStats)}.
     *
     * @return a sorted {@link List} of {@link GameStats} entries (does not mutate internal list order)
     */
    public List<GameStats> customSortStats() {
        List<GameStats> sorted = new ArrayList<>(statsList);
        for (int i = 1; i < sorted.size(); i++) {
            GameStats key = sorted.get(i);
            int j = i - 1;
            while (j >= 0 && sorted.get(j).compareTo(key) > 0) {
                sorted.set(j + 1, sorted.get(j));
                j--;
            }
            sorted.set(j + 1, key);
        }
        return sorted;
    }

    /**
     * Retrieves the highest-ranked game performance across all logged stats.
     *
     * @return the top {@link GameStats} entry, or {@code null} if no stats have been logged
     */
    public GameStats getTopPerformer() {
        List<GameStats> sorted = customSortStats();
        return sorted.isEmpty() ? null : sorted.get(0);
    }

    /**
     * Adds a tryout prospect to the back of the FIFO waitlist queue and records
     * the action on the undo stack.
     *
     * @param name           the prospect's name
     * @param position       the prospect's position
     * @param verticalInches the prospect's vertical leap in inches
     */
    public void enqueueProspect(String name, String position, double verticalInches) {
        Prospect prospect = new Prospect(name, position, verticalInches);
        tryoutQueue.offer(prospect);
        undoStack.push(ActionCommand.forProspect(prospect));
    }

    /**
     * Removes and returns the prospect at the front of the tryout queue.
     *
     * @return the next {@link Prospect} to evaluate, or {@code null} if the queue is empty
     */
    public Prospect processNextProspect() {
        return tryoutQueue.poll();
    }

    /**
     * Returns a defensive copy of all prospects currently waiting in the tryout queue
     * from front to back.
     *
     * @return a {@link List} of queued {@link Prospect} objects
     */
    public List<Prospect> viewTryoutQueue() {
        return new ArrayList<>(tryoutQueue);
    }

    /**
     * Reverses the most recent player registration, stat entry, or prospect queue
     * addition popped from the undo stack.
     *
     * @return a confirmation message describing the undone action, or {@code "Nothing to undo."}
     *         if the stack is empty
     */
    public String undoLastAction() {
        if (undoStack.isEmpty()) {
            return "Nothing to undo.";
        }
        ActionCommand last = undoStack.pop();
        switch (last.getActionType()) {
            case REGISTER_PLAYER -> {
                Player p = last.getAddedPlayer();
                playerMap.remove(p.getPlayerId());
                playerList.remove(p);
            }
            case LOG_STATS -> statsList.remove(last.getAddedStats());
            case ENQUEUE_PROSPECT -> tryoutQueue.remove(last.getAddedProspect());
        }
        return "Undid: " + last.getDescription();
    }
}
