package com.iut.cards;

import com.iut.cards.builder.Game;
import com.iut.cards.builder.HighCardSmallDeck;
import com.iut.cards.controller.GameController;
import com.iut.cards.model.Deck;
import com.iut.cards.strategy.HighCardGameEvaluator;
import com.iut.cards.view.CommandLineView;
import com.iut.cards.view.GameSwing;

public class App {
    public static void main(String[] args) {
        if (args.length > 0 && args[0].equals("--cli")) {
            GameController gc = new GameController(new Deck(), new CommandLineView(), new HighCardGameEvaluator());
            gc.run();
        } else {
            GameSwing gs = new GameSwing();
            gs.createAndShowGUI();
            Game game = new HighCardSmallDeck().getGame();
            GameController gc = new GameController(game, gs);
            gc.runOneStep();
        }
    }
}
