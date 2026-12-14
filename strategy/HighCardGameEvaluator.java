package com.iut.cards.strategy;

import java.util.List;

import com.iut.cards.model.PlayingCard;
import com.iut.cards.model.Player;

public class HighCardGameEvaluator implements GameEvaluator {

    @Override
    public Player evaluateWinner(List<Player> players) {
        Player winner = players.get(0);
        PlayingCard bestCard = winner.getCard(0);

        for (Player player : players) {
            PlayingCard PlayingCard = player.getCard(0);
            if (PlayingCard.getRank().getValue() > bestCard.getRank().getValue()
                    || (PlayingCard.getRank().getValue() == bestCard.getRank().getValue()
                        && PlayingCard.getSuit().getValue() > bestCard.getSuit().getValue())) {
                winner = player;
                bestCard = PlayingCard;
            }
        }
        return winner;
    }
}
