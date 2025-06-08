import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class UserManager {

    // Register a new user
    public static boolean register(String username, String password, String phone) {
        try (Connection conn = DatabaseManager.getConnection()) {
            String sql = "INSERT INTO users (username, password, phone, balance) VALUES (?, ?, ?, 0.0)";
            PreparedStatement pstmt = conn.prepareStatement(sql);
            pstmt.setString(1, username);
            pstmt.setString(2, password); // You can add password hashing later
            pstmt.setString(3, phone);

            pstmt.executeUpdate();
            return true;
        } catch (SQLException e) {
            System.out.println("Error registering user: " + e.getMessage());
            return false;
        }
    }

    // Login user
    public static boolean login(String username, String password) {
        try (Connection conn = DatabaseManager.getConnection()) {
            String sql = "SELECT * FROM users WHERE username = ? AND password = ?";
            PreparedStatement pstmt = conn.prepareStatement(sql);
            pstmt.setString(1, username);
            pstmt.setString(2, password); // Should use hashed password if you add hashing
            ResultSet rs = pstmt.executeQuery();

            return rs.next(); // if a user was found → login success
        } catch (SQLException e) {
            System.out.println("Error logging in: " + e.getMessage());
            return false;
        }
    }

    // Get user's balance
    public static double getBalance(String username) {
        try (Connection conn = DatabaseManager.getConnection()) {
            String sql = "SELECT balance FROM users WHERE username = ?";
            PreparedStatement pstmt = conn.prepareStatement(sql);
            pstmt.setString(1, username);
            ResultSet rs = pstmt.executeQuery();

            if (rs.next()) {
                return rs.getDouble("balance");
            } else {
                return -1;
            }
        } catch (SQLException e) {
            System.out.println("Error getting balance: " + e.getMessage());
            return -1;
        }
    }

    // Update user's balance (after deposit, withdraw, transfer)
    public static boolean updateBalance(String username, double newBalance) {
        try (Connection conn = DatabaseManager.getConnection()) {
            String sql = "UPDATE users SET balance = ? WHERE username = ?";
            PreparedStatement pstmt = conn.prepareStatement(sql);
            pstmt.setDouble(1, newBalance);
            pstmt.setString(2, username);
            pstmt.executeUpdate();
            return true;
        } catch (SQLException e) {
            System.out.println("Error updating balance: " + e.getMessage());
            return false;
        }
    }

    // Get user ID (used for transactions table)
    public static int getUserId(String username) {
        try (Connection conn = DatabaseManager.getConnection()) {
            String sql = "SELECT id FROM users WHERE username = ?";
            PreparedStatement pstmt = conn.prepareStatement(sql);
            pstmt.setString(1, username);
            ResultSet rs = pstmt.executeQuery();

            if (rs.next()) {
                return rs.getInt("id");
            } else {
                return -1;
            }
        } catch (SQLException e) {
            System.out.println("Error getting user ID: " + e.getMessage());
            return -1;
        }
    }
}
