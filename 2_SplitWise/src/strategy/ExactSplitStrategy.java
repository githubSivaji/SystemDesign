package strategy;

import entity.Split;
import entity.User;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

public class ExactSplitStrategy  implements SplitStrategy {
    @Override
    public List<Split> calculateSplit(
            BigDecimal totalAmount,
            List<User> participants,
            List<BigDecimal> values) {

        if (participants.size() != values.size()) {
            throw new IllegalArgumentException(
                    "Participants and amounts must have equal size"
            );
        }

        BigDecimal totalSplit = BigDecimal.ZERO;

        for (BigDecimal value : values) {

            if (value == null || value.compareTo(BigDecimal.ZERO) < 0) {
                throw new IllegalArgumentException(
                        "Split amounts cannot be negative or null"
                );
            }

            totalSplit = totalSplit.add(value);
        }

        if (totalSplit.compareTo(totalAmount) != 0) {
            throw new IllegalArgumentException(
                    "Sum of exact splits must equal total expense amount"
            );
        }

        List<Split> splits = new ArrayList<>();

        for (int i = 0; i < participants.size(); i++) {

            Split split = new Split(
                    UUID.randomUUID().toString(),
                    participants.get(i),
                    values.get(i)
            );

            splits.add(split);
        }

        return splits;
    }
}
