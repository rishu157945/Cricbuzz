package org.example.ScoreUpdater;

import org.example.Inning.BallDetails;
import org.example.Inning.RunType;
import org.example.Team.Player.Player;
import org.example.Team.Player.Score.PlayerBattingScoreCard;

public class BattingScoreCardUpdater implements ScoreUpdaterObserver {

    @Override
    public void update(BallDetails ballDetails) {

        Player striker = ballDetails.getPlayedBy();
        PlayerBattingScoreCard battingScoreCard = striker.getBattingScoreCard();
        int run = 0;
        if (ballDetails.getRunType() == RunType.ONE) run = 1;
        else if (ballDetails.getRunType() == RunType.TWO) run = 2;
        else if (ballDetails.getRunType() == RunType.FOUR) {
            run = 4;
            battingScoreCard.setTotalFours(1);
        } else {
            run = 6;
            battingScoreCard.setTotalSixes(1);
        }

        battingScoreCard.setTotalRunScored(run);
        battingScoreCard.setTotalBallPlayed(1);

        if (ballDetails.getWicket() != null) {
            battingScoreCard.setWicketDetail(ballDetails.getWicket());
        }
    }
}
