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
        PlayerSnapshot firstPlayer = new PlayerSnapshot(
                liveMatch.firstPlayerName(),
                match.getMatchScore().firstPlayerSets(),
                match.getCurrentSetScore().firstPlayerGames(),
                match.getCurrentGameScore().firstPlayerScore(), null
        );
        PlayerSnapshot secondPlayer = new PlayerSnapshot(
                liveMatch.secondPlayerName(),
                match.getMatchScore().secondPlayerSets(),
                match.getCurrentSetScore().secondPlayerGames(),
                match.getCurrentGameScore().secondPlayerScore(), null
        );
        String winnerName = null;

        return new MatchSnapshot(firstPlayer, secondPlayer, winnerName);

    }
}
