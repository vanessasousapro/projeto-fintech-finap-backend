package org.finap.model;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.Objects;

public class Goal {
    private Long goalId;
    private Long userId;
    private String goalName;
    private BigDecimal valueTarget;
    private LocalDate dateGoal;
    private LocalDate createdAt;

    public Goal() {
    }

    public Goal(Long goalId, Long userId, String goalName, BigDecimal valueTarget, LocalDate
            dateGoal, LocalDate createdAt) {
        this.goalId = goalId;
        this.userId = userId;
        this.goalName = goalName;
        this.valueTarget = valueTarget;
        this.dateGoal = dateGoal;
        this.createdAt = createdAt;
    }

    public Goal(Long userId, String goalName, BigDecimal valueTarget, LocalDate
            dateGoal, LocalDate createdAt) {
        this.userId = userId;
        this.goalName = goalName;
        this.valueTarget = valueTarget;
        this.dateGoal = dateGoal;
        this.createdAt = createdAt;
    }

    public Long getGoalId() {
        return goalId;
    }

    public Long getUserId() {
        return userId;
    }

    public void setUserId(Long userId) {
        this.userId = userId;
    }

    public String getGoalName() {
        return goalName;
    }

    public void setGoalName(String goalName) {
        this.goalName = goalName;
    }

    public BigDecimal getValueTarget() {
        return valueTarget;
    }

    public void setValueTarget(BigDecimal valueTarget) {
        this.valueTarget = valueTarget;
    }

    public LocalDate getDateGoal() {
        return dateGoal;
    }

    public void setDateGoal(LocalDate dateGoal) {
        this.dateGoal = dateGoal;
    }

    public LocalDate getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(LocalDate createdAt) {
        this.createdAt = createdAt;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Goal goal = (Goal) o;
        return Objects.equals(goalId, goal.goalId);
    }

    @Override
    public int hashCode() {
        return Objects.hash(goalId);
    }

    @Override
    public String toString() {
        return "Goal{" +
                "goalId=" + goalId +
                ", userId=" + userId +
                ", goalName='" + goalName + '\'' +
                ", valueTarget=" + valueTarget +
                ", dateGoal=" + dateGoal +
                ", createdAt=" + createdAt +
                '}';
    }
}
