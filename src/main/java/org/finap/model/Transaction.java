package org.finap.model;

import java.math.BigDecimal;
import java.sql.Date;
import java.time.LocalDate;

public class Transaction {
    private Long transactionId;
    private Long userId;
    private Long goalId;
    private BigDecimal value;
    private String type;
    private String bank;
    private LocalDate createdAt;

    public Transaction() {
    }

    public Transaction(Long transactionId, Long userId, Long goalId, BigDecimal value, String type, String bank, LocalDate createdAt) {
        this.transactionId = transactionId;
        this.userId = userId;
        this.goalId = goalId;
        this.value = value;
        this.type = type;
        this.bank = bank;
        this.createdAt = createdAt;
    }

    public Transaction(Long userId, Long goalId, BigDecimal value, String type, String bank, LocalDate createdAt) {
        this.userId = userId;
        this.goalId = goalId;
        this.value = value;
        this.type = type;
        this.bank = bank;
        this.createdAt = createdAt;
    }

    public Long getTransactionId() {
        return transactionId;
    }

    public Long getUserId() {
        return userId;
    }

    public void setUserId(Long userId) {
        this.userId = userId;
    }

    public Long getGoalId() {
        return goalId;
    }

    public void setGoalId(Long goalId) {
        this.goalId = goalId;
    }

    public BigDecimal getValue() {
        return value;
    }

    public void setValue(BigDecimal value) {
        this.value = value;
    }

    public String getType() {
        return type;
    }

    public void setType(String type) {
        this.type = type;
    }

    public String getBank() {
        return bank;
    }

    public void setBank(String bank) {
        this.bank = bank;
    }

    public LocalDate getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(LocalDate createdAt) {
        this.createdAt = createdAt;
    }

    @Override
    public String toString() {
        return "Transaction{" +
                "transactionId=" + transactionId +
                ", userId=" + userId +
                ", goalId=" + goalId +
                ", value=" + value +
                ", type='" + type + '\'' +
                ", bank='" + bank + '\'' +
                ", createdAt=" + createdAt +
                '}';
    }
}
