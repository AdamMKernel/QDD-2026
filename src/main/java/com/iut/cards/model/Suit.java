package com.iut.cards.model;

public enum Suit {
    TREFLE(4),
    PIQUE(3),
    COEUR(2),
    CARREAU(1);

    private final int value;

    Suit(int value) {
        this.value = value;
    }

    public int getValue() {
        return value;
    }
}