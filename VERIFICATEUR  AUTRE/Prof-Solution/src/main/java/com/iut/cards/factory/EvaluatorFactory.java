package com.iut.cards.factory;

import com.iut.cards.strategy.GameEvaluator;

public class EvaluatorFactory extends EvaluateFactory {
    public static GameEvaluator makeEvaluator(EvaluatorType type) {
        return EvaluateFactory.makeEvaluator(type);
    }
}
