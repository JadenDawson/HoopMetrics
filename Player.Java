public class Player {
    private final String playerId;
    private String name;
    private String position;
    private int jerseyNumber;

    public Player(String playerId, String name, String position, int jerseyNumber) {
        this.playerId = playerId;
        this.name = name;
        this.position = position;
        this.jerseyNumber = jerseyNumber;
    }

    public String getPlayerId() {
        return playerId;
    }
public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getPosition() {
        return position;
    }

    public void setPosition(String position) {
        this.position = position;
    }
