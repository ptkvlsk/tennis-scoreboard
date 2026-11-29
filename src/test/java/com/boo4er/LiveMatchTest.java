package com.boo4er;

import org.junit.jupiter.api.Test;

import java.util.UUID;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

public class LiveMatchTest {
    @Test
    void returnFirstPlayerWhenFirstPlayerNamePassed() {
        LiveMatch liveMatch = new LiveMatch(UUID.randomUUID(), "Ivan", "Petr", new Match());
        assertEquals(GamePlayer.FIRST, liveMatch.fiendPlayerByName("Ivan"));
    }

    @Test
    void returnSecondPlayerWhenSecondPlayerNamePassed() {
        LiveMatch liveMatch = new LiveMatch(UUID.randomUUID(), "Ivan", "Petr", new Match());
        assertEquals(GamePlayer.SECOND, liveMatch.fiendPlayerByName("Petr"));
    }

    @Test
    void throwExceptionWhenUnknownPlayerNamePassed() {
        LiveMatch liveMatch = new LiveMatch(UUID.randomUUID(), "Ivan", "Petr", new Match());
        assertThrows(IllegalArgumentException.class, () -> liveMatch.fiendPlayerByName("Vlad"));
    }

//    @Test
//    void throwExceptionWhenNullPlayerNamePassed(){
//        LiveMatch liveMatch = new LiveMatch(UUID.randomUUID(), null, "Petr", new Match());
//        assertThrows(IllegalArgumentException.class, () -> liveMatch.fiendPlayerByName(null));
//    }
}
