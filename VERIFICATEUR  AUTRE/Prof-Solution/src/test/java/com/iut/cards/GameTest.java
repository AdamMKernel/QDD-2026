package com.iut.cards;

import com.iut.cards.builder.Game;
import com.iut.cards.builder.HighCardSmallDeck;
import com.iut.cards.builder.NormalHighCardGameBuilder;
import com.iut.cards.controller.GameController;
import com.iut.cards.controller.GameState;
import com.iut.cards.factory.DeckFactory;
import com.iut.cards.factory.DeckType;
import com.iut.cards.factory.EvaluateFactory;
import com.iut.cards.factory.EvaluatorType;
import com.iut.cards.model.*;
import com.iut.cards.strategy.GameEvaluator;
import com.iut.cards.view.GameViewable;
import com.iut.cards.view.GameViewables;

public class GameTest {
    public static void main(String[] args) {
        System.out.println("--- Starting Card Game Verification ---");

        // 1. Test Factory
        Deck normalDeck = DeckFactory.makeDeck(DeckType.Normal);
        Deck smallDeck = DeckFactory.makeDeck(DeckType.Small);
        Deck testDeck = DeckFactory.makeDeck(DeckType.Test);
        System.out.println("Decks created successfully.");

        // 2. Test Evaluator Factory & Strategy
        GameEvaluator highEvaluator = EvaluateFactory.makeEvaluator(EvaluatorType.High);
        GameEvaluator lowEvaluator = EvaluateFactory.makeEvaluator(EvaluatorType.Low);

        Player p1 = new Player("Alice");
        Player p2 = new Player("Bob");
        p1.addCard(new PlayingCard(Rank.ACE, Suit.SPADES));
        p2.addCard(new PlayingCard(Rank.KING, Suit.HEARTS));

        Player winnerHigh = highEvaluator.evaluateWinner(java.util.List.of(p1, p2));
        assert winnerHigh.getName().equals("Alice") : "High card evaluator failed!";
        System.out.println("High evaluator winner: " + winnerHigh.getName());

        Player winnerLow = lowEvaluator.evaluateWinner(java.util.List.of(p1, p2));
        assert winnerLow.getName().equals("Bob") : "Low card evaluator failed!";
        System.out.println("Low evaluator winner: " + winnerLow.getName());

        // 3. Test Builder
        NormalHighCardGameBuilder normalBuilder = new NormalHighCardGameBuilder();
        Game g1 = normalBuilder.getGame();
        assert g1.getDeck() != null && g1.getGe() != null;

        HighCardSmallDeck smallBuilder = new HighCardSmallDeck();
        Game g2 = smallBuilder.getGame();
        assert g2.getDeck() != null && g2.getGe() != null;
        System.out.println("Builders created games successfully.");

        // 4. Test GameController & GameViewables (Composite)
        TestView testView = new TestView();
        GameController controller = new GameController(g2, testView);

        controller.addPlayer("Player 1");
        controller.addPlayer("Player 2");
        assert controller.getPlayers().size() == 2;
        System.out.println("Players added: " + controller.getPlayers().size());

        controller.startGame();
        assert controller.getGameState() == GameState.CardsDealt;
        assert controller.getPlayers().get(0).getCard(0) != null;
        System.out.println("Cards dealt successfully.");

        controller.flipCards();
        assert controller.getGameState() == GameState.WinnerRevealed;
        System.out.println("Game round finished with winner: " + testView.lastWinner);

        System.out.println("--- All Verification Checks Passed! ---");
    }

    static class TestView implements GameViewable {
        String lastWinner;

        @Override public void promptForPlayerName() {}
        @Override public void promptForFlip() {}
        @Override public void promptForNewGame() {}
        @Override public void showPlayerName(int index, String name) {}
        @Override public void showFaceDownCardForPlayer(int index, String name) {}
        @Override public void showCardForPlayer(int index, String name, String rank, String suit) {}
        @Override public void showWinner(String name) { this.lastWinner = name; }
        @Override public void setController(GameController gc) {}
    }
}
