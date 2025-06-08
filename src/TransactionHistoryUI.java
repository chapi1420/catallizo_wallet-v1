import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class TransactionHistoryUI extends JFrame {

    private String username;

    public TransactionHistoryUI(String username) {
        this.username = username;

        setTitle("Transaction History - " + username);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE); // Don't exit the app, just close this window
        setSize(600, 400);
        setLocationRelativeTo(null);

        // Create table
        String[] columnNames = {"ID", "Type", "Amount", "Timestamp", "Description"};
        DefaultTableModel tableModel = new DefaultTableModel(columnNames, 0);
        JTable table = new JTable(tableModel);

        // Load transactions from DB
        loadTransactions(tableModel);

        // ScrollPane for table
        JScrollPane scrollPane = new JScrollPane(table);

        add(scrollPane, BorderLayout.CENTER);

        setVisible(true);
    }

    private void loadTransactions(DefaultTableModel tableModel) {
        try (Connection conn = DatabaseManager.getConnection()) {
            String sql = "SELECT id, type, amount, timestamp, description " +
                    "FROM transactions WHERE user_id = ? ORDER BY timestamp DESC";
            PreparedStatement pstmt = conn.prepareStatement(sql);
            pstmt.setInt(1, UserManager.getUserId(username));
            ResultSet rs = pstmt.executeQuery();

            while (rs.next()) {
                int id = rs.getInt("id");
                String type = rs.getString("type");
                double amount = rs.getDouble("amount");
                String timestamp = rs.getString("timestamp");
                String description = rs.getString("description");

                Object[] rowData = {id, type, String.format("%.2f", amount), timestamp, description};
                tableModel.addRow(rowData);
            }

        } catch (SQLException e) {
            System.out.println("Error loading transaction history: " + e.getMessage());
        }
    }
}
