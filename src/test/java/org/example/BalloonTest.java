package org.example;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class BalloonTest {

    @Test
    void shouldStartWithZeroInflations() {
        Balloon balloon = new Balloon(5);

        assertEquals(0, balloon.getCurrentInflations());
    }

    @Test
    void shouldIncreaseInflationCountWhenInflated() {
        Balloon balloon = new Balloon(5);

        balloon.inflate();
        balloon.inflate();

        assertEquals(2, balloon.getCurrentInflations());
    }

    @Test
    void shouldNotBurstBeforeLimit() {
        Balloon balloon = new Balloon(3);

        balloon.inflate();
        balloon.inflate();

        assertFalse(balloon.hasBurst());
    }

    @Test
    void shouldNotBurstAtExactLimit() {
        Balloon balloon = new Balloon(2);

        balloon.inflate();
        balloon.inflate();

        assertFalse(balloon.hasBurst());
    }

    @Test
    void shouldBurstWhenInflationsExceedLimit() {
        Balloon balloon = new Balloon(2);

        balloon.inflate();
        balloon.inflate();
        balloon.inflate();

        assertTrue(balloon.hasBurst());
    }
}