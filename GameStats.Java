package org.csu.cpsc.hooptistics;

/**
 * Records a player's single-game box score statistics and implements
 * {@link Comparable} so performances can be ranked from highest to lowest.
 */
public class GameStats implements Comparable<GameStats> {
    private final String playerId;
    private final String playerName;
    private final String opponent;
    private final int points;
    private final int rebounds;
    private final int assists;

    /**
     * Constructs a {@code GameStats} entry for a single game appearance.
     *
     * @param playerId   the unique ID of the player
     * @param playerName the name of the player
     * @param opponent   the opposing team name
     * @param points     total points scored
     * @param rebounds   total rebounds collected
     * @param assists    total assists recorded
     */
    public GameStats(String playerId, String playerName, String opponent, int points, int rebounds, int assists) {
        this.playerId = playerId;
        this.playerName = playerName;
        this.opponent = opponent;
        this.points = points;
        this.rebounds = rebounds;
        this.assists = assists;
    }

    /**
     * Returns the ID of the player associated with this stat line.
     *
     * @return the player ID
     */
    public String getPlayerId() {
        return playerId;
    }

    /**
     * Returns the name of the player associated with this stat line.
     *
     * @return the player's name
     */
    public String getPlayerName() {
        return playerName;
    }

    /**
     * Returns the name of the opposing team.
     *
     * @return the opponent name
     */
    public String getOpponent() {
        return opponent;
    }

    /**
     * Returns the number of points scored.
     *
     * @return points scored
     */
    public int getPoints() {
        return points;
    }

    /**
     * Returns the number of rebounds collected.
     *
     * @return rebounds collected
     */
    public int getRebounds() {
        return rebounds;
    }

    /**
     * Returns the number of assists recorded.
     *
     * @return assists recorded
     */
    public int getAssists() {
        return assists;
    }

    /**
     * Computes a composite performance score using the formula
     * {@code points + (rebounds * 2) + (assists * 2)}.
     *
     * @return the composite performance score
     */
    public int getPerformanceScore() {
        return points + (rebounds * 2) + (assists * 2);
    }

    /**
     * Determines whether the player achieved a double-double (10 or more in
     * at least two of points, rebounds, and assists).
     *
     * @return {@code true} if at least two stat categories are 10 or greater; {@code false} otherwise
     */
    public boolean isDoubleDouble() {
        int categoriesAtTenOrMore = 0;
        if (points >= 10) categoriesAtTenOrMore++;
        if (rebounds >= 10) categoriesAtTenOrMore++;
        if (assists >= 10) categoriesAtTenOrMore++;
        return categoriesAtTenOrMore >= 2;
    }

    /**
     * Compares this game performance with another in descending order of
     * composite performance score, breaking ties by higher points scored.
     *
     * @param other the {@code GameStats} instance to compare against
     * @return a negative integer if this performance ranks higher, a positive integer
     *         if lower, or {@code 0} if both performance score and points are equal
     */
    @Override
    public int compareTo(GameStats other) {
        int scoreComparison = Integer.compare(other.getPerformanceScore(), this.getPerformanceScore());
        if (scoreComparison != 0) {
            return scoreComparison;
        }
        return Integer.compare(other.points, this.points);
    }

    /**
     * Formats the box score line, composite performance score, and an optional
     * {@code [DD]} indicator when the performance is a double-double.
     *
     * @return a formatted box score summary string
     */
    @Override
    public String toString() {
        String ddTag = isDoubleDouble() ? " [DD]" : "";
        return String.format("%s (%s) vs %s -> %d PTS, %d REB, %d AST (Score: %d)%s",
                playerName, playerId, opponent, points, rebounds, assists, getPerformanceScore(), ddTag);
    }
}
