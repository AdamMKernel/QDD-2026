package com.iut.cards.controller;

import java.util.ArrayList;
import java.util.List;

import com.iut.cards.builder.Game;
import com.iut.cards.model.Deck;
import com.iut.cards.model.Player;
import com.iut.cards.model.PlayingCard;
import com.iut.cards.strategy.GameEvaluator;
import com.iut.cards.view.GameViewable;
import com.iut.cards.view.GameViewables;

public class GameController {

    GameViewables gameViewables;
    GameState gameState;
    Deck deck;
    ArrayList<Player> players;
    private Player winner;
    GameEvaluator _gameEvaluator;

    public GameController(Game game, GameViewable newView) {
        this.deck = game.getDeck();
        this.gameViewables = new GameViewables();
        gameState = GameState.AddingPlayer;
        players = new ArrayList<>();
        this._gameEvaluator = game.getGe();
        this.addView(newView);
    }

    public void addView(GameViewable newView) {
        this.gameViewables.addGameViewable(newView);
        newView.setController(this);
        runOneStep();
    }

    public void run() {
        runOneStep();
    }

    public void runOneStep() {
        switch (gameState) {
            case AddingPlayer -> gameViewables.promptForPlayerName();
            case CardsDealt -> gameViewables.promptForFlip();
            case WinnerRevealed -> gameViewables.promptForNewGame();
        }
    }

    public void addPlayer(String name) {
        Player play = new Player(name);
        players.add(play);
        gameViewables.showPlayerName(players.indexOf(play), play.getName());
        runOneStep();
    }

    public void startGame() {
        deck.shuffle();
        if (gameState != GameState.CardsDealt) {
            for (Player p : players) {
                p.addCard(deck.removeTopCard());
                gameViewables.showFaceDownCardForPlayer(players.indexOf(p), p.getName());
            }
        }
        gameState = GameState.CardsDealt;
        runOneStep();
    }

    public void flipCard() {
        for (Player p : players) {
            PlayingCard card = p.getCard(0);
            card.flip();
            gameViewables.showCardForPlayer(players.indexOf(p), p.getName(), card.getRank(), card.getSuit());
        }
        this._gameEvaluatorWinner();
        this.displayWinner();
        this.rebuildDeck();
        gameState = GameState.WinnerRevealed;
        runOneStep();
    }

    public void _gameEvaluatorWinner() {
        this.winner = _gameEvaluator.evaluateWinner(players);
    }

    public void displayWinner() {
        gameViewables.showWinner(winner.getName());
    }

    public void rebuildDeck() {
        for (Player p : players) {
            deck.returnCardToDeck(p.removeCard());
        }
    }

    public List<Player> getPlayers() {
        return players;
    }

    public GameState getState() {
        return gameState;
    }

    public Deck getDeck() {
        return deck;
    }
}
