package org.example;

import org.junit.jupiter.api.Test;

import java.util.List;
import static org.junit.jupiter.api.Assertions.*;

class GameStateTest {

    @Test
    void shouldNotEndGameInitially() {
        GameState gameState = new GameState(List.of(new Balloon(1), new Balloon(2)));
        assertFalse(gameState.hasGameEnded());
    }

    @Test
    void shouldReturnNewGameStateWhenInflating() {
        GameState gameState = new GameState(List.of(new Balloon(5)));
        GameStepResult result = gameState.inflate();
        assertNotSame(gameState, result.gameState());
    }

    @Test
    void shouldNotMutateOriginalGameStateWhenInflating() {
        GameState gameState = new GameState(List.of(new Balloon(5)));
        gameState.inflate();
        assertEquals(0, gameState.currentBalloon().currentInflations());
    }

    @Test
    void shouldInflateCurrentBalloon() {
        GameState gameState = new GameState(List.of(new Balloon(5)));
        GameStepResult result = gameState.inflate();
        assertEquals(1, result.gameState().currentBalloon().currentInflations());
    }

    @Test
    void shouldReturnInflatedEventWhenInflatingSuccessfully() {
        GameState gameState = new GameState(List.of(new Balloon(5)));
        GameStepResult result = gameState.inflate();
        assertEquals(ActionResult.INFLATED, result.actionResult());
    }

    @Test
    void shouldReturnBurstEventWhenBalloonBursts() {
        GameState gameState = new GameState(List.of(new Balloon(1)));
        GameStepResult result = gameState.inflate().gameState().inflate();
        assertEquals(ActionResult.BURST, result.actionResult());
    }

    @Test
    void shouldMoveToNextBalloonAfterBurst() {
        GameState gameState = new GameState(List.of(new Balloon(1), new Balloon(5)));
        GameStepResult result = gameState.inflate().gameState().inflate();
        assertEquals(1, result.gameState().currentIndex());
    }

    @Test
    void shouldIncreaseScoreWhenBanking() {
        GameState gameState = new GameState(List.of(new Balloon(5)));
        GameState inflatedState = gameState.inflate().gameState().inflate().gameState();
        GameStepResult result = inflatedState.bank();
        assertEquals(2, result.gameState().score());
    }

    @Test
    void shouldReturnBankedEventWhenBanking() {
        GameState gameState = new GameState(List.of(new Balloon(5)));
        GameStepResult result = gameState.bank();
        assertEquals(ActionResult.BANKED, result.actionResult());
    }

    @Test
    void shouldMoveToNextBalloonAfterBanking() {
        GameState gameState = new GameState(List.of(new Balloon(5), new Balloon(5)));
        GameStepResult result = gameState.bank();
        assertEquals(1, result.gameState().currentIndex());
    }

    @Test
    void shouldEndGameAfterLastBalloonBanked() {
        GameState gameState = new GameState(List.of(new Balloon(5)));
        GameStepResult result = gameState.bank();
        assertTrue(result.gameState().hasGameEnded());
    }

    @Test
    void shouldEndGameAfterLastBalloonBursts() {
        GameState gameState = new GameState(List.of(new Balloon(1)));
        GameStepResult result = gameState.inflate().gameState().inflate();
        assertTrue(result.gameState().hasGameEnded());
    }

    @Test
    void shouldReturnGameOverWhenInflatingAfterGameEnded() {
        GameState gameState = new GameState(List.of(new Balloon(1)));
        GameState endedState = gameState.bank().gameState();
        GameStepResult result = endedState.inflate();
        assertEquals(ActionResult.GAME_OVER, result.actionResult());
    }

    @Test
    void shouldReturnGameOverWhenBankingAfterGameEnded() {
        GameState gameState = new GameState(List.of(new Balloon(1)));
        GameState endedState = gameState.bank().gameState();
        GameStepResult result = endedState.bank();
        assertEquals(ActionResult.GAME_OVER, result.actionResult());
    }
}