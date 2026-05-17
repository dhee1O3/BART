package org.example;

import java.util.Arrays;
import java.util.List;

public class BalloonInputParser {

    private static final int MAX_BALLOONS = 20;

    public static List<Balloon> parse(String input) {

        if (input == null || input.isBlank()) {
            throw new IllegalArgumentException(
                    "Balloon input cannot be empty"
            );
        }

        String[] values = input.trim().split("\\s+");

        validateBalloonCount(values.length);

        return Arrays.stream(values)
                .map(Integer::parseInt)
                .map(Balloon::new)
                .toList();
    }

    private static void validateBalloonCount(int count) {

        if (count > MAX_BALLOONS) {
            throw new IllegalArgumentException(
                    "Maximum number of balloons is 20"
            );
        }
    }
}