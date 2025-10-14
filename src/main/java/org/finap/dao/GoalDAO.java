package org.finap.dao;

import org.finap.factory.ConnectionFactory;
import org.finap.model.Goal;

import java.math.BigDecimal;
import java.sql.*;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.logging.Level;
import java.util.logging.Logger;

public class GoalDAO {

    private static final String SQL_INSERT = "INSERT INTO T_GOAL_FINANCIAL (goal_id, user_id, goal_name, value_target, date_goal, created_at) VALUES (SQ_GOAL.NEXTVAL, ?, ?, ?, ?, SYSDATE)";
    private static final String SQL_FIND_ALL = "SELECT goal_id, user_id, goal_name, value_target, date_goal, created_at FROM T_GOAL_FINANCIAL";

    public void insert(Goal goal) {
        try (Connection c = ConnectionFactory.getConnection();
             PreparedStatement ps = c.prepareStatement(SQL_INSERT)) {
            ps.setLong(1, goal.getUserId());
            ps.setString(2, goal.getGoalName());
            ps.setBigDecimal(3, goal.getValueTarget());
            ps.setDate(4, goal.getDateGoal() != null ? Date.valueOf(goal.getDateGoal()) : null);
            ps.executeUpdate();
        } catch (SQLException e) {
            System.out.println(e.getMessage());
        }
    }

    public List<Goal> getAll() {
        List<Goal> goals = new ArrayList<>();

        try (Connection conn = ConnectionFactory.getConnection();
             PreparedStatement stmt = conn.prepareStatement(SQL_FIND_ALL);
             ResultSet rs = stmt.executeQuery()) {
            while (rs.next()) {
                long id = rs.getInt("goal_id");
                long userId = rs.getInt("user_id");
                String goalName = rs.getString("goal_name");
                BigDecimal valueTarget = rs.getBigDecimal("value_target");
                LocalDate dateGoal = rs.getDate("date_goal").toLocalDate();
                LocalDate dataCriacao = rs.getDate("created_at").toLocalDate();

                Goal goal = new Goal(id, userId, goalName, valueTarget, dateGoal, dataCriacao);
                goals.add(goal);
            }

        } catch (SQLException e) {
            System.out.println(e.getMessage());
        }

        return goals;
    }
}
