package com.iut.cards.view;

import java.util.Scanner;
import com.iut.cards.controller.GameController;

public class CommandLineView implements GameViewable {

    GameController gc;
    Scanner keyboard = new Scanner(System.in);

    @Override
    public void setController(GameController gc) {
        this.gc = gc;
    }

    @Override
    public void promptForPlayerName() {
        System.out.println("Enter player names or press enter");
        String playerName = keyboard.nextLine();
        if (playerName.isEmpty()) {
            gc.startGame();
        } else {
            gc.addPlayer(playerName);
        }
    }

    @Override
    public void promptForFlip() {
        System.out.println("Press enter to reveal cards");
        keyboard.nextLine();
        gc.flipCards();
    }

    @Override
    public void promptForNewGame() {
        System.out.println("Start new game?");
        String key = keyboard.nextLine();
        if (key.isEmpty()) {
            gc.startGame();
        } else {
            gc.nextAction(key);
        }
    }

    @Override
    public void showPlayerName(int playerIndex, String name) {
        System.out.print("Player: [" + playerIndex + "] [" + name + "]");
    }

    @Override
    public void showFaceDownCardForPlayer(int index, String name) {
        System.out.println("Player " + index + ":" + name + "[]");
    }

    @Override
    public void showCardForPlayer(int index, String name, String rank, String suit) {
        System.out.println("Player " + index + ":" + name + "[" + rank + ":" + suit + "]");
    }

    @Override
    public void showWinner(String winnerName) {
        System.out.println("Winner is " + winnerName);
    }
}
