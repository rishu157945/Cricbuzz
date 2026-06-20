package org.example.Team;

import org.example.Team.Player.Player;
import org.example.Team.Player.PlayerBattingController;
import org.example.Team.Player.PlayerBowlingController;


import java.util.List;
import java.util.Queue;

public class Team {

    private String teamName;
    private Queue<Player> playingEleven;
    private List<Player> bench;
    private PlayerBattingController playerBattingController;
    private PlayerBowlingController playerBowlingController;
    private boolean isWinner;

    public Team(String teamName, Queue<Player> playingEleven, List<Player> bench, List<Player> bowlers) {
        this.teamName = teamName;
        this.playingEleven = playingEleven;
        this.bench = bench;
        playerBattingController = new PlayerBattingController(playingEleven);
        playerBowlingController = new PlayerBowlingController(bowlers);
    }

    public void chooseNextBatsmen() {
         playerBattingController.chooseNextBatsmen();
    }

    public void chooseNextBowler(int maxOverPerBowler) {

         playerBowlingController.chooseNextBowler(maxOverPerBowler);
    }

    public Player getCurrentBowler() {
        return playerBowlingController.getCurrentBowler();
    }

    public Player getStriker() {
        return playerBattingController.getStriker();
    }

    public Player getNonStriker() {
        return playerBattingController.getNonStriker();
    }

    public void setStriker(Player striker) {
        playerBattingController.setStriker(striker);
    }

    public void setNonStriker(Player nonStriker) {
        playerBattingController.setNonStriker(nonStriker);
    }

    public int getTotalRuns() {
        int totalRuns = 0;

        for (Player player : playingEleven) {
             totalRuns += player.getBattingScoreCard().getTotalRunScored();
        }
        return totalRuns;
    }

    public void setWinner(boolean flag) {
        this.isWinner = flag;
    }

    public String getTeamName() {
        return teamName;
    }

    public boolean isWinner() {
        return isWinner;
    }

    public void printBattingScoreCard() {
        for (Player playerDetails : playingEleven) {
            playerDetails.printBattingScoreCard();
        }
    }

    public void printBowlingScoreCard() {
        for (Player playerDetails : playingEleven) {
            if (playerDetails.getBowlingScoreCard().totalOversCount > 0) {
                playerDetails.printBowlingScoreCard();
            }
        }
    }
}
