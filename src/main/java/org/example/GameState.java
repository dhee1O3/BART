package org.example;

import java.util.List;

public record GameState(List<Balloon> balloons, int currentIndex, int score) {

    public GameState(List<Balloon> balloons) {
        this(balloons, 0, 0);
    }

    public boolean hasGameEnded() {
        return currentIndex >= balloons.size();
    }

    public Balloon currentBalloon() {
        return balloons.get(currentIndex);
    }

    public GameStepResult inflate() {
        if (hasGameEnded()) {
            return new GameStepResult(this, ActionResult.GAME_OVER);
        }

        Balloon inflatedBalloon = currentBalloon().inflate();

        List<Balloon> updatedBalloons = replaceBalloon(currentIndex, inflatedBalloon);

        if (inflatedBalloon.hasBurst()) {
            GameState nextState = new GameState(updatedBalloons, currentIndex + 1, score);
            return new GameStepResult(nextState, ActionResult.BURST);
        }

        GameState nextState = new GameState(updatedBalloons, currentIndex, score);
        return new GameStepResult(nextState, ActionResult.INFLATED);
    }

    public GameStepResult bank() {
        if (hasGameEnded()) {
            return new GameStepResult(this, ActionResult.GAME_OVER);
        }

        int updatedScore = score + currentBalloon().currentInflations();

        GameState nextState = new GameState(balloons, currentIndex + 1, updatedScore);

        return new GameStepResult(nextState, ActionResult.BANKED);
    }

    private List<Balloon> replaceBalloon(int index, Balloon replacement) {
        return java.util.stream.IntStream.range(0, balloons.size()).mapToObj(i -> i == index ? replacement : balloons.get(i)).toList();
    }
}