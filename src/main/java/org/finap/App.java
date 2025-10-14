package org.finap;

import org.finap.dao.GoalDAO;
import org.finap.dao.TransactionDAO;
import org.finap.dao.UserDAO;
import org.finap.model.Goal;
import org.finap.model.Transaction;
import org.finap.model.User;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;

public class App {
    public static void main(String[] args) {
        executeTest();
    }

    private static void executeTest() {
        UserDAO userDAO = new UserDAO();
        GoalDAO goalDAO = new GoalDAO();
        TransactionDAO transactionDAO = new TransactionDAO();

        System.out.println("=== Criando Users ===");
        for (int i = 1; i <= 5; i++) {
            User user = new User("Usuário " + i, "user" + i + "@email.com", "senha" + i, LocalDate.now());
            userDAO.insert(user);
            System.out.println("Usuário inserido: " + user.getName());
        }

        System.out.println("=== Listando Users ===");
        List<User> users = userDAO.getAll();
        for (User u : users) {
            System.out.println("User: " + u.getName() + " (ID: " + u.getUserId() + ")");
        }

        System.out.println("=== Criando Goals ===");
        for (User user : users) {
            Goal goal = new Goal(user.getUserId(), "Goal do " + user.getName(), BigDecimal.valueOf(1000), LocalDate.now(), LocalDate.now());
            goalDAO.insert(goal);
            System.out.println("Goal inserido: " + goal.getGoalName());
        }

        System.out.println("=== Listando Goals ===");
        List<Goal> goals = goalDAO.getAll();
        for (Goal g : goals) {
            System.out.println("Goal: " + g.getGoalName() + " (UserID: " + g.getUserId() + ")");
        }

        System.out.println("=== Criando Transactions ===");
        for (int i = 1; i <= 5; i++) {
            User user = users.get(i - 1);
            Goal goal = goals.get(i - 1);
            Transaction transaction = new Transaction(user.getUserId(), goal.getGoalId(), BigDecimal.valueOf(100 * i), "INCOME", "ITAU", LocalDate.now());
            transactionDAO.insert(transaction);
            System.out.println("Transaction inserida: " + transaction.getValue() + " para Goal ID " + goal.getGoalId() + " UserID: " + user.getUserId());
        }

        System.out.println("=== Listando Transactions ===");
        List<Transaction> transactions = transactionDAO.findAll();
        for (Transaction t : transactions) {
            System.out.println("Transaction: " + t.getValue() + " (UserID: " + t.getUserId() + ", GoalID: " + t.getGoalId() + ")");
        }
    }
}
