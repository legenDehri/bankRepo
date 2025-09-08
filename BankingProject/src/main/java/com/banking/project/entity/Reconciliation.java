package com.banking.project.entity;
import java.time.LocalDateTime;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name = "reconciliation")
public class Reconciliation {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "account_id")
    private Long accountId;

    @Column(name = "expected_balance")
    private Double expectedBalance;

    @Column(name = "actual_balance")
    private Double actualBalance;

    private Double delta;

    @Column(name = "window_start")
    private LocalDateTime windowStart;

    @Column(name = "window_end")
    private LocalDateTime windowEnd;

    @Column(name = "created_at")
    private LocalDateTime createdAt;

    private String status;

    // Getters and Setters
    // generate all getters and setters here
    public Long getId() {
        return id;
    }
    public void setId(Long id) {
        this.id = id;
    }
    public Long getAccountId() {
        return accountId;
    }
    public void setAccountId(Long accountId) {
        this.accountId = accountId;
    }
    public Double getExpectedBalance() {
        return expectedBalance;
    }
    public void setExpectedBalance(Double expectedBalance) {
        this.expectedBalance = expectedBalance;
    }
    public Double getActualBalance() {
        return actualBalance;
    }
    public void setActualBalance(Double actualBalance) {
        this.actualBalance = actualBalance;
    }
    public Double getDelta() {
        return delta;
    }
    public void setDelta(Double delta) {
        this.delta = delta;
    }
    public LocalDateTime getWindowStart() {
        return windowStart;
    }
    public void setWindowStart(LocalDateTime windowStart) {
        this.windowStart = windowStart;
    }
    public LocalDateTime getWindowEnd() {
        return windowEnd;
    }
    public void setWindowEnd(LocalDateTime windowEnd) {
        this.windowEnd = windowEnd;
    }
    public LocalDateTime getCreatedAt() {
        return createdAt;
    }
    public void setCreatedAt(LocalDateTime createdAt) {
        this.createdAt = createdAt;
    }
    public String getStatus() {
        return status;
    }
    public void setStatus(String status) {
        this.status = status;
    }

    
}