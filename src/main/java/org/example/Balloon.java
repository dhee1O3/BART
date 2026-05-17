package org.example;

public record Balloon(int maxInflations, int currentInflations, BalloonState state) {

    private static final int MIN_INFLATIONS = 1;
    private static final int MAX_INFLATIONS = 10;

    public Balloon {
        if (maxInflations < MIN_INFLATIONS || maxInflations > MAX_INFLATIONS) {
            throw new IllegalArgumentException("Balloon limits must be between 1 and 10");
        }

        if (currentInflations < 0) {
            throw new IllegalArgumentException("Current inflations cannot be negative");
        }

        if (state == null) {
            throw new IllegalArgumentException("State cannot be null");
        }
    }

    public Balloon(int maxInflations) {
        this(maxInflations, 0, BalloonState.ACTIVE);
    }

    public Balloon inflate() {
        if (state == BalloonState.BURST) {
            return this;
        }

        int newInflations = currentInflations + 1;

        if (newInflations > maxInflations) {
            return new Balloon(maxInflations, newInflations, BalloonState.BURST);
        }

        return new Balloon(maxInflations, newInflations, BalloonState.ACTIVE);
    }

    public boolean isBurst() {
        return state == BalloonState.BURST;
    }
}