package com.iut.cards.model;

import java.util.ArrayList;

public class Hand {
    private final ArrayList<PlayingCard> cards = new ArrayList<>();

    public void addPlayingCard(PlayingCard card) {
        cards.add(card);
    }

    public ArrayList<PlayingCard> getHand() {
        return cards;
    }

    public PlayingCard removeCard() {
        return cards.remove(0);
    }

    public PlayingCard getCard(int i) {
        return cards.get(i);
    }
}
