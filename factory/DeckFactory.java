package com.iut.cards.factory;

import com.iut.cards.model.Deck;
import com.iut.cards.model.NormalDeck;
import com.iut.cards.model.SmallDeck;
import com.iut.cards.model.TestDeck;

public class DeckFactory {

    public static Deck makeDeck(DeckType type) {
        Deck deck;
        switch (type) {
            case NormalDeck -> deck = new NormalDeck();
            case SmallDeck -> deck = new SmallDeck();
            case TestDeck -> deck = new TestDeck();
            default -> deck = new NormalDeck();
        }
        return deck;
    }
}
