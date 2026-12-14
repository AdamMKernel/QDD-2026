package com.iut.cards.model;

import java.util.ArrayList;

public class SmallDeck extends Deck {
    public SmallDeck() {
        deck = new ArrayList<>();
        for (Rank rank : Rank.values()) {
            if (rank.getValue() < Rank.Seven.getValue()) {
                continue;
            }
            for (Suit suit : Suit.values()) {
                deck.add(new PlayingCard(rank, suit));
            }
        }
    }
}
