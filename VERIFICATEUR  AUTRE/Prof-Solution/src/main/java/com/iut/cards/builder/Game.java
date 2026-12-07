package com.iut.cards.builder;

import com.iut.cards.model.Deck;
import com.iut.cards.strategy.GameEvaluator;

public class Game {
    private Deck deck;
    private GameEvaluator ge;

    public Game(Deck deck, GameEvaluator ge) {
        this.deck = deck;
        this.ge = ge;
    }

    public Deck getDeck() {
        return deck;
    }

    public GameEvaluator getGe() {
        return ge;
    }
}
