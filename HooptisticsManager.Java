package org.csu.cpsc.hooptistics;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.Queue;
import java.util.Stack;

public class HooptisticsManager {
    private final List<Player> playerList = new ArrayList<>();
    private final Map<String, Player> playerMap = new HashMap<>();
    private final List<GameStats> statsList = new ArrayList<>();
    private final Queue<Prospect> tryoutQueue = new LinkedList<>();
    private final Stack<ActionCommand> undoStack = new Stack<>();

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

    public Player findPlayerById(String id) {
        return playerMap.get(id);
    }

    public List<Player> getRoster() {
        return new ArrayList<>(playerList);
    }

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
     * Custom insertion sort using Comparable (does not use Collections.sort or Arrays.sort).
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

    public GameStats getTopPerformer() {
        List<GameStats> sorted = customSortStats();
        return sorted.isEmpty() ? null : sorted.get(0);
    }

    public void enqueueProspect(String name, String position, double verticalInches) {
        Prospect prospect = new Prospect(name, position, verticalInches);
        tryoutQueue.offer(prospect);
        undoStack.push(ActionCommand.forProspect(prospect));
    }

    public Prospect processNextProspect() {
        return tryoutQueue.poll();
    }

    public List<Prospect> viewTryoutQueue() {
        return new ArrayList<>(tryoutQueue);
    }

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
