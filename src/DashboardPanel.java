import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

public class DashboardPanel extends JPanel {
    private JLabel welcomeLabel;
    private JLabel statusLabel;
    private JComboBox<String> courseCombo;
    private MainApplication app;

    public DashboardPanel(MainApplication app) {
        this.app = app;
        setLayout(null);
        setBackground(new Color(240, 248, 255));

        welcomeLabel = new JLabel("Welcome!");
        welcomeLabel.setFont(new Font("Arial", Font.BOLD, 20));
        welcomeLabel.setBounds(50, 30, 400, 30);
        add(welcomeLabel);

        statusLabel = new JLabel("Application Status: Not Applied");
        statusLabel.setBounds(50, 70, 400, 30);
        statusLabel.setForeground(Color.BLUE);
        add(statusLabel);

        JLabel selectLabel = new JLabel("Select Course:");
        selectLabel.setBounds(200, 150, 150, 30);
        add(selectLabel);

        String[] courses = {
                "Computer Science Engineering", 
                "Information Technology", 
                "Electronics Engineering", 
                "Mechanical Engineering"
        };
        courseCombo = new JComboBox<>(courses);
        courseCombo.setBounds(350, 150, 250, 30);
        add(courseCombo);

        JButton applyBtn = new JButton("Apply");
        applyBtn.setBounds(200, 250, 150, 40);
        applyBtn.addActionListener((ActionEvent e) -> applyCourse());
        add(applyBtn);

        JButton paymentBtn = new JButton("Make Payment");
        paymentBtn.setBounds(400, 250, 150, 40);
        paymentBtn.addActionListener((ActionEvent e) -> app.showPanel("Payment"));
        add(paymentBtn);

        JButton logoutBtn = new JButton("Logout");
        logoutBtn.setBounds(650, 30, 100, 30);
        logoutBtn.addActionListener((ActionEvent e) -> {
            UserSession.clearSession();
            app.showPanel("Login");
        });
        add(logoutBtn);
    }

    public void refresh() {
        if (UserSession.getEmail() != null) {
            welcomeLabel.setText("Welcome, " + UserSession.getEmail() + "!");
            checkApplicationStatus();
        }
    }

    private void checkApplicationStatus() {
        try (Connection conn = DatabaseConnection.getConnection()) {
            String sql = "SELECT course_name, status FROM applications WHERE user_id = ?";
            try (PreparedStatement ps = conn.prepareStatement(sql)) {
                ps.setInt(1, UserSession.getUserId());
                try (ResultSet rs = ps.executeQuery()) {
                    if (rs.next()) {
                        statusLabel.setText("Applied for: " + rs.getString("course_name") + " (" + rs.getString("status") + ")");
                    } else {
                        statusLabel.setText("Application Status: Not Applied");
                    }
                }
            }
        } catch (Exception ex) {
            ex.printStackTrace();
        }
    }

    private void applyCourse() {
        String selectedCourse = (String) courseCombo.getSelectedItem();
        try (Connection conn = DatabaseConnection.getConnection()) {
            // Check if already applied
            String checkSql = "SELECT * FROM applications WHERE user_id = ?";
            try(PreparedStatement checkPs = conn.prepareStatement(checkSql)) {
                checkPs.setInt(1, UserSession.getUserId());
                try(ResultSet rs = checkPs.executeQuery()) {
                    if(rs.next()) {
                        JOptionPane.showMessageDialog(this, "You have already applied for " + rs.getString("course_name") + ".");
                        return;
                    }
                }
            }

            String sql = "INSERT INTO applications (user_id, course_name, status) VALUES (?, ?, 'Applied')";
            try (PreparedStatement ps = conn.prepareStatement(sql)) {
                ps.setInt(1, UserSession.getUserId());
                ps.setString(2, selectedCourse);
                ps.executeUpdate();
                JOptionPane.showMessageDialog(this, "Successfully applied for " + selectedCourse);
                refresh();
            }
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, "Database Error: " + ex.getMessage());
        }
    }
}
