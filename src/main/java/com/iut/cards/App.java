package com.iut.cards;

import com.iut.cards.builder.Game;
import com.iut.cards.builder.HighCardSmallDeck;
import com.iut.cards.controller.GameController;
import com.iut.cards.view.GameSwing;

public class App {

    public static void main(String[] args) {
        GameSwing gs = new GameSwing();
        Game game = new HighCardSmallDeck().getGame();
        GameController gc = new GameController(game, gs);
        gs.createAndShowGUI();
        gc.run();
    }
}
