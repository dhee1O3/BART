package org.example;

import java.util.List;
import java.util.stream.IntStream;

public class PerformanceTest {

    private static final int BALLOON_COUNT = 100_000;
    private static final int OPERATIONS = 1_000_000;

    public static void main(String[] args) {

        List<Balloon> balloons = IntStream.range(0, BALLOON_COUNT)
                .mapToObj(i -> new Balloon(10))
                .toList();

        GameState gameState = new GameState(balloons);

        Runtime runtime = Runtime.getRuntime();

        System.gc();

        long memoryBefore =
                runtime.totalMemory() - runtime.freeMemory();

        long start = System.nanoTime();

        for (int i = 0; i < OPERATIONS; i++) {

            GameStepResult result;

            if (i % 5 == 0) {
                result = gameState.bank();
            } else {
                result = gameState.inflate();
            }

            gameState = result.gameState();

            if (gameState.hasGameEnded()) {
                break;
            }
        }

        long end = System.nanoTime();

        System.gc();

        long memoryAfter =
                runtime.totalMemory() - runtime.freeMemory();

        long durationMs = (end - start) / 1_000_000;
        long memoryUsedMb =
                (memoryAfter - memoryBefore) / (1024 * 1024);

        System.out.println("Operations: " + OPERATIONS);
        System.out.println("Duration: " + durationMs + "ms");
        System.out.println("Memory delta: " + memoryUsedMb + "MB");
        System.out.println("Final score: " + gameState.score());
    }
}