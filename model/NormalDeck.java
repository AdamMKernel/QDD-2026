package com.iut.cards.model;

import java.util.ArrayList;

public class NormalDeck extends Deck {
    public NormalDeck() {
        deck = new ArrayList<>();
        for (Rank rank : Rank.values()) {
            for (Suit suit : Suit.values()) {
                deck.add(new PlayingCard(rank, suit));
            }
        }
    }
}
