package org.finap.dao;

import org.finap.factory.ConnectionFactory;
import org.finap.model.Transaction;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class TransactionDAO {

    private static final String SQL_INSERT = "INSERT INTO T_TRANSACTION (transaction_id, user_id, goal_id, value, type, bank, created_at) VALUES (SQ_TRANSACTION.NEXTVAL, ?, ?, ?, ?, ?, SYSDATE)";

    private static final String SQL_FIND_ALL = "SELECT transaction_id, user_id, goal_id, value, type, bank, created_at FROM T_TRANSACTION";

    public void insert(Transaction t) {
        try (Connection conn = ConnectionFactory.getConnection(); PreparedStatement ps =
                conn.prepareStatement(SQL_INSERT)) {
            ps.setLong(1, t.getUserId());
            ps.setLong(2, t.getGoalId());
            ps.setBigDecimal(3, t.getValue());
            ps.setString(4, t.getType());
            ps.setString(5, t.getBank());
            ps.executeUpdate();
        } catch (SQLException e) {
            System.out.println(e.getMessage());
        }
    }

    public List<Transaction> findAll() {
        List<Transaction> list = new ArrayList<>();
        try (Connection conn = ConnectionFactory.getConnection(); Statement st =
                conn.createStatement(); ResultSet rs = st.executeQuery(SQL_FIND_ALL)) {
            while (rs.next()) {
                Transaction t = new Transaction(
                        rs.getLong("transaction_id"),
                        rs.getLong("user_id"),
                        rs.getLong("goal_id"),
                        rs.getBigDecimal("value"),
                        rs.getString("type"),
                        rs.getString("bank"),
                        rs.getDate("created_at").toLocalDate());
                list.add(t);
            }
        } catch (SQLException e) {
            System.out.println(e.getMessage());
        }
        return list;
    }
}
