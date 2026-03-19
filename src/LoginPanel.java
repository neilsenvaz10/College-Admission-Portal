import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

public class LoginPanel extends JPanel {
    private JTextField emailField;
    private JPasswordField passField;

    public LoginPanel(MainApplication app) {
        setLayout(null);
        setBackground(new Color(240, 248, 255)); // AliceBlue

        JLabel titleLabel = new JLabel("VESIT Admission Portal");
        titleLabel.setFont(new Font("Arial", Font.BOLD, 24));
        titleLabel.setBounds(250, 50, 300, 40);
        add(titleLabel);

        JLabel emailLabel = new JLabel("Email:");
        emailLabel.setBounds(200, 150, 100, 30);
        add(emailLabel);

        emailField = new JTextField();
        emailField.setBounds(300, 150, 200, 30);
        add(emailField);

        JLabel passLabel = new JLabel("Password:");
        passLabel.setBounds(200, 200, 100, 30);
        add(passLabel);

        passField = new JPasswordField();
        passField.setBounds(300, 200, 200, 30);
        add(passField);

        JButton loginButton = new JButton("Login");
        loginButton.setBounds(250, 280, 100, 35);
        loginButton.addActionListener((ActionEvent e) -> {
            String email = emailField.getText();
            String password = new String(passField.getPassword());
            if(email.isEmpty() || password.isEmpty()) {
                JOptionPane.showMessageDialog(this, "Please fill all fields.");
                return;
            }

            try (Connection conn = DatabaseConnection.getConnection()) {
                String sql = "SELECT id, name FROM users WHERE email=? AND password=?";
                try (PreparedStatement ps = conn.prepareStatement(sql)) {
                    ps.setString(1, email);
                    ps.setString(2, password);
                    try (ResultSet rs = ps.executeQuery()) {
                        if (rs.next()) {
                            UserSession.setSession(rs.getInt("id"), email);
                            JOptionPane.showMessageDialog(this, "Login Successful! Welcome " + rs.getString("name"));
                            emailField.setText("");
                            passField.setText("");
                            app.showPanel("Dashboard");
                        } else {
                            JOptionPane.showMessageDialog(this, "Invalid credentials.");
                        }
                    }
                }
            } catch (Exception ex) {
                ex.printStackTrace();
                JOptionPane.showMessageDialog(this, "Database error: " + ex.getMessage());
            }
        });
        add(loginButton);

        JButton registerButton = new JButton("Register");
        registerButton.setBounds(380, 280, 100, 35);
        registerButton.addActionListener((ActionEvent e) -> {
            app.showPanel("Register");
        });
        add(registerButton);
    }
}
