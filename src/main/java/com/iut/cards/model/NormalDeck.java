package com.iut.cards.model;

public class NormalDeck extends Deck {

    public NormalDeck() {
        for (Rank rank : Rank.values()) {
            for (Suit suit : Suit.values()) {
                cards.add(new Card(rank, suit));
            }
        }
    }
}
