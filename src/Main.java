
public class Main {
    public static void main(String[] args) {
        DatabaseManager.initializeDatabase();

        // Launch your GUI here (start with LoginUI, for example)
        javax.swing.SwingUtilities.invokeLater(() -> {
            new LoginUI();
        });
    }
}
