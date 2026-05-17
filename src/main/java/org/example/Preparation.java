package org.example;

import java.util.Arrays;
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

        List<Balloon> balloons = Arrays.stream(balloonInput.split(" ")).map(Integer::parseInt).map(Balloon::new).toList();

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
                command = Command.valueOf(input);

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


/*

command line interface to receive instructions in while loop
first one is space separated integers
following are inputs until program ends

following that display score


model:
game:
has list of balloons
balloon pointer
hasGameEnded (balloon pointer >= size(balloon list))
actions:
bank

balloon has:
actions:
inflate

data:
max inflations
current inflations
hasBurst (current >= max)

player:
has score
(can be brought into game state)



can structure it so that the game state has the actions?
that way the action can influence the game state
 */