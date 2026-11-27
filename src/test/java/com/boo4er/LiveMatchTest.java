package com.boo4er;

import org.junit.jupiter.api.Test;

import java.util.UUID;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

public class LiveMatchTest {
    @Test
    void shouldReturnFirstPlayerWhenFirstPlayerNamePassed() {
        LiveMatch liveMatch = new LiveMatch(UUID.randomUUID(), "Ivan", "Petr", new Match());
        assertEquals(GamePlayer.FIRST, liveMatch.playerName("Ivan"));
    }

    @Test
    void shouldReturnSecondPlayerWhenSecondPlayerNamePassed() {
        LiveMatch liveMatch = new LiveMatch(UUID.randomUUID(), "Ivan", "Petr", new Match());
        assertEquals(GamePlayer.SECOND, liveMatch.playerName("Petr"));
    }

    @Test
    void shouldThrowExceptionWhenUnknownPlayerNamePassed() {
        LiveMatch liveMatch = new LiveMatch(UUID.randomUUID(), "Ivan", "Petr", new Match());
        assertThrows(IllegalArgumentException.class, () -> liveMatch.playerName("Vlad"));
    }
}
