package org.example;

import java.util.List;

class GameState {
    private final List<Balloon> balloonsList;
    private int index = 0;
    private int score = 0;

    public GameState(Balloon... balloons) {
        balloonsList = List.of(balloons);
    }

    public boolean hasGameEnded() {
        return index >= balloonsList.size();
    }

    private boolean shouldMoveToNextBalloon() {
        return balloonsList.get(index).hasBurst();
    }

    private void nextBalloon() {
        index++;
    }

    public int getScore() {
        return score;
    }

    public void bank() {
        score += balloonsList.get(index).getCurrentInflations();
        nextBalloon();
    }

    public void inflateCurrentBalloon() {
        balloonsList.get(index).inflate();
        if (shouldMoveToNextBalloon()) {
            nextBalloon();
        }
    }
}
