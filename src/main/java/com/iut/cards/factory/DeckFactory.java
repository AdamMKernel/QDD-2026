package com.iut.cards.factory;

import com.iut.cards.model.Deck;
import com.iut.cards.model.NormalDeck;
import com.iut.cards.model.SmallDeck;
import com.iut.cards.model.TestDeck;

public class DeckFactory {

    public static Deck makeDeck(DeckType type) {
        Deck deck;
        switch (type) {
            case Normal -> deck = new NormalDeck();
            case Small -> deck = new SmallDeck();
            case Test -> deck = new TestDeck();
            default -> deck = new NormalDeck();
        }
        return deck;
    }
}
