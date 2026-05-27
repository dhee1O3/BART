package org.example;

import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class PreparationAcceptanceTest {

    @Test
    void shouldMatchSpecificationExample() {
        GameState gameState = new GameState(List.of(new Balloon(2), new Balloon(4), new Balloon(1)));

        GameStepResult result1 = gameState.inflate();
        GameStepResult result2 = result1.gameState().inflate();
        GameStepResult result3 = result2.gameState().inflate();

        assertEquals(ActionResult.BURST, result3.actionResult());

        GameStepResult result4 = result3.gameState().inflate();
        GameStepResult result5 = result4.gameState().bank();

        assertEquals(ActionResult.BANKED, result5.actionResult());

        GameStepResult result6 = result5.gameState().inflate();
        GameStepResult result7 = result6.gameState().bank();

        assertEquals(2, result7.gameState().score());
        assertTrue(result7.gameState().hasGameEnded());
    }

    @Test
    void shouldAllowBankingImmediatelyWithoutInflating() {
        GameState gameState = new GameState(List.of(new Balloon(5)));

        GameStepResult result = gameState.bank();

        assertEquals(ActionResult.BANKED, result.actionResult());
        assertEquals(0, result.gameState().score());
        assertTrue(result.gameState().hasGameEnded());
    }

    @Test
    void shouldHandleSingleBalloonBurst() {
        GameState gameState = new GameState(List.of(new Balloon(1)));

        GameStepResult result = gameState.inflate().gameState().inflate();

        assertEquals(ActionResult.BURST, result.actionResult());
        assertEquals(0, result.gameState().score());
        assertTrue(result.gameState().hasGameEnded());
    }

    @Test
    void shouldHandleAllBalloonsBursting() {
        GameState gameState = new GameState(List.of(new Balloon(1), new Balloon(1), new Balloon(1)));

        GameStepResult result1 = gameState.inflate().gameState().inflate();

        GameStepResult result2 = result1.gameState().inflate().gameState().inflate();

        GameStepResult result3 = result2.gameState().inflate().gameState().inflate();

        assertEquals(0, result3.gameState().score());
        assertTrue(result3.gameState().hasGameEnded());
    }

    @Test
    void shouldHandleAllBalloonsBeingBankedSafely() {
        GameState gameState = new GameState(List.of(new Balloon(5), new Balloon(5), new Balloon(5)));

        GameStepResult result1 = gameState.inflate().gameState().bank();

        GameStepResult result2 = result1.gameState().inflate().gameState().bank();

        GameStepResult result3 = result2.gameState().inflate().gameState().bank();

        assertEquals(3, result3.gameState().score());
        assertTrue(result3.gameState().hasGameEnded());
    }

    @Test
    void shouldSupportMixedBurstAndBankFlow() {
        GameState gameState = new GameState(List.of(new Balloon(2), new Balloon(1), new Balloon(3)));

        GameStepResult result1 = gameState.inflate();
        GameStepResult result2 = result1.gameState().inflate();
        GameStepResult result3 = result2.gameState().bank();

        GameStepResult result4 = result3.gameState().inflate();
        GameStepResult result5 = result4.gameState().inflate();

        assertEquals(ActionResult.BURST, result5.actionResult());

        GameStepResult result6 = result5.gameState().inflate();
        GameStepResult result7 = result6.gameState().bank();

        assertEquals(3, result7.gameState().score());
        assertTrue(result7.gameState().hasGameEnded());
    }

    @Test
    void shouldHandleEmptyBalloonList() {
        GameState gameState = new GameState(List.of());

        assertTrue(gameState.hasGameEnded());
        assertEquals(0, gameState.score());
    }

    @Test
    void shouldReturnGameOverWhenInflatingAfterGameEnded() {
        GameState gameState = new GameState(List.of(new Balloon(1)));

        GameState endedState = gameState.bank().gameState();
        GameStepResult result = endedState.inflate();

        assertEquals(ActionResult.GAME_OVER, result.actionResult());
        assertEquals(endedState, result.gameState());
    }

    @Test
    void shouldReturnGameOverWhenBankingAfterGameEnded() {
        GameState gameState = new GameState(List.of(new Balloon(1)));

        GameState endedState = gameState.bank().gameState();
        GameStepResult result = endedState.bank();

        assertEquals(ActionResult.GAME_OVER, result.actionResult());
        assertEquals(endedState, result.gameState());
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

        GameStepResult result1 = gameState.inflate();
        assertEquals(ActionResult.INFLATED, result1.actionResult());

        GameStepResult result2 = result1.gameState().inflate();
        assertEquals(ActionResult.INFLATED, result2.actionResult());

        GameStepResult result3 = result2.gameState().inflate();
        assertEquals(ActionResult.BURST, result3.actionResult());
    }

    @Test
    void shouldSupportMinimumBalloonLimit() {
        Balloon balloon = new Balloon(1);

        assertEquals(1, balloon.maxInflations());
    }

    @Test
    void shouldSupportMaximumBalloonLimit() {
        Balloon balloon = new Balloon(10);

        assertEquals(10, balloon.maxInflations());
    }

    @Test
    void shouldRejectZeroBalloonLimit() {
        assertThrows(IllegalArgumentException.class, () -> new Balloon(0));
    }

    @Test
    void shouldRejectNegativeBalloonLimit() {
        assertThrows(IllegalArgumentException.class, () -> new Balloon(-1));
    }

    @Test
    void shouldRejectBalloonLimitAboveMaximum() {
        assertThrows(IllegalArgumentException.class, () -> new Balloon(11));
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
//
//        assertEquals(1, result.gameState().currentBalloon().currentInflations());
//    }
}