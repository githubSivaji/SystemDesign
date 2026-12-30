package entity;

import java.math.BigDecimal;
import java.time.LocalDateTime;

public class Settelement {
    private String settlementId;
    private User paidBy;
    private User paidTo;
    private BigDecimal amount;
    private SettlementStatus status;
    private LocalDateTime createdAt;
}
