package org.example;

public record Balloon(int maxInflations, int currentInflations) {

    private static final int MIN_INFLATIONS = 1;
    private static final int MAX_INFLATIONS = 10;

    public Balloon {
        if (maxInflations < MIN_INFLATIONS || maxInflations > MAX_INFLATIONS) {
            throw new IllegalArgumentException("Balloon limits must be between 1 and 10");
        }

        if (currentInflations < 0) {
            throw new IllegalArgumentException("Current inflations cannot be negative");
        }
    }

    public Balloon(int maxInflations) {
        this(maxInflations, 0);
    }

    public Balloon inflate() {
        return new Balloon(maxInflations, currentInflations + 1);
    }

    public boolean hasBurst() {
        return currentInflations > maxInflations;
    }
}