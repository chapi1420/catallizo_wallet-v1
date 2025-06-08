import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.sql.Timestamp;

public class DashboardUI extends JFrame {

    private String username;
    private JLabel balanceLabel;

    public DashboardUI(String username) {
        this.username = username;

        setTitle("Mobile Wallet - Dashboard");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(400, 300);
        setLocationRelativeTo(null);

        JPanel panel = new JPanel(new GridLayout(6, 1, 10, 10));
        panel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

        balanceLabel = new JLabel();
        updateBalanceLabel();

        JButton depositButton = new JButton("Deposit");
        JButton withdrawButton = new JButton("Withdraw");
        JButton transferButton = new JButton("Transfer");
        JButton historyButton = new JButton("View Transaction History");
        JButton logoutButton = new JButton("Logout");

        panel.add(balanceLabel);
        panel.add(depositButton);
        panel.add(withdrawButton);
        panel.add(transferButton);
        panel.add(historyButton);
        panel.add(logoutButton);

        add(panel);

        depositButton.addActionListener(e -> handleDeposit());
        withdrawButton.addActionListener(e -> handleWithdraw());
        transferButton.addActionListener(e -> handleTransfer());
        historyButton.addActionListener(e -> handleViewHistory());
        logoutButton.addActionListener(e -> {
            dispose();
            new LoginUI();
        });

        setVisible(true);
    }

    private void updateBalanceLabel() {
        double balance = UserManager.getBalance(username);
        balanceLabel.setText("Current Balance: $" + String.format("%.2f", balance));
    }

    private void handleDeposit() {
        String input = JOptionPane.showInputDialog(this, "Enter amount to deposit:");
        if (input != null && !input.isEmpty()) {
            try {
                double amount = Double.parseDouble(input);
                if (amount <= 0) {
                    JOptionPane.showMessageDialog(this, "Amount must be positive.");
                    return;
                }
                double currentBalance = UserManager.getBalance(username);
                double newBalance = currentBalance + amount;
                if (UserManager.updateBalance(username, newBalance)) {
                    saveTransaction("Deposit", amount, "Deposited funds");
                    updateBalanceLabel();
                    JOptionPane.showMessageDialog(this, "Deposit successful.");
                }
            } catch (NumberFormatException e) {
                JOptionPane.showMessageDialog(this, "Invalid amount.");
            }
        }
    }

    private void handleWithdraw() {
        String input = JOptionPane.showInputDialog(this, "Enter amount to withdraw:");
        if (input != null && !input.isEmpty()) {
            try {
                double amount = Double.parseDouble(input);
                if (amount <= 0) {
                    JOptionPane.showMessageDialog(this, "Amount must be positive.");
                    return;
                }
                double currentBalance = UserManager.getBalance(username);
                if (amount > currentBalance) {
                    JOptionPane.showMessageDialog(this, "Insufficient balance.");
                    return;
                }
                double newBalance = currentBalance - amount;
                if (UserManager.updateBalance(username, newBalance)) {
                    saveTransaction("Withdraw", amount, "Withdrawn funds");
                    updateBalanceLabel();
                    JOptionPane.showMessageDialog(this, "Withdrawal successful.");
                }
            } catch (NumberFormatException e) {
                JOptionPane.showMessageDialog(this, "Invalid amount.");
            }
        }
    }

    private void handleTransfer() {
        String recipientUsername = JOptionPane.showInputDialog(this, "Enter recipient username:");
        if (recipientUsername == null || recipientUsername.isEmpty()) {
            return;
        }
        if (recipientUsername.equals(username)) {
            JOptionPane.showMessageDialog(this, "Cannot transfer to yourself.");
            return;
        }

        String input = JOptionPane.showInputDialog(this, "Enter amount to transfer:");
        if (input != null && !input.isEmpty()) {
            try {
                double amount = Double.parseDouble(input);
                if (amount <= 0) {
                    JOptionPane.showMessageDialog(this, "Amount must be positive.");
                    return;
                }
                double senderBalance = UserManager.getBalance(username);
                if (amount > senderBalance) {
                    JOptionPane.showMessageDialog(this, "Insufficient balance.");
                    return;
                }

                // Check if recipient exists
                int recipientId = UserManager.getUserId(recipientUsername);
                if (recipientId == -1) {
                    JOptionPane.showMessageDialog(this, "Recipient not found.");
                    return;
                }

                // Perform transfer
                double newSenderBalance = senderBalance - amount;
                double recipientBalance = UserManager.getBalance(recipientUsername);
                double newRecipientBalance = recipientBalance + amount;

                // Update both balances
                if (UserManager.updateBalance(username, newSenderBalance)
                        && UserManager.updateBalance(recipientUsername, newRecipientBalance)) {

                    saveTransaction("Transfer", amount, "Transferred to " + recipientUsername);
                    saveTransactionForRecipient(recipientUsername, amount, "Received from " + username);

                    updateBalanceLabel();
                    JOptionPane.showMessageDialog(this, "Transfer successful.");
                }

            } catch (NumberFormatException e) {
                JOptionPane.showMessageDialog(this, "Invalid amount.");
            }
        }
    }

    private void handleViewHistory() {
        new TransactionHistoryUI(username);
    }

    private void saveTransaction(String type, double amount, String description) {
        try (Connection conn = DatabaseManager.getConnection()) {
            String sql = "INSERT INTO transactions (user_id, type, amount, description) VALUES (?, ?, ?, ?)";
            PreparedStatement pstmt = conn.prepareStatement(sql);
            pstmt.setInt(1, UserManager.getUserId(username));
            pstmt.setString(2, type);
            pstmt.setDouble(3, amount);
            pstmt.setString(4, description);
            pstmt.executeUpdate();
        } catch (SQLException e) {
            System.out.println("Error saving transaction: " + e.getMessage());
        }
    }

    private void saveTransactionForRecipient(String recipientUsername, double amount, String description) {
        try (Connection conn = DatabaseManager.getConnection()) {
            String sql = "INSERT INTO transactions (user_id, type, amount, description) VALUES (?, ?, ?, ?)";
            PreparedStatement pstmt = conn.prepareStatement(sql);
            pstmt.setInt(1, UserManager.getUserId(recipientUsername));
            pstmt.setString(2, "Transfer");
            pstmt.setDouble(3, amount);
            pstmt.setString(4, description);
            pstmt.executeUpdate();
        } catch (SQLException e) {
            System.out.println("Error saving recipient transaction: " + e.getMessage());
        }
    }
}
