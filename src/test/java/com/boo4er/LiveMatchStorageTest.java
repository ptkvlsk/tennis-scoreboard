package com.boo4er;

import org.junit.jupiter.api.Test;

import java.util.UUID;

import static org.junit.jupiter.api.Assertions.*;

public class LiveMatchStorageTest {

    @Test
    void matchFoundWhenUuidIsCorrect() {
        LiveMatchStorage storage = new LiveMatchStorage();
        LiveMatch added = storage.addLiveMatch("Ivan", "Petr");

        assertEquals(added, storage.findLiveMatch(added.matchId()));
    }

    @Test
    void matchNotFoundWhenStorageIsNotEmpty() {
        LiveMatchStorage storage = new LiveMatchStorage();
        storage.addLiveMatch("Ivan", "Petr");

        assertThrows(MatchNotFoundException.class, () -> {
            storage.findLiveMatch(UUID.randomUUID());
        });
    }

    @Test
    void matchNotCreatedWhenFirstPlayerNameAndSecondPlayerNameIsSame() {
        LiveMatchStorage storage = new LiveMatchStorage();
        assertThrows(IllegalArgumentException.class, () -> {
            storage.addLiveMatch("Ivan", "Ivan");
        });
    }

    @Test
    void matchNotCreatedWhenFirstPlayerNameAndSecondPlayerNameDifferentCase() {
        LiveMatchStorage storage = new LiveMatchStorage();
        assertThrows(IllegalArgumentException.class, () -> {
            storage.addLiveMatch("Ivan", "ivan");
        });
    }

    @Test
    void matchNotCreatedWhenSecondPlayerNameIsEmpty() {
        LiveMatchStorage storage = new LiveMatchStorage();
        assertThrows(IllegalArgumentException.class, () -> {
            storage.addLiveMatch("Ivan", "");
        });
    }
}
