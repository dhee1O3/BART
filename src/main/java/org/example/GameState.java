package org.example;

import java.util.ArrayDeque;
import java.util.Deque;
import java.util.List;

public record GameState(Deque<Balloon> balloons, int score) {

    public GameState(List<Balloon> balloons) {
        this(new ArrayDeque<>(balloons), 0);
    }

    public boolean hasGameEnded() {
        return balloons.isEmpty();
    }

    public Balloon currentBalloon() {
        return balloons.peekFirst();
    }

    public GameStepResult inflate() {
        if (hasGameEnded()) {
            return new GameStepResult(this, ActionResult.GAME_OVER);
        }

        Deque<Balloon> copy = new ArrayDeque<>(balloons);

        Balloon current = copy.removeFirst();
        Balloon inflated = current.inflate();

        if (inflated.state() == BalloonState.BURST) {
            GameState next = new GameState(copy, score);
            return new GameStepResult(next, ActionResult.BURST);
        }

        copy.addFirst(inflated);

        GameState next = new GameState(copy, score);
        return new GameStepResult(next, ActionResult.INFLATED);
    }

    public GameStepResult bank() {
        if (hasGameEnded()) {
            return new GameStepResult(this, ActionResult.GAME_OVER);
        }

        Deque<Balloon> copy = new ArrayDeque<>(balloons);

        Balloon current = copy.removeFirst();

        int updatedScore = score + current.currentInflations();

        GameState next = new GameState(copy, updatedScore);

        return new GameStepResult(next, ActionResult.BANKED);
    }
}