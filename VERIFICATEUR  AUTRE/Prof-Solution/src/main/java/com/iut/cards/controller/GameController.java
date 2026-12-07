package com.iut.cards.controller;

import java.util.ArrayList;
import java.util.List;
import com.iut.cards.builder.Game;
import com.iut.cards.model.Deck;
import com.iut.cards.model.Player;
import com.iut.cards.model.PlayingCard;
import com.iut.cards.strategy.GameEvaluator;
import com.iut.cards.strategy.HighCardGameEvaluator;
import com.iut.cards.view.CommandLineView;
import com.iut.cards.view.GameViewable;
import com.iut.cards.view.GameViewables;

public class GameController {
    Deck deck;
    CommandLineView view;
    GameViewables gameViewables;
    GameState gameState;
    List<Player> players;
    GameEvaluator _gameEvaluator;
    Player winner;

    public GameController(Deck deck, CommandLineView view, GameEvaluator _gameEvaluator) {
        this.deck = deck;
        this.view = view;
        view.setController(this);
        this.gameViewables = new GameViewables();
        this.gameViewables.addGameViewable(view);
        gameState = GameState.AddingPlayer;
        players = new ArrayList<>();
        this._gameEvaluator = _gameEvaluator;
    }

    public GameController(Game game, GameViewable _gameViewable) {
        this.deck = game.getDeck();
        this.gameViewables = new GameViewables();
        gameState = GameState.AddingPlayer;
        players = new ArrayList<>();
        this._gameEvaluator = game.getGe();
        this.addView(_gameViewable);
    }

    public GameController(Deck deck, GameViewable view) {
        this.deck = deck;
        this.gameViewables = new GameViewables();
        gameState = GameState.AddingPlayer;
        players = new ArrayList<>();
        this._gameEvaluator = new HighCardGameEvaluator();
        this.addView(view);
    }

    public void addView(GameViewable view) {
        view.setController(this);
        gameViewables.addGameViewable(view);
    }

    public void run() {
        while (true) {
            switch (gameState) {
                case AddingPlayer -> (view != null ? view : gameViewables).promptForPlayerName();
                case CardsDealt -> (view != null ? view : gameViewables).promptForFlip();
                case WinnerRevealed -> (view != null ? view : gameViewables).promptForNewGame();
            }
        }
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
        if (view != null) {
            view.showPlayerName(players.indexOf(play), play.getName());
        } else {
            gameViewables.showPlayerName(players.indexOf(play), play.getName());
            runOneStep();
        }
    }

    public void startGame() {
        deck.shuffle();
        if (gameState != GameState.CardsDealt) {
            for (Player p : players) {
                p.addCard(deck.removeTopCard());
                if (view != null) {
                    view.showFaceDownCardForPlayer(players.indexOf(p), p.getName());
                } else {
                    gameViewables.showFaceDownCardForPlayer(players.indexOf(p), p.getName());
                }
            }
            gameState = GameState.CardsDealt;
            if (view == null) {
                runOneStep();
            }
        }
    }

    public void flipCard() {
        flipCards();
    }

    public void flipCards() {
        for (Player p : players) {
            PlayingCard pc = p.getCard(0);
            if (pc != null) {
                pc.flip();
                GameViewable gv = (view != null ? view : gameViewables);
                gv.showCardForPlayer(players.indexOf(p), p.getName(), pc.getRank().name(), pc.getSuit().name());
            }
        }
        evaluateWinner();
        displayWinner();
        rebuildDeck();
        gameState = GameState.WinnerRevealed;
        if (view == null) {
            runOneStep();
        }
    }

    public void evaluateWinner() {
        Player winner = _gameEvaluator.evaluateWinner(players);
        this.winner = winner;
    }

    public void displayWinner() {
        if (winner != null) {
            GameViewable gv = (view != null ? view : gameViewables);
            gv.showWinner(winner.getName());
        }
    }

    public void rebuildDeck() {
        for (Player p : players) {
            PlayingCard c = p.getHand().removeCard();
            if (c != null) {
                deck.returnCard(c);
            }
        }
    }

    public GameState getGameState() {
        return gameState;
    }

    public List<Player> getPlayers() {
        return players;
    }

    public Deck getDeck() {
        return deck;
    }
}
