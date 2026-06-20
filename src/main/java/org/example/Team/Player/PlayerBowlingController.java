package org.example.Team.Player;

import java.util.*;

public class PlayerBowlingController {

    private Deque<Player> bowlers;
    private Map<Player,Integer> bowlerVsOverCount;
    private Player currentBowler;

    public PlayerBowlingController(List<Player> bowlerList) {
        this.bowlers = new LinkedList<>();
        this.bowlerVsOverCount = new HashMap<>();
        for (Player player : bowlerList) {
            bowlers.addLast(player);
            bowlerVsOverCount.put(player,0);
        }
    }

    public void chooseNextBowler (int maxOverPerBowler) {

        Player player = bowlers.poll();

        if (bowlerVsOverCount.get(player) + 1 == maxOverPerBowler) {
            currentBowler = player;
        } else {
            currentBowler = player;
            bowlers.addLast(currentBowler);
            bowlerVsOverCount.put(currentBowler,bowlerVsOverCount.get(currentBowler) + 1);
        }
    }

    public Player getCurrentBowler() {
        return currentBowler;
    }
}
