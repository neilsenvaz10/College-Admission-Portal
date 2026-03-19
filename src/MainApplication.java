import javax.swing.*;
import java.awt.*;

public class MainApplication extends JFrame {
    private CardLayout cardLayout;
    private JPanel mainPanel;

    public MainApplication() {
        setTitle("VESIT Admission Portal");
        setSize(800, 600);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        cardLayout = new CardLayout();
        mainPanel = new JPanel(cardLayout);

        // Add all panels
        mainPanel.add(new LoginPanel(this), "Login");
        mainPanel.add(new RegistrationPanel(this), "Register");
        mainPanel.add(new DashboardPanel(this), "Dashboard");
        mainPanel.add(new PaymentPanel(this), "Payment");

        add(mainPanel);
        cardLayout.show(mainPanel, "Login");
    }

    public void showPanel(String panelName) {
        cardLayout.show(mainPanel, panelName);
        if (panelName.equals("Dashboard")) {
            // Need to refresh dashboard
            for (Component comp : mainPanel.getComponents()) {
                if (comp instanceof DashboardPanel) {
                    ((DashboardPanel) comp).refresh();
                }
            }
        }
    }

    public static void main(String[] args) {
        try {
            UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName());
        } catch (Exception e) {}

        SwingUtilities.invokeLater(() -> {
            new MainApplication().setVisible(true);
        });
    }
}
