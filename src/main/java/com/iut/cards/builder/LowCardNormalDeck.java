package com.iut.cards.builder;

import com.iut.cards.factory.DeckFactory;
import com.iut.cards.factory.DeckType;
import com.iut.cards.factory.EvaluateFactory;
import com.iut.cards.factory.EvaluatorType;

public class LowCardNormalDeck implements GameBuilder {

    @Override
    public Game getGame() {
        return new Game(
            EvaluateFactory.makeEvaluator(EvaluatorType.Low),
            DeckFactory.makeDeck(DeckType.Normal)
        );
    }
}
