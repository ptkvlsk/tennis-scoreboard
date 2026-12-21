package com.boo4er;

import java.util.UUID;

public record LiveMatch(UUID matchId, String firstPlayerName, String secondPlayerName, Match match) {

    public GamePlayer findPlayerByName(String name) {
        if (name == null) {
            throw new IllegalArgumentException("name cannot be null");
        }
        if (name.equalsIgnoreCase(firstPlayerName)) {
            return GamePlayer.FIRST;
        }
        if (name.equalsIgnoreCase(secondPlayerName)) {
            return GamePlayer.SECOND;
        }
        throw new IllegalArgumentException("Unknown player name: " + name);
    }
}
