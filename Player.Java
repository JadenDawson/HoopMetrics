package org.csu.cpsc.hooptistics;

/**
 * Represents a basketball player on a team roster, storing identifying details,
 * position, jersey number, and active status.
 */
public class Player {
    private final String playerId;
    private String name;
    private String position;
    private int jerseyNumber;
    private boolean active;

    /**
     * Constructs a new active {@code Player} with the specified details.
     *
     * @param playerId     the unique identifier for the player
     * @param name         the full name of the player
     * @param position     the court position (e.g., PG, SG, SF, PF, C)
     * @param jerseyNumber the player's jersey number
     */
    public Player(String playerId, String name, String position, int jerseyNumber) {
        this.playerId = playerId;
        this.name = name;
        this.position = position;
        this.jerseyNumber = jerseyNumber;
        this.active = true;
    }

    /**
     * Returns the player's unique identifier.
     *
     * @return the player ID
     */
    public String getPlayerId() {
        return playerId;
    }

    /**
     * Returns the player's name.
     *
     * @return the player's name
     */
    public String getName() {
        return name;
    }

    /**
     * Updates the player's name.
     *
     * @param name the new name for the player
     */
    public void setName(String name) {
        this.name = name;
    }

    /**
     * Returns the player's court position.
     *
     * @return the player's position
     */
    public String getPosition() {
        return position;
    }

    /**
     * Updates the player's court position.
     *
     * @param position the new court position
     */
    public void setPosition(String position) {
        this.position = position;
    }

    /**
     * Returns the player's jersey number.
     *
     * @return the jersey number
     */
    public int getJerseyNumber() {
        return jerseyNumber;
    }

    /**
     * Updates the player's jersey number.
     *
     * @param jerseyNumber the new jersey number
     */
    public void setJerseyNumber(int jerseyNumber) {
        this.jerseyNumber = jerseyNumber;
    }

    /**
     * Checks whether the player is currently active on the roster.
     *
     * @return {@code true} if active; {@code false} if inactive
     */
    public boolean isActive() {
        return active;
    }

    /**
     * Sets the player's active roster status.
     *
     * @param active {@code true} to mark the player active, {@code false} for inactive
     */
    public void setActive(boolean active) {
        this.active = active;
    }

    /**
     * Formats a single-line summary containing the player's ID, jersey number,
     * name, position, and active/inactive status.
     *
     * @return a formatted roster summary string
     */
    public String getRosterSummary() {
        String status = active ? "Active" : "Inactive";
        return String.format("[%s] #%d %s (%s) - %s", playerId, jerseyNumber, name, position, status);
    }

    /**
     * Returns the formatted roster summary for this player.
     *
     * @return the string representation from {@link #getRosterSummary()}
     */
    @Override
    public String toString() {
        return getRosterSummary();
    }
}
