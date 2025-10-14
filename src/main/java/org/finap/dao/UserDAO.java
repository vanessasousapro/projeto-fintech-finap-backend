package org.finap.dao;

import org.finap.factory.ConnectionFactory;
import org.finap.model.User;

import java.sql.*;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.logging.Level;
import java.util.logging.Logger;

public class UserDAO {

    private static final String SQL_INSERT =
            "INSERT INTO T_USER (user_id, name, email, password, created_at) " +
                    "VALUES (SQ_USER.NEXTVAL, ?, ?, ?, SYSDATE)";
    private static final String SQL_SELECT_ALL =
            "SELECT user_id, name, email, password, created_at FROM T_USER ORDER BY user_id";

    public void insert(User user) {
        try (Connection conn = ConnectionFactory.getConnection();
             PreparedStatement stmt = conn.prepareStatement(SQL_INSERT)) {

            stmt.setString(1, user.getName());
            stmt.setString(2, user.getEmail());
            stmt.setString(3, user.getPassword());
            stmt.executeUpdate();

        } catch (SQLException e) {
            System.out.println(e.getMessage());
        }
    }

    public List<User> getAll() {
        List<User> users = new ArrayList<>();

        try (Connection conn = ConnectionFactory.getConnection();
             PreparedStatement stmt = conn.prepareStatement(SQL_SELECT_ALL);
             ResultSet rs = stmt.executeQuery()) {
            while (rs.next()) {
                Long id = rs.getLong("user_id");
                String nome = rs.getString("name");
                String email = rs.getString("email");
                String senha = rs.getString("password");

                LocalDate dataCriacao = rs.getDate("created_at").toLocalDate();

                User user = new User(id, nome, email, senha, dataCriacao);
                users.add(user);
            }

        } catch (SQLException e) {
            System.out.println(e.getMessage());
        }

        return users;
    }
}

