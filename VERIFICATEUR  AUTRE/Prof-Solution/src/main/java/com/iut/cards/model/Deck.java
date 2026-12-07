package com.iut.cards.model;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class Deck {
    protected List<PlayingCard> cards = new ArrayList<>();

    public Deck() {
        for (Suit suit : Suit.values()) {
            for (Rank rank : Rank.values()) {
                cards.add(new PlayingCard(rank, suit));
            }
        }
    }

    public void shuffle() {
        Collections.shuffle(cards);
    }

    public PlayingCard removeTopCard() {
        if (cards.isEmpty()) {
            return null;
        }
        return cards.remove(0);
    }

    public void returnCard(PlayingCard card) {
        if (card != null) {
            cards.add(card);
        }
    }

    public List<PlayingCard> getCards() {
        return cards;
    }
}
