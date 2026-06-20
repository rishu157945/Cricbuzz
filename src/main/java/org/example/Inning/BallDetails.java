package org.example.Inning;

import org.example.ScoreUpdater.BattingScoreCardUpdater;
import org.example.ScoreUpdater.BowlingScoreCardUpdater;
import org.example.ScoreUpdater.ScoreUpdaterObserver;
import org.example.Team.Player.Player;
import org.example.Team.Team;
import org.example.Team.Wicket;
import org.example.Team.WicketType;

import java.util.ArrayList;
import java.util.List;

public class BallDetails {

    private int ballNumber;
    private BallType ballType;
    private RunType runType;
    private Player playedBy;
    private Player bowledBy;
    private Wicket wicket;
    private List<ScoreUpdaterObserver> scoreUpdaterObserverList = new ArrayList<>();

    public BallDetails (int ballNumber) {
        this.ballNumber = ballNumber;
        scoreUpdaterObserverList.add(new BattingScoreCardUpdater());
        scoreUpdaterObserverList.add(new BowlingScoreCardUpdater());
    }

    public void startBallDelivery(Team battingTeam, Team bowlingTeam, Over over) {

        this.ballType = BallType.NORMAL;
        this.playedBy = battingTeam.getStriker();
        this.bowledBy = over.getBowledBy();

        if (isWicket()) {
            this.runType = runType.ZERO;
            this.wicket = new Wicket(WicketType.BOLD, bowledBy, over, this);
            battingTeam.setStriker(null);
        } else {
            runType = runType();
            if (runType == RunType.ONE || runType == RunType.THREE) {
                Player temp = battingTeam.getNonStriker();
                battingTeam.setNonStriker(playedBy);
                battingTeam.setStriker(temp);
            }
        }

        notifyObserver(this);
    }

    private void notifyObserver(BallDetails ballDetails) {

        for (ScoreUpdaterObserver observer : scoreUpdaterObserverList) {
            observer.update(ballDetails);
        }
    }

    private RunType runType() {
        double val = Math.random();
        if (val <= 0.2) return RunType.ONE;
        else if (val >= 0.3 && val <= 0.6) return RunType.TWO;
        else if (val >= 0.7 && val <= 0.8) return RunType.FOUR;
        else return RunType.SIX;
    }

    private boolean isWicket() {
        if (Math.random() < 0.2) return true;
        return false;
    }

    public Wicket getWicket() {
        return wicket;
    }

    public BallType getBallType() {
        return ballType;
    }

    public int getBallNumber() {
        return ballNumber;
    }

    public Player getPlayedBy() {
        return playedBy;
    }

    public Player getBowledBy() {
        return bowledBy;
    }

    public RunType getRunType() {
        return runType;
    }
}
