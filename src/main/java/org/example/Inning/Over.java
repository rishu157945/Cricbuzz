package org.example.Inning;

import org.example.Team.Player.Player;
import org.example.Team.Team;

import java.util.ArrayList;
import java.util.List;

public class Over {

    private int overNumber;
    private List<BallDetails> balls;
    private int extraBallsCount;
    private Player bowledBy;

    public Over(int overNumber, Player bowledBy) {
        this.overNumber = overNumber;
        this.balls = new ArrayList<>();
        this.bowledBy = bowledBy;
    }

    public boolean startOver(Team battingTeam, Team bowlingTeam, int runsToWin) {

        int ballCount = 1;

        while (ballCount <= 6) {

            BallDetails ball = new BallDetails(ballCount);
            ball.startBallDelivery(battingTeam,bowlingTeam,this);

            if (ball.getBallType() == BallType.NORMAL) {
                balls.add(ball);
                ballCount++;
                if (ball.getWicket() != null) {
                    battingTeam.chooseNextBatsmen();
                }

                if (runsToWin != -1 && battingTeam.getTotalRuns() >= runsToWin) {
                    battingTeam.setWinner(true);
                    return true;
                }
            } else {
                extraBallsCount++;
            }
        }
        return false;
    }

    public int getOverNumber() {
        return overNumber;
    }

    public List<BallDetails> getBalls() {
        return balls;
    }

    public int getExtraBallsCount() {
        return extraBallsCount;
    }

    public Player getBowledBy() {
        return bowledBy;
    }
}
