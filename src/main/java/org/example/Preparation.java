package org.example;

import java.util.List;
import java.util.Scanner;

public class Preparation {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        System.out.println("""
                Welcome to Preparation.
                
                Enter space separated balloon limits.
                Example:
                2 4 1
                """);

        String balloonInput = scanner.nextLine();

        List<Balloon> balloons;

        try {
            balloons = BalloonInputParser.parse(balloonInput);
        } catch (NumberFormatException e) {
            System.out.println("""
                    
                    Invalid input.
                    Please enter integers only.
                    """);

            return;
        } catch (IllegalArgumentException e) {
            System.out.printf("""
                    
                    %s
                    %n""", e.getMessage());
            return;
        }

        GameState gameState = new GameState(balloons);

        System.out.println("""
                
                Game started.
                
                Commands:
                - INFLATE : inflate the current balloon
                - BANK    : bank your current inflations and move to the next balloon
                """);

        while (!gameState.hasGameEnded()) {

            System.out.println("""
                    
                    Enter INFLATE to inflate your balloon
                    or BANK to bank your score and move to the next balloon.
                    """);

            String input = scanner.nextLine();

            Command command;

            try {
                command = Command.valueOf(input.trim().toUpperCase());

            } catch (IllegalArgumentException e) {

                System.out.println("""
                        
                        Invalid command.
                        Please enter either INFLATE or BANK.
                        """);

                continue;
            }

            GameStepResult result = switch (command) {
                case INFLATE -> gameState.inflate();
                case BANK -> gameState.bank();
            };

            gameState = result.gameState();

            switch (result.actionResult()) {
                case INFLATED -> System.out.println("""
                        
                        Balloon inflated successfully.
                        """);
                case BURST -> System.out.println("""
                        
                        BURST
                        Moving to the next balloon.
                        """);
                case BANKED -> System.out.println("""
                        
                        Score banked.
                        Moving to the next balloon.
                        """);
                case GAME_OVER -> System.out.println("""
                        
                        No balloons remaining.
                        Game over.
                        """);
            }
        }

        System.out.printf("""
                
                Final score: %d
                %n""", gameState.score());
    }
}