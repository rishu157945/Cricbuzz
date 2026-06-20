package org.example.ScoreUpdater;

import org.example.Inning.BallDetails;
import org.example.Inning.BallType;
import org.example.Inning.RunType;

public class BowlingScoreCardUpdater implements ScoreUpdaterObserver {

    @Override
    public void update(BallDetails ballDetails) {

        if (ballDetails.getBallNumber() == 6 && ballDetails.getBallType() == BallType.NORMAL) {
            ballDetails.getBowledBy().getBowlingScoreCard().totalOversCount++;
        }

        if (RunType.ONE == ballDetails.getRunType()) {
            ballDetails.getBowledBy().getBowlingScoreCard().runsGiven += 1;
        } else if (RunType.TWO == ballDetails.getRunType()) {
            ballDetails.getBowledBy().getBowlingScoreCard().runsGiven += 2;
        } else if (RunType.FOUR == ballDetails.getRunType()) {
            ballDetails.getBowledBy().getBowlingScoreCard().runsGiven += 4;
        } else if (RunType.SIX == ballDetails.getRunType()) {
            ballDetails.getBowledBy().getBowlingScoreCard().runsGiven += 6;
        }

        if (ballDetails.getWicket() != null) {
            ballDetails.getBowledBy().getBowlingScoreCard().wicketsTaken++;
        }

        if (ballDetails.getBallType() == BallType.NOBALL) {
            ballDetails.getBowledBy().getBowlingScoreCard().noBallCount++;
        }

        if (ballDetails.getBallType() == BallType.WIDEBALL) {
            ballDetails.getBowledBy().getBowlingScoreCard().wideBallCount++;
        }
    }
}
