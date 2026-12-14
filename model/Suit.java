package com.iut.cards.model;

public enum Suit {
    Diamonds(1), Hearts(2), Spades(3), Clubs(4);

    private final int value;

    Suit(int value) {
        this.value = value;
    }

    public int getValue() {
        return value;
    }
}
