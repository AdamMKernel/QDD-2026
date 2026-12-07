package com.iut.cards.builder;

import com.iut.cards.factory.DeckFactory;
import com.iut.cards.factory.DeckType;
import com.iut.cards.factory.EvaluatorFactory;
import com.iut.cards.factory.EvaluatorType;

public class SmallHighCardGameBuilder implements GameBuilder {
    @Override
    public Game getGame() {
        return new Game(DeckFactory.makeDeck(DeckType.Small),
            EvaluatorFactory.makeEvaluator(EvaluatorType.High));
    }
}
