package org.example;

import org.example.Inning.Inning;
import org.example.Team.Team;

import java.time.LocalDate;

public class Match {

    private Team teamA;
    private Team teamB;
    private Inning[] innings;
    private Team tossWinner;;
    private MatchType matchType;
    private LocalDate date;
    private String venue;

    public Match(Team teamA, Team teamB, LocalDate date, String venue, MatchType matchType) {
        this.teamA = teamA;
        this.teamB = teamB;
        this.innings = new Inning[2];
        this.date = date;
        this.matchType = matchType;
        this.venue = venue;
    }

    public void startMatch() {

        tossWinner = toss(teamA,teamB);

        for (int inning = 1; inning <= 2; inning++) {

            Team battingTeam, bowlingTeam;
            Inning inningDetails;

             if (inning == 1) {

                 battingTeam = tossWinner;
                 bowlingTeam = (tossWinner == teamA) ? teamB : teamA;
                 inningDetails = new Inning(battingTeam, bowlingTeam, matchType);
                 inningDetails.startInning(-1);

             } else {
                 bowlingTeam = tossWinner;
                 battingTeam = (tossWinner == teamA) ? teamB : teamA;
                 inningDetails = new Inning(battingTeam,bowlingTeam,matchType);
                 inningDetails.startInning(innings[0].getTotalRuns());
                 if (bowlingTeam.getTotalRuns() > battingTeam.getTotalRuns()) {
                     bowlingTeam.setWinner(true);
                 }
             }

             innings[inning-1] = inningDetails;

            //print inning details
            System.out.println();
            System.out.println("INNING " + inning + " -- total Run: " + battingTeam.getTotalRuns());
            System.out.println("---Batting ScoreCard : " + battingTeam.getTeamName() + "---");

            battingTeam.printBattingScoreCard();

            System.out.println();
            System.out.println("---Bowling ScoreCard : " + bowlingTeam.getTeamName() + "---");

            bowlingTeam.printBowlingScoreCard();

        }

        System.out.println();
        if (teamA.isWinner()) {
            System.out.println("---WINNER---" + teamA.getTeamName());

        } else {
            System.out.println("---WINNER---" + teamB.getTeamName());

        }

    }

    private Team toss(Team teamA, Team teamB) {
        if(Math.random() < 0.5) return teamA;
        return teamB;
    }
}
