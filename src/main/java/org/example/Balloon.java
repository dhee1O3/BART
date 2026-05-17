package org.example;

public class Balloon {
    private int maxInflations;
    private int currentInflations;

    public Balloon(int maxInflations) {
        this.maxInflations = maxInflations;
    }

    public boolean hasBurst() {
        return currentInflations > maxInflations;
    }

    public void inflate() {
        currentInflations++;
    }

    public int getCurrentInflations() {
        return currentInflations;
    }
}
