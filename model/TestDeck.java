package com.iut.cards.model;

public class TestDeck extends Deck {
    public TestDeck() {
        for (int i = 0; i <= 20; i++) {
            PlayingCard card = new PlayingCard(Rank.Ace, Suit.Clubs);
            deck.add(card);
        }
    }
}
