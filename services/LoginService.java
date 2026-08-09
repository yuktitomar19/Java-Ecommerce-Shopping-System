package services;

import javax.swing.*;
import java.sql.*;

public class LoginService {
static final String DB_URL = "jdbc:mysql://localhost:3306/ecommerce_db";
static final String DB_USER = "root";
static final String DB_PASS = System.getenv("DB_PASSWORD");

    public static boolean login(String username, String password, String role) {
        try (Connection conn = DriverManager.getConnection(DB_URL, DB_USER, DB_PASS)) {
            String sql = "SELECT role FROM users WHERE username=? AND password=?";
            PreparedStatement stmt = conn.prepareStatement(sql);
            stmt.setString(1, username);
            stmt.setString(2, password);

            ResultSet rs = stmt.executeQuery();

            if (rs.next()) {
                String dbRole = rs.getString("role");
                return dbRole.equalsIgnoreCase(role);
            }
        } catch (SQLException ex) {
            ex.printStackTrace();
            JOptionPane.showMessageDialog(null, "⚠ Database error: " + ex.getMessage());
        }
        return false;
    }

    public static boolean signup(String username, String password, String role) {
        try (Connection conn = DriverManager.getConnection(DB_URL, DB_USER, DB_PASS)) {

            // Check if the username already exists
            String checkSql = "SELECT * FROM users WHERE username=?";
            PreparedStatement checkStmt = conn.prepareStatement(checkSql);
            checkStmt.setString(1, username);
            ResultSet rs = checkStmt.executeQuery();

            if (rs.next()) {
                // Username exists
                return false;
            }

            // Insert the new user
            String insertSql = "INSERT INTO users (username, password, role) VALUES (?, ?, ?)";
            PreparedStatement insertStmt = conn.prepareStatement(insertSql);
            insertStmt.setString(1, username);
            insertStmt.setString(2, password);
            insertStmt.setString(3, role);

            int rowsInserted = insertStmt.executeUpdate();
            return rowsInserted > 0;

        } catch (SQLException ex) {
            ex.printStackTrace();
            JOptionPane.showMessageDialog(null, "⚠ Database error: " + ex.getMessage());
        }
        return false;
    }
}
