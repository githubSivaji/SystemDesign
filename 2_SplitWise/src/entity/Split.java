package entity;

import java.math.BigDecimal;

public class Split {
    private String splitId;
    private User user;
    private BigDecimal amount;
    public Split(String splitId, User user, BigDecimal amount) {
        this.splitId = splitId;
        this.user = user;
        this.amount = amount;
    }
    public String getSplitId() {
        return splitId;
    }
}
