package com.iut.cards.factory;

import com.iut.cards.strategy.GameEvaluator;
import com.iut.cards.strategy.HighCardGameEvaluator;
import com.iut.cards.strategy.LowCardGameEvaluator;

public class EvaluateFactory {
    public static GameEvaluator makeEvaluator(EvaluatorType type) {
        switch (type) {
            case High: return new HighCardGameEvaluator();
            case Low: return new LowCardGameEvaluator();
        }
        return new HighCardGameEvaluator();
    }
}
