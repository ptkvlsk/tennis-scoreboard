package com.boo4er;

import org.junit.jupiter.api.Test;

import java.util.UUID;

import static com.boo4er.TestHelper.scoreFreshSet;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

public class MatchServiceTest {

    @Test
    void scoreOneToZeroWhenFirstPlayerScorePoint() {
        LiveMatchStorage storage = new LiveMatchStorage();
        LiveMatch live = storage.addLiveMatch("Ivan", "Petr");
        MatchService service = new MatchService(storage);
        service.scorePoint(live.matchId(), "Ivan");
        assertEquals(new GameScore(1, 0), live.match().getCurrentGameScore());
    }

    @Test
    void throwExceptionWhenMatchNotFound() {
        LiveMatchStorage storage = new LiveMatchStorage();
        MatchService service = new MatchService(storage);
        assertThrows(MatchNotFoundException.class, () -> {
            service.scorePoint(UUID.randomUUID(), "Ivan");
        });

    }

    @Test
    void throwExceptionWhenPlayerNameNotFound() {
        LiveMatchStorage storage = new LiveMatchStorage();
        LiveMatch live = storage.addLiveMatch("Ivan", "Petr");
        MatchService service = new MatchService(storage);
        assertThrows(IllegalArgumentException.class, () -> {
            service.scorePoint(live.matchId(), "Vlad");
        });
    }

    @Test
    void throwExceptionWhenMatchIsOver() {
        LiveMatchStorage storage = new LiveMatchStorage();
        LiveMatch live = storage.addLiveMatch("Ivan", "Petr");
        MatchService service = new MatchService(storage);
        Match match = live.match();
        scoreFreshSet(match, GamePlayer.FIRST);
        scoreFreshSet(match, GamePlayer.FIRST);
        assertThrows(IllegalStateException.class, () -> {
            service.scorePoint(live.matchId(), "Ivan");
        });
    }
}
