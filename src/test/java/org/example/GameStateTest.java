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
    void shouldEndGameWithNoBalloons() {
        GameState gameState = new GameState(List.of());
        assertTrue(gameState.hasGameEnded());
    }

    @Test
    void shouldReturnInflatedEventWhenInflatingSuccessfully() {
        GameState gameState = new GameState(List.of(new Balloon(5)));

        GameStepResult result = gameState.inflate();

        assertEquals(ActionResult.INFLATED, result.actionResult());
    }

    @Test
    void shouldInflateCurrentBalloon() {
        GameState gameState = new GameState(List.of(new Balloon(5)));

        GameStepResult result = gameState.inflate();

        assertEquals(1, result.gameState().currentBalloon().currentInflations());
    }

//    @Test
//    void shouldPreserveImmutabilityAcrossInflate() {
//        GameState gameState = new GameState(List.of(new Balloon(5)));
//
//        gameState.inflate();
//
//        assertEquals(0, gameState.currentBalloon().currentInflations());
//    }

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

        assertEquals(1, result.gameState().balloons().size());
    }

    @Test
    void shouldIncreaseScoreWhenBanking() {
        GameState gameState = new GameState(List.of(new Balloon(5)));

        GameState inflated = gameState.inflate().gameState().inflate().gameState();

        GameStepResult result = inflated.bank();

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

        assertEquals(1, result.gameState().balloons().size());
    }

    @Test
    void shouldEndGameAfterLastBalloonBanked() {
        GameState gameState = new GameState(List.of(new Balloon(5)));

        GameStepResult result = gameState.bank();

        assertTrue(result.gameState().hasGameEnded());
    }

    @Test
    void shouldReturnGameOverWhenOperatingOnFinishedGame() {
        GameState gameState = new GameState(List.of(new Balloon(1)));

        GameState ended = gameState.bank().gameState();

        assertEquals(ActionResult.GAME_OVER, ended.inflate().actionResult());
        assertEquals(ActionResult.GAME_OVER, ended.bank().actionResult());
    }

    @Test
    void shouldNotCarryInflationsAcrossBalloons() {
        GameState gameState = new GameState(List.of(new Balloon(5), new Balloon(5)));

        GameStepResult result1 = gameState.inflate();
        GameStepResult result2 = result1.gameState().bank();
        GameStepResult result3 = result2.gameState().inflate();

        assertEquals(1, result3.gameState().currentBalloon().currentInflations());
    }

    @Test
    void shouldBurstOnlyWhenExceedingLimit() {
        GameState gameState = new GameState(List.of(new Balloon(2)));

        GameStepResult r1 = gameState.inflate();
        assertEquals(ActionResult.INFLATED, r1.actionResult());

        GameStepResult r2 = r1.gameState().inflate();
        assertEquals(ActionResult.INFLATED, r2.actionResult());

        GameStepResult r3 = r2.gameState().inflate();
        assertEquals(ActionResult.BURST, r3.actionResult());
    }

    @Test
    void shouldHandleLargeValidGameFlow() {
        GameState gameState = new GameState(List.of(new Balloon(10), new Balloon(10), new Balloon(10)));

        GameStepResult result = gameState.inflate();

        for (int i = 1; i < 10; i++) {
            result = result.gameState().inflate();
        }

        result = result.gameState().bank();

        for (int i = 0; i < 5; i++) {
            result = result.gameState().inflate();
        }

        result = result.gameState().bank();

        assertEquals(15, result.gameState().score());
    }

//    @Test
//    void shouldPreserveImmutabilityAcrossTransitions() {
//        GameState originalState = new GameState(List.of(new Balloon(5)));
//
//        GameStepResult result = originalState.inflate();
//
//        assertEquals(0, originalState.currentBalloon().currentInflations());
//        assertEquals(1, result.gameState().currentBalloon().currentInflations());
//    }
}