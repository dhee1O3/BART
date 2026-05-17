package org.example;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class BalloonTest {

    @Test
    void shouldStartWithZeroInflations() {
        Balloon balloon = new Balloon(5);
        assertEquals(0, balloon.currentInflations());
    }

    @Test
    void shouldIncreaseInflationsWhenInflated() {
        Balloon balloon = new Balloon(5);
        Balloon inflatedBalloon = balloon.inflate();
        assertEquals(1, inflatedBalloon.currentInflations());
    }

    @Test
    void shouldReturnNewBalloonWhenInflated() {
        Balloon balloon = new Balloon(5);
        Balloon inflatedBalloon = balloon.inflate();
        assertNotSame(balloon, inflatedBalloon);
    }

    @Test
    void shouldNotMutateOriginalBalloonWhenInflated() {
        Balloon balloon = new Balloon(5);
        balloon.inflate();
        assertEquals(0, balloon.currentInflations());
    }

    @Test
    void shouldNotBurstBeforeLimit() {
        Balloon balloon = new Balloon(3).inflate().inflate();
        assertFalse(balloon.hasBurst());
    }

    @Test
    void shouldNotBurstAtExactLimit() {
        Balloon balloon = new Balloon(2).inflate().inflate();
        assertFalse(balloon.hasBurst());
    }

    @Test
    void shouldBurstWhenInflationsExceedLimit() {
        Balloon balloon = new Balloon(2).inflate().inflate().inflate();
        assertTrue(balloon.hasBurst());
    }
}