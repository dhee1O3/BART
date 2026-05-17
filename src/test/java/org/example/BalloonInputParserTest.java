package org.example;

import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class BalloonInputParserTest {

    @Test
    void shouldParseSingleBalloon() {
        List<Balloon> balloons = BalloonInputParser.parse("5");
        assertEquals(List.of(new Balloon(5)), balloons);
    }

    @Test
    void shouldParseMultipleBalloons() {
        List<Balloon> balloons = BalloonInputParser.parse("2 4 1");
        assertEquals(List.of(new Balloon(2), new Balloon(4), new Balloon(1)), balloons);
    }

    @Test
    void shouldTrimWhitespaceAroundInput() {
        List<Balloon> balloons = BalloonInputParser.parse("   2 4 1   ");
        assertEquals(List.of(new Balloon(2), new Balloon(4), new Balloon(1)), balloons);
    }

    @Test
    void shouldHandleMultipleSpacesBetweenValues() {
        List<Balloon> balloons = BalloonInputParser.parse("2   4     1");
        assertEquals(List.of(new Balloon(2), new Balloon(4), new Balloon(1)), balloons);
    }

    @Test
    void shouldSupportMinimumBalloonLimit() {
        List<Balloon> balloons = BalloonInputParser.parse("1");
        assertEquals(List.of(new Balloon(1)), balloons);
    }

    @Test
    void shouldSupportMaximumBalloonLimit() {
        List<Balloon> balloons = BalloonInputParser.parse("10");
        assertEquals(List.of(new Balloon(10)), balloons);
    }

    @Test
    void shouldAllowMaximumNumberOfBalloons() {
        String input = "1 ".repeat(20).trim();
        List<Balloon> balloons = BalloonInputParser.parse(input);
        assertEquals(20, balloons.size());
    }

    @Test
    void shouldRejectEmptyInput() {
        IllegalArgumentException exception = assertThrows(IllegalArgumentException.class, () -> BalloonInputParser.parse(""));
        assertEquals("Balloon input cannot be empty", exception.getMessage());
    }

    @Test
    void shouldRejectBlankInput() {
        IllegalArgumentException exception = assertThrows(IllegalArgumentException.class, () -> BalloonInputParser.parse("     "));
        assertEquals("Balloon input cannot be empty", exception.getMessage());
    }

    @Test
    void shouldRejectZeroBalloonLimit() {
        IllegalArgumentException exception = assertThrows(IllegalArgumentException.class, () -> BalloonInputParser.parse("0 2 3"));
        assertEquals("Balloon limits must be between 1 and 10", exception.getMessage());
    }

    @Test
    void shouldRejectNegativeBalloonLimit() {
        IllegalArgumentException exception = assertThrows(IllegalArgumentException.class, () -> BalloonInputParser.parse("-1 2 3"));
        assertEquals("Balloon limits must be between 1 and 10", exception.getMessage());
    }

    @Test
    void shouldRejectBalloonLimitAboveMaximum() {
        IllegalArgumentException exception = assertThrows(IllegalArgumentException.class, () -> BalloonInputParser.parse("2 11 3"));
        assertEquals("Balloon limits must be between 1 and 10", exception.getMessage());
    }

    @Test
    void shouldRejectMoreThanTwentyBalloons() {
        String input = "1 ".repeat(21).trim();
        IllegalArgumentException exception = assertThrows(IllegalArgumentException.class, () -> BalloonInputParser.parse(input));
        assertEquals("Maximum number of balloons is 20", exception.getMessage());
    }

    @Test
    void shouldRejectNonNumericInput() {
        assertThrows(NumberFormatException.class, () -> BalloonInputParser.parse("2 abc 3"));
    }

    @Test
    void shouldRejectCommaSeparatedInput() {
        assertThrows(NumberFormatException.class, () -> BalloonInputParser.parse("2,4,1"));
    }

    @Test
    void shouldRejectMixedInvalidInput() {
        assertThrows(NumberFormatException.class, () -> BalloonInputParser.parse("2 hello 1"));
    }
}