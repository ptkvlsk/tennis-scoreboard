package com.boo4er;

import java.util.UUID;

public record LiveMatch(UUID matchId, String firstPlayerName, String secondPlayerName, Match match) {

    public GamePlayer fiendPlayerByName(String name) {
        if (name.equals(firstPlayerName)) {
            return GamePlayer.FIRST;
        }
        if (name.equals(secondPlayerName)) {
            return GamePlayer.SECOND;
        }
        throw new IllegalArgumentException("Unknown player name: " + name);
    }
}
