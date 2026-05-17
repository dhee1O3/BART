package org.example;

public record Balloon(int maxInflations, int currentInflations) {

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