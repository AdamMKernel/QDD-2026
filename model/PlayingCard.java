package com.iut.cards.model;

public class PlayingCard {
    private final Rank rank;
    private final Suit suit;
    private boolean faceup;

    public PlayingCard(Rank rank, Suit suit) {
        this.suit = suit;
        this.rank = rank;
        this.faceup = false;
    }

    public Rank getRank() {
        return rank;
    }

    public Suit getSuit() {
        return suit;
    }

    public boolean isFaceup() {
        return faceup;
    }

    public boolean flip() {
        faceup = !faceup;
        return faceup;
    }

    public void setFaceUp(boolean faceup) {
        this.faceup = faceup;
    }

    @Override
    public String toString() {
        return rank + " of " + suit;
    }
}
