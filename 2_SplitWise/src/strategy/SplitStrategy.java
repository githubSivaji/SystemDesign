package strategy;

import entity.Split;
import entity.User;

import java.math.BigDecimal;
import java.util.List;

public interface SplitStrategy {


    List<Split> calculateSplit(
            BigDecimal totalAmount,
            List<User> participants,
            List<BigDecimal> values
    );
}
