package com.boo4er;

public record CreatePlayerName(String firstPlayerName, String secondPlayerName) {
    public CreatePlayerName {
        if ((firstPlayerName == null || firstPlayerName.isBlank()) || (secondPlayerName == null || secondPlayerName.isBlank())) {
            throw new IllegalArgumentException("Player name cannot be blank");
        }
        if (firstPlayerName.equalsIgnoreCase(secondPlayerName)) {
            throw new IllegalArgumentException(firstPlayerName + " : " + secondPlayerName + " cannot be the same")
                    ;
        }
    }
}
