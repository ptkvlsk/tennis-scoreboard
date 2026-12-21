package com.boo4er;

public final class PointMapper {
    private static final String FORTY = "40";
    private static final String ADVANTAGE = "AD";
    private static final int MIN_POINTS_TO_WIN_GAME = 4;
    private static final int MIN_LEAD_POINTS_TO_WIN_GAME = 2;
    private static final int MIN_POINTS_FOR_DEUCE = 3;
    private static final String[] POINTS = {"0", "15", "30", FORTY};

    public static String formatPoints(int ownPoints, int opponentPoints) {

        if (isGameFinished(ownPoints, opponentPoints)) {
            if (ownPoints > opponentPoints) {
                ownPoints = ownPoints - 1;
            } else {
                opponentPoints = opponentPoints - 1;
            }
        }

        if (ownPoints >= MIN_POINTS_FOR_DEUCE && opponentPoints >= MIN_POINTS_FOR_DEUCE) {
            if (ownPoints == opponentPoints) {
                return FORTY;
            } else if (ownPoints > opponentPoints) {
                return ADVANTAGE;
            } else return FORTY;
        } else if (ownPoints >= MIN_POINTS_FOR_DEUCE) {
            return FORTY;
        } else {
            return POINTS[ownPoints];
        }
    }

    private static boolean isGameFinished(int ownPoints, int opponentPoints) {
        int leader = Math.max(ownPoints, opponentPoints);
        int trailing = Math.min(ownPoints, opponentPoints);
        return leader >= MIN_POINTS_TO_WIN_GAME && leader - trailing >= MIN_LEAD_POINTS_TO_WIN_GAME;
    }
}
