package com.iut.cards.model;

public class TestDeck extends Deck {
    public TestDeck() {
        cards.clear();
        for (Suit suit : Suit.values()) {
            cards.add(new PlayingCard(Rank.ACE, suit));
            cards.add(new PlayingCard(Rank.KING, suit));
        }
    }
}
