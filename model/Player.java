package com.iut.cards.model;

import java.util.ArrayList;

public class Player {
    String name;
    Hand hand;

    public Player(String name) {
        this.name = name;
        this.hand = new Hand();
    }

    public String getName() {
        return name;
    }

    public void setname(String name) {
        this.name = name;
    }

    public ArrayList<PlayingCard> getHand() {
        return hand.getHand();
    }

    public void addCard(PlayingCard card) {
        hand.addPlayingCard(card);
    }

    public PlayingCard removeCard() {
        return hand.removeCard();
    }

    public PlayingCard getCard(int index) {
        return hand.getCard(index);
    }
}
