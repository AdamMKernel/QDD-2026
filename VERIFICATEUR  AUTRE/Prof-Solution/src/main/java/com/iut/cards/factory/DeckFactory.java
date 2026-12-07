package com.iut.cards.factory;

import com.iut.cards.model.Deck;
import com.iut.cards.model.NormalDeck;
import com.iut.cards.model.SmallDeck;
import com.iut.cards.model.TestDeck;

public class DeckFactory {
    public static Deck makeDeck(DeckType type) {
        switch (type) {
            case Normal: return new NormalDeck();
            case Small: return new SmallDeck();
            case Test: return new TestDeck();
        }

        // fallback
        return new NormalDeck();
    }
}
