package com.iut.cards.view;

import java.util.Scanner;

import com.iut.cards.controller.GameController;
import com.iut.cards.model.Rank;
import com.iut.cards.model.Suit;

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
        gc.flipCard();
    }

    @Override
    public void promptForNewGame() {
        System.out.println("Press enter to deal again");
        String key = keyboard.nextLine();
        if (key.isEmpty()) {
            gc.startGame();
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
    public void showCardForPlayer(int playerIndex, String playerName, Rank rank, Suit suit) {
        System.out.println("Player " + playerIndex + ":" + playerName + "[" + rank + ":" + suit + "]");
    }

    @Override
    public void showWinner(String winnerName) {
        System.out.println("Winner is " + winnerName);
    }
}
