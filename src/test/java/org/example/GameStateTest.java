package org.example;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class GameStateTest {

    @Test
    void shouldNotEndGameInitially() {
        GameState gameState = new GameState(
                new Balloon(1),
                new Balloon(2)
        );

        assertFalse(gameState.hasGameEnded());
    }

    @Test
    void shouldIncreaseScoreWhenBankingBalloon() {
        GameState gameState = new GameState(new Balloon(5));

        gameState.inflateCurrentBalloon();
        gameState.inflateCurrentBalloon();

        gameState.bank();

        assertEquals(2, gameState.getScore());
    }

    @Test
    void shouldMoveToNextBalloonAfterBanking() {
        GameState gameState = new GameState(
                new Balloon(5),
                new Balloon(5)
        );

        gameState.inflateCurrentBalloon();
        gameState.bank();

        assertFalse(gameState.hasGameEnded());

        gameState.inflateCurrentBalloon();
        gameState.bank();

        assertEquals(2, gameState.getScore());
        assertTrue(gameState.hasGameEnded());
    }

    @Test
    void shouldMoveToNextBalloonWhenBalloonBursts() {
        GameState gameState = new GameState(
                new Balloon(1),
                new Balloon(5)
        );

        gameState.inflateCurrentBalloon();
        gameState.inflateCurrentBalloon();

        assertFalse(gameState.hasGameEnded());

        gameState.inflateCurrentBalloon();
        gameState.bank();

        assertEquals(1, gameState.getScore());
    }

    @Test
    void shouldNotAddBurstBalloonToScore() {
        GameState gameState = new GameState(
                new Balloon(1)
        );

        gameState.inflateCurrentBalloon();
        gameState.inflateCurrentBalloon();

        assertEquals(0, gameState.getScore());
    }

    @Test
    void shouldEndGameAfterLastBalloonBanked() {
        GameState gameState = new GameState(
                new Balloon(5)
        );

        gameState.inflateCurrentBalloon();
        gameState.bank();

        assertTrue(gameState.hasGameEnded());
    }

    @Test
    void shouldEndGameAfterLastBalloonBursts() {
        GameState gameState = new GameState(
                new Balloon(1)
        );

        gameState.inflateCurrentBalloon();
        gameState.inflateCurrentBalloon();

        assertTrue(gameState.hasGameEnded());
    }
}