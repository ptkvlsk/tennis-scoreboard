package com.boo4er;

import org.junit.jupiter.api.RepeatedTest;
import org.junit.jupiter.api.Test;

import java.util.ArrayList;
import java.util.List;
import java.util.UUID;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;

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

    @RepeatedTest(200)
    void scoreIsExactWhenPointsAreScoredInParallel() throws Exception {
        LiveMatchStorage storage = new LiveMatchStorage();
        LiveMatch live = storage.addLiveMatch("Ivan", "Petr");
        MatchService service = new MatchService(storage);

        int threads = 20;
        ExecutorService pool = Executors.newFixedThreadPool(threads);
        CountDownLatch start = new CountDownLatch(1);
        List<Future<?>> results = new ArrayList<>();

        for (int i = 0; i < threads; i++) {
            results.add(pool.submit(() -> {
                start.await();
                service.scorePoint(live.matchId(), "Ivan");
                return null;
            }));
        }
        start.countDown();
        for (Future<?> result : results) {
            result.get();
        }
        pool.shutdown();

        assertEquals(new SetScore(5, 0), live.match().getCurrentSetScore());
    }

    @Test
    void snapshotGetZeroScoreWinnerNullWhenMatchJustCreated() {
        LiveMatchStorage storage = new LiveMatchStorage();
        LiveMatch live = storage.addLiveMatch("Ivan", "Petr");
        MatchService service = new MatchService(storage);

        assertEquals(
                new MatchSnapshot(new PlayerSnapshot("Ivan", 0, 0, 0, null),
                        new PlayerSnapshot("Petr", 0, 0, 0, null), null),
                service.getMatchSnapshot(live.matchId()));

    }

    @Test
    void snapshotGetOneToZeroWhenFirstPlayerScorePoint() {
        LiveMatchStorage storage = new LiveMatchStorage();
        LiveMatch live = storage.addLiveMatch("Ivan", "Petr");
        MatchService service = new MatchService(storage);

        service.scorePoint(live.matchId(), "Ivan");

        assertEquals(
                new MatchSnapshot(new PlayerSnapshot("Ivan", 1, 0, 0, null),
                        new PlayerSnapshot("Petr", 0, 0, 0, null), null),
                service.getMatchSnapshot(live.matchId()));

    }

    @Test
    void snapshotGetOneToZeroWhenFirstPlayerWinOneGame() {
        LiveMatchStorage storage = new LiveMatchStorage();
        LiveMatch live = storage.addLiveMatch("Ivan", "Petr");
        MatchService service = new MatchService(storage);

        service.scorePoint(live.matchId(), "Ivan");
        service.scorePoint(live.matchId(), "Ivan");
        service.scorePoint(live.matchId(), "Ivan");
        service.scorePoint(live.matchId(), "Ivan");

        assertEquals(
                new MatchSnapshot(new PlayerSnapshot("Ivan", 0, 1, 0, null),
                        new PlayerSnapshot("Petr", 0, 0, 0, null), null),
                service.getMatchSnapshot(live.matchId()));

    }

    @Test
    void snapshotGetOneToZeroWhenFirstPlayerWinOneSet() {
        LiveMatchStorage storage = new LiveMatchStorage();
        LiveMatch live = storage.addLiveMatch("Ivan", "Petr");
        MatchService service = new MatchService(storage);

        scoreFreshSet(live.match(), GamePlayer.FIRST);

        assertEquals(
                new MatchSnapshot(new PlayerSnapshot("Ivan", 0, 0, 1, null),
                        new PlayerSnapshot("Petr", 0, 0, 0, null), null),
                service.getMatchSnapshot(live.matchId()));

    }

    @Test
    void snapshotGetWinnerWhenFirstPlayerWinMatch(){
        LiveMatchStorage storage = new LiveMatchStorage();
        LiveMatch live = storage.addLiveMatch("Ivan", "Petr");
        MatchService service = new MatchService(storage);

        scoreFreshSet(live.match(), GamePlayer.FIRST);
        scoreFreshSet(live.match(), GamePlayer.FIRST);

        assertEquals("Ivan", service.getMatchSnapshot(live.matchId()).winnerName());
    }

    @Test
    void snapshotGetWinnerWhenSecondPlayerWinMatch(){
        LiveMatchStorage storage = new LiveMatchStorage();
        LiveMatch live = storage.addLiveMatch("Ivan", "Petr");
        MatchService service = new MatchService(storage);

        scoreFreshSet(live.match(), GamePlayer.SECOND);
        scoreFreshSet(live.match(), GamePlayer.SECOND);

        assertEquals("Petr", service.getMatchSnapshot(live.matchId()).winnerName());
    }

    @Test
    void snapshotGetFourPointsSixGamesTwoSetsWhenFirstPlayerWinMatch(){
        LiveMatchStorage storage = new LiveMatchStorage();
        LiveMatch live = storage.addLiveMatch("Ivan", "Petr");
        MatchService service = new MatchService(storage);

        scoreFreshSet(live.match(), GamePlayer.FIRST);
        scoreFreshSet(live.match(), GamePlayer.FIRST);

        assertEquals(new MatchSnapshot(new PlayerSnapshot("Ivan", 4, 6, 2, null),
                        new PlayerSnapshot("Petr", 0, 0, 0, null), "Ivan"),
                service.getMatchSnapshot(live.matchId()));
    }
}
