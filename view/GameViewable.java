package com.iut.cards.view;

import com.iut.cards.controller.GameController;

public interface GameViewable {
    void promptForPlayerName();

    void promptForFlip();

    void promptForNewGame();

    void showPlayerName(int index, String name);

    void showFaceDownCardForPlayer(int index, String name);

    void showCardForPlayer(int index, String name, String rank, String suit);

    void showWinner(String name);

    void setController(GameController gc);
}
