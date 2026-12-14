package com.iut.cards.view;

import java.util.ArrayList;

import com.iut.cards.controller.GameController;
import com.iut.cards.model.Rank;
import com.iut.cards.model.Suit;

public class GameViewables implements GameViewable {

    public ArrayList<GameViewable> gameViewables;

    public GameViewables() {
        this.gameViewables = new ArrayList<>();
    }

    public void addGameViewable(GameViewable gv) {
        gameViewables.add(gv);
    }

    @Override
    public void setController(GameController gc) {
        for (GameViewable gv : gameViewables) {
            gv.setController(gc);
        }
    }

    @Override
    public void promptForPlayerName() {
        for (GameViewable gv : gameViewables) {
            gv.promptForPlayerName();
        }
    }

    @Override
    public void promptForFlip() {
        for (GameViewable gv : gameViewables) {
            gv.promptForFlip();
        }
    }

    @Override
    public void promptForNewGame() {
        for (GameViewable gv : gameViewables) {
            gv.promptForNewGame();
        }
    }

    @Override
    public void showPlayerName(int index, String name) {
        for (GameViewable gv : gameViewables) {
            gv.showPlayerName(index, name);
        }
    }

    @Override
    public void showFaceDownCardForPlayer(int index, String name) {
        for (GameViewable gv : gameViewables) {
            gv.showFaceDownCardForPlayer(index, name);
        }
    }

    @Override
    public void showCardForPlayer(int index, String name, Rank rank, Suit suit) {
        for (GameViewable gv : gameViewables) {
            gv.showCardForPlayer(index, name, rank, suit);
        }
    }

    @Override
    public void showWinner(String winnerName) {
        for (GameViewable gv : gameViewables) {
            gv.showWinner(winnerName);
        }
    }
}
