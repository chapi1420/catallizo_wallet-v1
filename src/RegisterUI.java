import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class RegisterUI extends JFrame {

    private JTextField usernameField;
    private JPasswordField passwordField;
    private JTextField phoneField;

    public RegisterUI() {
        setTitle("Mobile Wallet - Register");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(300, 250);
        setLocationRelativeTo(null); // center the window

        // Panel with GridLayout
        JPanel panel = new JPanel(new GridLayout(7, 1, 5, 5));
        panel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

        // Fields
        usernameField = new JTextField();
        passwordField = new JPasswordField();
        phoneField = new JTextField();

        // Buttons
        JButton registerButton = new JButton("Register");
        JButton backButton = new JButton("Back to Login");

        // Add components to panel
        panel.add(new JLabel("Username:"));
        panel.add(usernameField);
        panel.add(new JLabel("Password:"));
        panel.add(passwordField);
        panel.add(new JLabel("Phone Number:"));
        panel.add(phoneField);

        panel.add(registerButton);
        panel.add(backButton);

        // Add panel to frame
        add(panel);

        // Button Actions
        registerButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                handleRegister();
            }
        });

        backButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                dispose(); // close current window
                new LoginUI(); // open login window
            }
        });

        setVisible(true);
    }

    private void handleRegister() {
        String username = usernameField.getText();
        String password = new String(passwordField.getPassword());
        String phone = phoneField.getText();

        if (username.isEmpty() || password.isEmpty() || phone.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Please fill all fields.");
            return;
        }

        if (UserManager.register(username, password, phone)) {
            JOptionPane.showMessageDialog(this, "Registration successful! You can now log in.");
            dispose();
            new LoginUI();
        } else {
            JOptionPane.showMessageDialog(this, "Registration failed. Username might already exist.");
        }
    }
}
