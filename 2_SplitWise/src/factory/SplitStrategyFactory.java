package factory;

import strategy.EqualSplitStrategy;
import strategy.ExactSplitStrategy;
import strategy.PercentageSplitStrategy;
import strategy.SplitStrategy;

import static enums.SplitType.*;

public class SplitStrategyFactory {
    public static SplitStrategy createSplitStrategy(SplitStrategy splitType)
    {
        switch (splitType)
        {
           case  PERCENTAGE: return new PercentageSplitStrategy();

            case  EXACT: return new ExactSplitStrategy();

            case EQUAL:return new EqualSplitStrategy();

            default: return null;

        }
    }
}
