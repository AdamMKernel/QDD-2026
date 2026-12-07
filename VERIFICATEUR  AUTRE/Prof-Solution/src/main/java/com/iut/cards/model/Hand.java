package com.iut.cards.model;

import java.util.ArrayList;
import java.util.List;

public class Hand {
    private final List<PlayingCard> cards = new ArrayList<>();

    public void addCard(PlayingCard card) {
        cards.add(card);
    }

    public PlayingCard getCard(int index) {
        if (index >= 0 && index < cards.size()) {
            return cards.get(index);
        }
        return null;
    }

    public PlayingCard removeCard() {
        if (cards.isEmpty()) {
            return null;
        }
        return cards.remove(0);
    }

    public List<PlayingCard> getCards() {
        return cards;
    }

    public void clear() {
        cards.clear();
    }
}
