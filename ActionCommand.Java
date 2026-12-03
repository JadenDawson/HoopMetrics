package org.csu.cpsc.hooptistics;

/**
 * Encapsulates a reversible user action so {@link HooptisticsManager} can
 * undo state changes in Last-In, First-Out (LIFO) order.
 */
public class ActionCommand {

    /**
     * Enumerates the types of mutating actions supported by the undo stack.
     */
    public enum ActionType {
        /** Registering a new player onto the roster. */
        REGISTER_PLAYER,
        /** Logging a new game box score entry. */
        LOG_STATS,
        /** Adding a new prospect to the tryout queue. */
        ENQUEUE_PROSPECT
    }

    private final ActionType actionType;
    private final String description;
    private final Player addedPlayer;
    private final GameStats addedStats;
    private final Prospect addedProspect;

    private ActionCommand(ActionType actionType, String description,
                          Player addedPlayer, GameStats addedStats, Prospect addedProspect) {
        this.actionType = actionType;
        this.description = description;
        this.addedPlayer = addedPlayer;
        this.addedStats = addedStats;
        this.addedProspect = addedProspect;
    }

    /**
     * Creates an undo command for a newly registered player.
     *
     * @param player the {@link Player} that was added
     * @return an {@code ActionCommand} configured with {@link ActionType#REGISTER_PLAYER}
     */
    public static ActionCommand forPlayer(Player player) {
        return new ActionCommand(ActionType.REGISTER_PLAYER,
                "Registered player " + player.getName(), player, null, null);
    }

    /**
     * Creates an undo command for a newly logged game stat entry.
     *
     * @param stats the {@link GameStats} record that was added
     * @return an {@code ActionCommand} configured with {@link ActionType#LOG_STATS}
     */
    public static ActionCommand forStats(GameStats stats) {
        return new ActionCommand(ActionType.LOG_STATS,
                "Logged stats for " + stats.getPlayerName() + " vs " + stats.getOpponent(), null, stats, null);
    }

    /**
     * Creates an undo command for a newly enqueued tryout prospect.
     *
     * @param prospect the {@link Prospect} that was added to the queue
     * @return an {@code ActionCommand} configured with {@link ActionType#ENQUEUE_PROSPECT}
     */
    public static ActionCommand forProspect(Prospect prospect) {
        return new ActionCommand(ActionType.ENQUEUE_PROSPECT,
                "Added prospect " + prospect.getProspectName() + " to tryout queue", null, null, prospect);
    }

    /**
     * Returns the type of action recorded by this command.
     *
     * @return the {@link ActionType}
     */
    public ActionType getActionType() {
        return actionType;
    }

    /**
     * Returns a human-readable description of the recorded action.
     *
     * @return the action description
     */
    public String getDescription() {
        return description;
    }

    /**
     * Returns the player associated with a {@link ActionType#REGISTER_PLAYER} command.
     *
     * @return the added {@link Player}, or {@code null} for other action types
     */
    public Player getAddedPlayer() {
        return addedPlayer;
    }

    /**
     * Returns the game stats associated with a {@link ActionType#LOG_STATS} command.
     *
     * @return the added {@link GameStats}, or {@code null} for other action types
     */
    public GameStats getAddedStats() {
        return addedStats;
    }

    /**
     * Returns the prospect associated with a {@link ActionType#ENQUEUE_PROSPECT} command.
     *
     * @return the added {@link Prospect}, or {@code null} for other action types
     */
    public Prospect getAddedProspect() {
        return addedProspect;
    }
}
