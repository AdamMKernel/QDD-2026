package com.iut.cards.model;

public class TestDeck extends Deck {

    public TestDeck() {
        for (int i = 0; i < 4; i++) {
            cards.add(new Card(Rank.ACE, Suit.TREFLE));
        }
    }
}
