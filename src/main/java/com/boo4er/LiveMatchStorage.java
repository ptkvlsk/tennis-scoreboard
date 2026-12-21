package com.boo4er;

import java.util.Map;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;

public class LiveMatchStorage {

    private final Map<UUID, LiveMatch> liveMatches = new ConcurrentHashMap<>();

    public LiveMatch addLiveMatch(String firstPlayerName, String secondPlayerName) {
        CreatePlayerName createPlayerName = new CreatePlayerName(firstPlayerName, secondPlayerName);
        UUID matchId = UUID.randomUUID();
        Match match = new Match();
        LiveMatch liveMatch = new LiveMatch(matchId, createPlayerName.firstPlayerName(), createPlayerName.secondPlayerName(), match);
        liveMatches.put(matchId, liveMatch);
        return liveMatch;

    }

    public LiveMatch findLiveMatch(UUID matchId) {
        LiveMatch liveMatch = liveMatches.get(matchId);
        if (liveMatch == null) {
            throw new MatchNotFoundException("Match not found: " + matchId);
        }
        return liveMatch;
    }

}
