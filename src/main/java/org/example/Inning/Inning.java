package org.example.Inning;

import org.example.MatchType;
import org.example.Team.Player.Player;
import org.example.Team.Team;

import java.util.ArrayList;
import java.util.List;

public class Inning {

    private Team battingTeam;
    private Team bowlingTeam;
    private MatchType matchType;
    private List<Over> overs;

    public Inning(Team battingTeam, Team bowlingTeam, MatchType matchType) {
        this.battingTeam = battingTeam;
        this.bowlingTeam = bowlingTeam;
        this.matchType = matchType;
        overs = new ArrayList<>();
    }

    public void startInning(int runsToWin) {

        try {
            battingTeam.chooseNextBatsmen();
        } catch (Exception e) {

        }

        int noOfOvers = matchType.noOfOvers();

        for (int i = 1; i <= noOfOvers; i++) {

            bowlingTeam.chooseNextBowler(matchType.noOfBowlers());
            Over over = new Over(i,bowlingTeam.getCurrentBowler());
            overs.add(over);
            try {
                boolean won = over.startOver(battingTeam,bowlingTeam,runsToWin);
                if (won) break;
            } catch (Exception e) {
                break;
            }

            Player temp = battingTeam.getStriker();
            battingTeam.setStriker(battingTeam.getNonStriker());
            battingTeam.setNonStriker(temp);

        }


    }

    public int getTotalRuns()
    {
        return battingTeam.getTotalRuns();
    }
}
