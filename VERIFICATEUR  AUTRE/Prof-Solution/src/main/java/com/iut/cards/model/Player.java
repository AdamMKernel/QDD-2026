package com.iut.cards.model;

public class Player {
    private final String name;
    private final Hand hand;

    public Player(String name) {
        this.name = name;
        this.hand = new Hand();
    }

    public String getName() {
        return name;
    }

    public Hand getHand() {
        return hand;
    }

    public void addCard(PlayingCard card) {
        hand.addCard(card);
    }

    public PlayingCard getCard(int index) {
        return hand.getCard(index);
    }
}
