package org.example.Team.Player;

import java.util.LinkedList;
import java.util.Queue;

public class PlayerBattingController {

    private Queue<Player> yetToPlay;
    private Player striker;
    private Player nonStriker;

    public PlayerBattingController(Queue<Player> playing11) {
        yetToPlay = new LinkedList<>();
        this.yetToPlay.addAll(playing11);
    }

    public void chooseNextBatsmen() {
        if (yetToPlay.isEmpty()) {
            throw new RuntimeException("no player left");
        }

        if (striker == null) {
            striker = yetToPlay.poll();
        }

        if (nonStriker == null) {
            nonStriker = yetToPlay.poll();
        }
    }

    public Player getStriker() {
        return striker;
    }

    public void setStriker(Player striker) {
        this.striker = striker;
    }

    public Player getNonStriker() {
        return nonStriker;
    }

    public void setNonStriker(Player nonStriker) {
        this.nonStriker = nonStriker;
    }
}
