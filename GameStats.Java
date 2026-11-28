public class GameStats {
    private final String playerId;
    private final String gameLabel;
    private final int points;
    private final int rebounds;
public GameStats(String playerId, String gameLabel, int points, int rebounds) {
        this.playerId = playerId;
        this.gameLabel = gameLabel;
        this.points = points;
        this.rebounds = rebounds;
    }

    public String getPlayerId() {
        return playerId;
    }

    public String getGameLabel() {
        return gameLabel;
    }

    public int getPoints() {
        return points;
    }

    public int getRebounds() {
        return rebounds;
    }

    @Override
    public String toString() {
        return String.format("Player ID: %s | Game: %s | PTS: %d | REB: %d",
                playerId, gameLabel, points, rebounds);
    }
}
