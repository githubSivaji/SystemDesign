package entity;

import java.math.BigDecimal;


import java.math.BigDecimal;

public class Balance {

    private User fromUser;  // Person who owes money
    private User toUser;    // Person who receives money
    private BigDecimal amount;

    public Balance(User fromUser, User toUser, BigDecimal amount) {
        this.fromUser = fromUser;
        this.toUser = toUser;
        this.amount = amount;
    }

    // Getters and Setters

    public User getFromUser() {
        return fromUser;
    }

    public void setFromUser(User fromUser) {
        this.fromUser = fromUser;
    }

    public User getToUser() {
        return toUser;
    }

    public void setToUser(User toUser) {
        this.toUser = toUser;
    }

    public BigDecimal getAmount() {
        return amount;
    }

    public void setAmount(BigDecimal amount) {
        this.amount = amount;
    }

    // Increase the amount owed
    public void increaseAmount(BigDecimal value) {
        this.amount = this.amount.add(value);
    }

    // Reduce the amount owed
    public void decreaseAmount(BigDecimal value) {
        if (value.compareTo(amount) > 0) {
            throw new IllegalArgumentException(
                    "Settlement amount cannot exceed outstanding balance"
            );
        }

        this.amount = this.amount.subtract(value);
    }

    public boolean isSettled() {
        return amount.compareTo(BigDecimal.ZERO) == 0;
    }
}
