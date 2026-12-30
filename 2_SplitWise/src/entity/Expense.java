package entity;

import enums.SplitType;

import java.math.BigDecimal;
import java.time.LocalDateTime;



import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

public class Expense {

    private String expenseId;
    private String description;
    private BigDecimal amount;
    private LocalDateTime createdAt;
    private SplitType splitType;

    private User createdBy;
    private User paidBy;

    private List<Split> splits;
    private Group group;

    public Expense(String expenseId, String description, BigDecimal amount,
                   SplitType splitType, User createdBy, User paidBy,
                   Group group) {

        this.expenseId = expenseId;
        this.description = description;
        this.amount = amount;
        this.splitType = splitType;
        this.createdBy = createdBy;
        this.paidBy = paidBy;
        this.group = group;
        this.createdAt = LocalDateTime.now();
        this.splits = new ArrayList<>();
    }

    // Getters and Setters

    public String getExpenseId() {
        return expenseId;
    }

    public void setExpenseId(String expenseId) {
        this.expenseId = expenseId;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public BigDecimal getAmount() {
        return amount;
    }

    public void setAmount(BigDecimal amount) {
        this.amount = amount;
    }

    public LocalDateTime getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(LocalDateTime createdAt) {
        this.createdAt = createdAt;
    }

    public SplitType getSplitType() {
        return splitType;
    }

    public void setSplitType(SplitType splitType) {
        this.splitType = splitType;
    }

    public User getCreatedBy() {
        return createdBy;
    }

    public void setCreatedBy(User createdBy) {
        this.createdBy = createdBy;
    }

    public User getPaidBy() {
        return paidBy;
    }

    public void setPaidBy(User paidBy) {
        this.paidBy = paidBy;
    }

    public List<Split> getSplits() {
        return splits;
    }

    public void setSplits(List<Split> splits) {
        this.splits = splits;
    }

    public Group getGroup() {
        return group;
    }

    public void setGroup(Group group) {
        this.group = group;
    }
}