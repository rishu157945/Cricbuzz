package org.example.Team.Player;

import org.example.Team.Player.Score.PlayerBattingScoreCard;
import org.example.Team.Player.Score.PlayerBowlingScoreCard;

public class Player {

    private Person person;
    private PlayerType type;
    private PlayerBattingScoreCard battingScoreCard;
    private PlayerBowlingScoreCard bowlingScoreCard;

    public Player(Person person, PlayerType type) {
        this.person = person;
        this.type = type;
        battingScoreCard = new PlayerBattingScoreCard();
        bowlingScoreCard = new PlayerBowlingScoreCard();
    }

    public Person getPerson() {
        return person;
    }

    public void setPerson(Person person) {
        this.person = person;
    }

    public PlayerType getType() {
        return type;
    }

    public void setType(PlayerType type) {
        this.type = type;
    }

    public PlayerBattingScoreCard getBattingScoreCard() {
        return battingScoreCard;
    }

    public void setBattingScoreCard(PlayerBattingScoreCard battingScoreCard) {
        this.battingScoreCard = battingScoreCard;
    }

    public PlayerBowlingScoreCard getBowlingScoreCard() {
        return bowlingScoreCard;
    }

    public void setBowlingScoreCard(PlayerBowlingScoreCard bowlingScoreCard) {
        this.bowlingScoreCard = bowlingScoreCard;
    }

    public void printBattingScoreCard() {
        System.out.println("PlayerName: " + person.name + " -- totalRuns: " + battingScoreCard.getTotalRunScored()
                + " -- totalBallsPlayed: " + battingScoreCard.getTotalBallPlayed() + " -- 4s: " + battingScoreCard.getTotalFours()
                + " -- 6s: " + battingScoreCard.getTotalSixes() + " -- outby: " + ((battingScoreCard.getWicketDetail() != null) ? battingScoreCard.getWicketDetail().getTakenBy().person.name : "notout"));
        
    }

    public void printBowlingScoreCard() {
        System.out.println("PlayerName: " + person.name + " -- totalOversThrown: " + bowlingScoreCard.totalOversCount
                + " -- totalRunsGiven: " + bowlingScoreCard.runsGiven + " -- WicketsTaken: " + bowlingScoreCard.wicketsTaken);
    }
}
