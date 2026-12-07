package com.iut.cards.view;

import java.util.ArrayList;
import com.iut.cards.controller.GameController;

public class GameViewables implements GameViewable {

    public ArrayList<GameViewable> gameViewables;

    public GameViewables() {
        this.gameViewables = new ArrayList<>();
    }

    public void addGameViewable(GameViewable gv) {
        gameViewables.add(gv);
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
    public void promptForPlayerName() {
        for (GameViewable gv : gameViewables) {
            gv.promptForPlayerName();
        }
    }

    @Override
    public void setController(GameController gc) {
        for (GameViewable gv : gameViewables) {
            gv.setController(gc);
        }
    }

    @Override
    public void showCardForPlayer(int index, String name, String rank, String suit) {
        for (GameViewable gv : gameViewables) {
            gv.showCardForPlayer(index, name, rank, suit);
        }
    }

    @Override
    public void showFaceDownCardForPlayer(int index, String name) {
        for (GameViewable gv : gameViewables) {
            gv.showFaceDownCardForPlayer(index, name);
        }
    }

    @Override
    public void showPlayerName(int index, String name) {
        for (GameViewable gv : gameViewables) {
            gv.showPlayerName(index, name);
        }
    }

    @Override
    public void showWinner(String name) {
        for (GameViewable gv : gameViewables) {
            gv.showWinner(name);
        }
    }
}
