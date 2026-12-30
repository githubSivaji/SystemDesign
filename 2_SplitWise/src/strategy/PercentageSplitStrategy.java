package strategy;

import entity.Split;
import entity.User;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

public class PercentageSplitStrategy implements SplitStrategy {

    @Override
    public List<Split> calculateSplit(
            BigDecimal totalAmount,
            List<User> participants,
            List<BigDecimal> values) {

        if (participants.size() != values.size()) {
            throw new IllegalArgumentException(
                    "Participants and percentages must have equal size"
            );
        }

        BigDecimal totalPercentage = values.stream()
                .reduce(BigDecimal.ZERO, BigDecimal::add);

        if (totalPercentage.compareTo(new BigDecimal("100")) != 0) {
            throw new IllegalArgumentException(
                    "Total percentage must equal 100"
            );
        }

        List<Split> splits = new ArrayList<>();
        BigDecimal allocated = BigDecimal.ZERO;

        for (int i = 0; i < participants.size(); i++) {

            BigDecimal share;

            if (i == participants.size() - 1) {
                // Assign rounding remainder to the last participant
                share = totalAmount.subtract(allocated);
            } else {
                share = totalAmount
                        .multiply(values.get(i))
                        .divide(new BigDecimal("100"), 2, RoundingMode.HALF_UP);

                allocated = allocated.add(share);
            }

            splits.add(new Split(
                    UUID.randomUUID().toString(),
                    participants.get(i),
                    share
            ));
        }

        return splits;
    }
}
