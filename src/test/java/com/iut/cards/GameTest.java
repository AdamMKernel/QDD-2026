package com.iut.cards;

import java.util.List;

import com.iut.cards.builder.Game;
import com.iut.cards.builder.HighCardNormalDeck;
import com.iut.cards.builder.HighCardSmallDeck;
import com.iut.cards.controller.GameController;
import com.iut.cards.controller.GameState;
import com.iut.cards.factory.DeckFactory;
import com.iut.cards.factory.DeckType;
import com.iut.cards.factory.EvaluateFactory;
import com.iut.cards.factory.EvaluatorType;
import com.iut.cards.model.Card;
import com.iut.cards.model.Deck;
import com.iut.cards.model.Player;
import com.iut.cards.model.Rank;
import com.iut.cards.model.Suit;
import com.iut.cards.strategy.GameEvaluator;
import com.iut.cards.view.GameViewable;

public class GameTest {

    public static void main(String[] args) {
        System.out.println("--- Starting Card Game Verification ---");

        // 1. Test DeckFactory
        Deck normalDeck = DeckFactory.makeDeck(DeckType.Normal);
        Deck smallDeck = DeckFactory.makeDeck(DeckType.Small);
        Deck testDeck = DeckFactory.makeDeck(DeckType.Test);
        assert normalDeck.getCards().size() == 52 : "NormalDeck should have 52 cards";
        assert smallDeck.getCards().size() == 32 : "SmallDeck should have 32 cards";
        assert !testDeck.getCards().isEmpty() : "TestDeck should not be empty";

        // 2. Test EvaluateFactory & Strategy
        GameEvaluator highEvaluator = EvaluateFactory.makeEvaluator(EvaluatorType.High);
        GameEvaluator lowEvaluator = EvaluateFactory.makeEvaluator(EvaluatorType.Low);

        Player p1 = new Player("Alice");
        Player p2 = new Player("Bob");
        p1.addCard(new Card(Rank.ACE, Suit.PIQUE));
        p2.addCard(new Card(Rank.KING, Suit.COEUR));

        Player winnerHigh = highEvaluator.evaluateWinner(List.of(p1, p2));
        assert winnerHigh.getName().equals("Alice") : "High card evaluator failed";

        Player winnerLow = lowEvaluator.evaluateWinner(List.of(p1, p2));
        assert winnerLow.getName().equals("Bob") : "Low card evaluator failed";

        // 3. Test Builders
        Game g1 = new HighCardNormalDeck().getGame();
        assert g1.getDeck() != null && g1.getGe() != null;
        Game g2 = new HighCardSmallDeck().getGame();
        assert g2.getDeck() != null && g2.getGe() != null;

        // 4. Test GameController & GameViewables (Composite)
        TestView testView = new TestView();
        GameController controller = new GameController(g2, testView);

        controller.addPlayer("Player 1");
        controller.addPlayer("Player 2");
        assert controller.getPlayers().size() == 2;

        controller.startGame();
        assert controller.getGameState() == GameState.CardsDealt;
        assert !controller.getPlayers().get(0).getHand().getCards().isEmpty();

        controller.flipCards();
        assert controller.getGameState() == GameState.WinnerRevealed;
        assert testView.lastWinner != null;

        System.out.println("--- All Verification Checks Passed! (Winner: " + testView.lastWinner + ") ---");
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
