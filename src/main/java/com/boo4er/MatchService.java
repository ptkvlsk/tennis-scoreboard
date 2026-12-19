package com.boo4er;

import java.util.UUID;


public class MatchService {

    private final LiveMatchStorage storage;

    public MatchService(LiveMatchStorage storage) {
        this.storage = storage;
    }

    public LiveMatch scorePoint(UUID matchId, String playerName) {

        LiveMatch liveMatch = storage.findLiveMatch(matchId);
        GamePlayer player = liveMatch.findPlayerByName(playerName);
        synchronized (liveMatch.match()) {
            liveMatch.match().scorePoint(player);
            return liveMatch;
        }
    }

    public MatchSnapshot getMatchSnapshot(UUID matchId) {
        LiveMatch liveMatch = storage.findLiveMatch(matchId);
        synchronized (liveMatch.match()) {
            return buildSnapshot(liveMatch);
        }
    }

    private MatchSnapshot buildSnapshot(LiveMatch liveMatch) {
        Match match = liveMatch.match();
        MatchScore sets = match.getMatchScore();
        SetScore games = match.getCurrentSetScore();
        GameScore points = match.getCurrentGameScore();

        PlayerSnapshot firstPlayer = new PlayerSnapshot(
                liveMatch.firstPlayerName(),
                points.firstPlayerScore(),
                games.firstPlayerGames(),
                sets.firstPlayerSets(),
                null
        );

        PlayerSnapshot secondPlayer = new PlayerSnapshot(
                liveMatch.secondPlayerName(),
                points.secondPlayerScore(),
                games.secondPlayerGames(),
                sets.secondPlayerSets(),
                null
        );
        String winnerName = null;
        if (match.isFinished()) {
            GamePlayer winner = match.findWinner();
            winnerName = GamePlayer.FIRST == winner ? liveMatch.firstPlayerName() : liveMatch.secondPlayerName();
        }

        return new MatchSnapshot(firstPlayer, secondPlayer, winnerName);

    }
}
