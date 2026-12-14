package com.iut.cards.model;

import java.util.ArrayList;

public class Hand {
    private final ArrayList<PlayingCard> cards;

    public Hand() {
        cards = new ArrayList<>();
    }

    public void addCard(PlayingCard PlayingCard) {
        cards.add(PlayingCard);
    }

    public PlayingCard removeCard() {
        if (cards.isEmpty()) {
            return null;
        }
        return cards.remove(0);
    }

    public PlayingCard getCard(int index) {
        return cards.get(index);
    }

    public ArrayList<PlayingCard> getCards() {
        return cards;
    }
}
