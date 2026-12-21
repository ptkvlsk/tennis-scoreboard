package com.boo4er;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class PointMapperTest {

    @Test
    void zeroToZeroShowsZero() {
        assertEquals("0", PointMapper.formatPoints(0, 0));
    }

    @Test
    void oneToZeroShowsFifteen() {
        assertEquals("15", PointMapper.formatPoints(1, 0));
    }

    @Test
    void threeToThreeShowsForty() {
        assertEquals("40", PointMapper.formatPoints(3, 3));
    }

    @Test
    void fourToThreeShowsAdvantage() {
        assertEquals("AD", PointMapper.formatPoints(4, 3));
    }

    @Test
    void threeToFourShowsForty() {
        assertEquals("40", PointMapper.formatPoints(3, 4));
    }

    @Test
    void finishedFourToZeroShowsForty() {
        assertEquals("40", PointMapper.formatPoints(4, 0));
    }

    @Test
    void finishedFiveToThreeShowsAdvantage() {
        assertEquals("AD", PointMapper.formatPoints(5, 3));
    }

    @Test
    void finishedThreeToFiveShowsForty() {
        assertEquals("40", PointMapper.formatPoints(3, 5));
    }

    @Test
    void finishedTwoToFourShowsThirty() {
        assertEquals("30", PointMapper.formatPoints(2, 4));
    }
}
