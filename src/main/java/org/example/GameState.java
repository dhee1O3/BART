package org.example;

import java.util.LinkedList;
import java.util.List;

public record GameState(LinkedList<Balloon> balloons, int score) {

    public GameState(List<Balloon> balloons) {
        this(new LinkedList<>(balloons), 0);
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

        Balloon current = balloons.removeFirst();
        Balloon inflated = current.inflate();

        if (inflated.isBurst()) {
            return new GameStepResult(new GameState(this.balloons, score), ActionResult.BURST);
        }

        balloons.addFirst(inflated);
        return new GameStepResult(new GameState(this.balloons, score), ActionResult.INFLATED);
    }

    public GameStepResult bank() {
        if (hasGameEnded()) {
            return new GameStepResult(this, ActionResult.GAME_OVER);
        }

        Balloon current = this.balloons.removeFirst();

        return new GameStepResult(new GameState(this.balloons, score + current.currentInflations()), ActionResult.BANKED);
    }
}