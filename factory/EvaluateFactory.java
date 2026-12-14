package com.iut.cards.factory;

import com.iut.cards.strategy.GameEvaluator;
import com.iut.cards.strategy.HighCardGameEvaluator;
import com.iut.cards.strategy.LowCardGameEvaluator;

public class EvaluateFactory {

    public static GameEvaluator makeEvaluator(EvaluatorType type) {
        GameEvaluator evaluator;
        switch (type) {
            case High -> evaluator = new HighCardGameEvaluator();
            case Low -> evaluator = new LowCardGameEvaluator();
            default -> evaluator = new HighCardGameEvaluator();
        }
        return evaluator;
    }
}
