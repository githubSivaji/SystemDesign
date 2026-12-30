package strategy;


import entity.Split;
import entity.User;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

public class EqualSplitStrategy implements SplitStrategy {

    @Override
    public List<Split> calculateSplit(
            BigDecimal totalAmount,
            List<User> participants,
            List<BigDecimal> values) {

        if (participants == null || participants.isEmpty()) {
            throw new IllegalArgumentException(
                    "At least one participant is required"
            );
        }

        if (totalAmount == null || totalAmount.compareTo(BigDecimal.ZERO) <= 0) {
            throw new IllegalArgumentException(
                    "Expense amount must be positive"
            );
        }

        BigDecimal equalShare = totalAmount.divide(
                BigDecimal.valueOf(participants.size()),
                2,
                RoundingMode.DOWN
        );

        BigDecimal allocated = BigDecimal.ZERO;

        List<Split> splits = new ArrayList<>();

        for (int i = 0; i < participants.size(); i++) {

            BigDecimal share;

            if (i == participants.size() - 1) {
                share = totalAmount.subtract(allocated);
            } else {
                share = equalShare;
                allocated = allocated.add(share);
            }

            Split split = new Split(
                    UUID.randomUUID().toString(),
                    participants.get(i),
                    share
            );

            splits.add(split);
        }

        return splits;
    }
}
