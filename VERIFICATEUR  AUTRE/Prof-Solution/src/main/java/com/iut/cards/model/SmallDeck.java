package com.iut.cards.model;

public class SmallDeck extends Deck {
    public SmallDeck() {
        cards.clear();
        for (Suit suit : Suit.values()) {
            for (Rank rank : Rank.values()) {
                if (rank.getValue() >= 7) {
                    cards.add(new PlayingCard(rank, suit));
                }
            }
        }
    }
}
