package com.iut.cards.controller;

import java.util.ArrayList;
import com.iut.cards.builder.Game;
import com.iut.cards.model.Card;
import com.iut.cards.model.Deck;
import com.iut.cards.model.Player;
import com.iut.cards.strategy.GameEvaluator;
import com.iut.cards.view.GameViewable;

public class GameController {

    GameViewable _gameViewable;
    GameState gameState;
    Deck deck;
    ArrayList<Player> players;
    private Player winner;
    GameEvaluator _gameEvaluator;

    public GameController(Game game, GameViewable _gameViewable) {
        this.deck = game.getDeck();
        this._gameViewable = _gameViewable;
        _gameViewable.setController(this);
        gameState = GameState.AddingPlayer;
        players = new ArrayList<>();
        this._gameEvaluator = game.getGe();
    }

    public GameController(Deck deck, GameViewable _gameViewable, GameEvaluator _gameEvaluator) {
        this.deck = deck;
        this._gameViewable = _gameViewable;
        _gameViewable.setController(this);
        gameState = GameState.AddingPlayer;
        players = new ArrayList<>();
        this._gameEvaluator = _gameEvaluator;
    }

    public void run() {
        while (true) {
            switch (gameState) {
                case AddingPlayer -> _gameViewable.promptForPlayerName();
                case CardsDealt -> _gameViewable.promptForFlip();
                case WinnerRevealed -> _gameViewable.promptForNewGame();
            }
        }
    }

    public void addPlayer(String playerName) {
        if (gameState == GameState.AddingPlayer) {
            if (players.size() >= 5) {
                return;
            }
            players.add(new Player(playerName));
            _gameViewable.showPlayerName(players.size() - 1, playerName);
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
                player.addCard(deck.drawCard());
                _gameViewable.showFaceDownCardForPlayer(playerIndex++, player.getName());
            }
            gameState = GameState.CardsDealt;
        }
        this.run();
    }

    public void flipCards() {
        if (gameState != GameState.CardsDealt) {
            return;
        }
        int playerIndex = 0;
        for (Player player : players) {
            Card card = player.getHand().getCards().get(0);
            card.reveal();
            _gameViewable.showCardForPlayer(
                playerIndex++,
                player.getName(),
                card.getRank().toString(),
                card.getSuit().toString()
            );
        }

        evaluateWinner();
        displayWinner();
        rebuildDeck();
        gameState = GameState.WinnerRevealed;
        this.run();
    }

    void evaluateWinner() {
        winner = _gameEvaluator.evaluateWinner(players);
    }

    void displayWinner() {
        _gameViewable.showWinner(winner.getName());
    }

    void rebuildDeck() {
        for (Player player : players) {
            Card card = player.getHand().getCards().get(0);
            player.removeCard(card);
            card.hide();
            deck.addCard(card);
        }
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
