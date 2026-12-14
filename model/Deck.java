package com.iut.cards.model;

import java.util.ArrayList;
import java.util.Collections;

public abstract class Deck {
    ArrayList<PlayingCard> deck;

    public void returnCardToDeck(PlayingCard returnCard) {
        deck.add(returnCard);
    }

    public PlayingCard removeTopCard() {
        return deck.remove(0);
    }

    public void shuffle() {
        Collections.shuffle(deck);
    }

    public ArrayList<PlayingCard> getDeck() {
        return deck;
    }
}
