package org.example.Team;


import org.example.Inning.BallDetails;
import org.example.Inning.Over;
import org.example.Team.Player.Player;

public class Wicket {

    private WicketType wicketType;
    private Player takenBy;
    private Over over;
    private BallDetails ball;

    public Wicket(WicketType wicketType, Player takenBy, Over over, BallDetails ball) {
        this.wicketType = wicketType;
        this.takenBy = takenBy;
        this.over = over;
        this.ball = ball;
    }

    public WicketType getWicketType() {
        return wicketType;
    }

    public void setWicketType(WicketType wicketType) {
        this.wicketType = wicketType;
    }

    public Player getTakenBy() {
        return takenBy;
    }

    public void setTakenBy(Player takenBy) {
        this.takenBy = takenBy;
    }

    public BallDetails getBall() {
        return ball;
    }

    public void setBall(BallDetails ball) {
        this.ball = ball;
    }

    public Over getOver() {
        return over;
    }

    public void setOver(Over over) {
        this.over = over;
    }
}
