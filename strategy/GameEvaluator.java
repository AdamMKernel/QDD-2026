package com.iut.cards.strategy;

import java.util.List;

import com.iut.cards.model.Player;

public interface GameEvaluator {
    Player evaluateWinner(List<Player> players);
}
