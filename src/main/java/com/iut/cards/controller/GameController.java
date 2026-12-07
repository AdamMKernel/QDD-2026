package com.iut.cards.controller;

import java.util.ArrayList;
import com.iut.cards.builder.Game;
import com.iut.cards.model.Card;
import com.iut.cards.model.Deck;
import com.iut.cards.model.Player;
import com.iut.cards.strategy.GameEvaluator;
import com.iut.cards.view.GameViewable;
import com.iut.cards.view.GameViewables;

public class GameController {

    private final GameViewables gameViewables;
    private GameState gameState;
    private final Deck deck;
    private final ArrayList<Player> players;
    private Player winner;
    private final GameEvaluator _gameEvaluator;

    public GameController(Game game, GameViewable _gameViewable) {
        this(game.getDeck(), _gameViewable, game.getGe());
    }

    public GameController(Deck deck, GameViewable _gameViewable, GameEvaluator _gameEvaluator) {
        this.deck = deck;
        this.gameViewables = new GameViewables();
        this.gameState = GameState.AddingPlayer;
        this.players = new ArrayList<>();
        this._gameEvaluator = _gameEvaluator;
        this.addView(_gameViewable);
    }

    public void runOneStep() {
        switch (gameState) {
            case AddingPlayer -> gameViewables.promptForPlayerName();
            case CardsDealt -> gameViewables.promptForFlip();
            case WinnerRevealed -> gameViewables.promptForNewGame();
        }
    }

    public void addPlayer(String playerName) {
        if (gameState == GameState.AddingPlayer) {
            if (players.size() >= 5) {
                return;
            }
            players.add(new Player(playerName));
            gameViewables.showPlayerName(players.size() - 1, playerName);
            runOneStep();
        }
    }

    public void startGame() {
        if (players.isEmpty()) {
            return;
        }
        if (gameState != GameState.CardsDealt) {
            deck.shuffle();
            int playerIndex = 0;
            for (Player player : players) {
                Card drawn = deck.drawCard();
                if (drawn != null) {
                    player.addCard(drawn);
                    gameViewables.showFaceDownCardForPlayer(playerIndex++, player.getName());
                }
            }
            gameState = GameState.CardsDealt;
        }
        runOneStep();
    }

    public void flipCards() {
        if (gameState != GameState.CardsDealt) {
            return;
        }
        int playerIndex = 0;
        for (Player player : players) {
            if (player.getHand().getCards().isEmpty()) {
                continue;
            }
            Card card = player.getHand().getCards().get(0);
            card.reveal();
            gameViewables.showCardForPlayer(
                playerIndex++,
                player.getName(),
                card.getRank().toString(),
                card.getSuit().toString()
            );
        }

        _gameEvaluatorWinner();
        displayWinner();
        rebuildDeck();
        gameState = GameState.WinnerRevealed;
        runOneStep();
    }

    public void _gameEvaluatorWinner() {
        winner = _gameEvaluator.evaluateWinner(players);
    }

    public void displayWinner() {
        if (winner != null) {
            gameViewables.showWinner(winner.getName());
        }
    }

    public void rebuildDeck() {
        for (Player player : players) {
            if (!player.getHand().getCards().isEmpty()) {
                Card card = player.getHand().getCards().get(0);
                player.removeCard(card);
                card.hide();
                deck.addCard(card);
            }
        }
    }

    public void addView(GameViewable newView) {
        gameViewables.addGameViewable(newView);
        newView.setController(this);
        runOneStep();
    }

    public ArrayList<Player> getPlayers() {
        return players;
    }

    public GameState getGameState() {
        return gameState;
    }

    public void nextAction(String nextChoice) {
        if ("+q".equalsIgnoreCase(nextChoice)) {
            exitGame();
        } else {
            startGame();
        }
    }

    void exitGame() {
        System.exit(0);
    }
}
