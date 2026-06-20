package org.example.Team.Player.Score;

import org.example.Team.Wicket;

public class PlayerBattingScoreCard {

    private int totalRunScored;
    private int totalBallPlayed;
    private int totalFours;
    private int totalSixes;
    private double strikeRate;
    private Wicket wicketDetail;


    public int getTotalRunScored() {
        return totalRunScored;
    }

    public int getTotalFours() {
        return totalFours;
    }

    public int getTotalBallPlayed() {
        return totalBallPlayed;
    }

    public int getTotalSixes() {
        return totalSixes;
    }

    public double getStrikeRate() {
        return strikeRate;
    }

    public Wicket getWicketDetail() {
        return wicketDetail;
    }

    public void setTotalRunScored(int totalRunScored) {
        this.totalRunScored += totalRunScored;
    }

    public void setTotalBallPlayed(int totalBallPlayed) {
        this.totalBallPlayed += totalBallPlayed;
    }

    public void setTotalFours(int totalFours) {
        this.totalFours += totalFours;
    }

    public void setTotalSixes(int totalSixes) {
        this.totalSixes += totalSixes;
    }

    public void setStrikeRate(double strikeRate) {
        this.strikeRate = strikeRate;
    }

    public void setWicketDetail(Wicket wicketDetail) {
        this.wicketDetail = wicketDetail;
    }
}
