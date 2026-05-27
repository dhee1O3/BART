package org.example;

import java.util.Arrays;
import java.util.List;

public class BalloonInputParser {
    public static List<Balloon> parse(String input) {

        if (input == null || input.isBlank()) {
            throw new IllegalArgumentException(
                    "Balloon input cannot be empty"
            );
        }

        String[] values = input.trim().split("\\s+");

        return Arrays.stream(values)
                .map(Integer::parseInt)
                .map(Balloon::new)
                .toList();
    }
}