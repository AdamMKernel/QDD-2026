package com.iut.cards.model;

public class SmallDeck extends Deck {

    public SmallDeck() {
        for (Rank rank : Rank.values()) {
            if (rank.getValue() >= 7) {
                for (Suit suit : Suit.values()) {
                    cards.add(new Card(rank, suit));
                }
            }
        }
    }
}
