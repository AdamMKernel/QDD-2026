package com.iut.cards.strategy;

import java.util.List;
import com.iut.cards.model.Card;
import com.iut.cards.model.Player;

public class HighCardGameEvaluator implements GameEvaluator {

    @Override
    public Player evaluateWinner(List<Player> players) {
        Player bestPlayer = null;
        int bestRank = -1;
        int bestSuit = -1;

        for (Player player : players) {
            boolean newBestPlayer = false;
            if (bestPlayer == null) {
                newBestPlayer = true;
            } else {
                Card card = player.getHand().getCards().get(0);
                int thisRank = card.getRank().getValue();
                if (thisRank >= bestRank) {
                    if (thisRank > bestRank) {
                        newBestPlayer = true;
                    } else if (card.getSuit().getValue() > bestSuit) {
                        newBestPlayer = true;
                    }
                }
            }

            if (newBestPlayer) {
                bestPlayer = player;
                Card card = player.getHand().getCards().get(0);
                bestRank = card.getRank().getValue();
                bestSuit = card.getSuit().getValue();
            }
        }

        return bestPlayer;
    }
}
