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
}
