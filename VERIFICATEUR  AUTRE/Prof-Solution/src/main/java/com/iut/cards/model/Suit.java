package com.iut.cards.model;

public enum Suit {
    DIAMONDS(1, "Diamonds"),
    HEARTS(2, "Hearts"),
    SPADES(3, "Spades"),
    CLUBS(4, "Clubs");

    private final int value;
    private final String label;

    Suit(int value, String label) {
        this.value = value;
        this.label = label;
    }

    public int getValue() {
        return value;
    }

    public String getLabel() {
        return label;
    }
}
