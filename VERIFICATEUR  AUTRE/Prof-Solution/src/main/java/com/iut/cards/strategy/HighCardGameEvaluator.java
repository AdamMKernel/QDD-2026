package com.iut.cards.strategy;

import java.util.List;
import com.iut.cards.model.Player;
import com.iut.cards.model.PlayingCard;

public class HighCardGameEvaluator implements GameEvaluator {
    @Override
    public Player evaluateWinner(List<Player> players) {
        if (players == null || players.isEmpty()) {
            return null;
        }

        Player winner = players.get(0);
        for (int i = 1; i < players.size(); i++) {
            Player current = players.get(i);
            PlayingCard currentCard = current.getCard(0);
            PlayingCard winnerCard = winner.getCard(0);

            if (currentCard != null && winnerCard != null) {
                if (currentCard.getRank().getValue() > winnerCard.getRank().getValue()) {
                    winner = current;
                } else if (currentCard.getRank().getValue() == winnerCard.getRank().getValue()) {
                    if (currentCard.getSuit().getValue() > winnerCard.getSuit().getValue()) {
                        winner = current;
                    }
                }
            }
        }
        return winner;
    }
}
