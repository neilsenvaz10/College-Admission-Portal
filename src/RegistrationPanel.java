import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.sql.Connection;
import java.sql.PreparedStatement;

public class RegistrationPanel extends JPanel {
    private JTextField nameField, emailField, phoneField, dobField, cetField, boardsField;
    private JPasswordField passField, confirmField;

    public RegistrationPanel(MainApplication app) {
        setLayout(null);
        setBackground(new Color(240, 248, 255));

        JLabel titleLabel = new JLabel("New User Registration");
        titleLabel.setFont(new Font("Arial", Font.BOLD, 22));
        titleLabel.setBounds(250, 20, 300, 30);
        add(titleLabel);

        int y = 70;
        int gap = 40;

        addLabel("Name:", 200, y);
        nameField = addTextField(350, y);
        y += gap;

        addLabel("Email:", 200, y);
        emailField = addTextField(350, y);
        y += gap;

        addLabel("Phone:", 200, y);
        phoneField = addTextField(350, y);
        y += gap;

        addLabel("DOB (yyyy-mm-dd):", 200, y);
        dobField = addTextField(350, y);
        y += gap;

        addLabel("CET Score:", 200, y);
        cetField = addTextField(350, y);
        y += gap;

        addLabel("Boards Score:", 200, y);
        boardsField = addTextField(350, y);
        y += gap;

        addLabel("Password:", 200, y);
        passField = new JPasswordField();
        passField.setBounds(350, y, 200, 30);
        add(passField);
        y += gap;

        addLabel("Confirm Password:", 200, y);
        confirmField = new JPasswordField();
        confirmField.setBounds(350, y, 200, 30);
        add(confirmField);

        JButton submitBtn = new JButton("Submit");
        submitBtn.setBounds(250, 430, 100, 35);
        submitBtn.addActionListener((ActionEvent e) -> registerUser(app));
        add(submitBtn);

        JButton backBtn = new JButton("Back");
        backBtn.setBounds(400, 430, 100, 35);
        backBtn.addActionListener((ActionEvent e) -> app.showPanel("Login"));
        add(backBtn);
    }

    private void addLabel(String text, int x, int y) {
        JLabel label = new JLabel(text);
        label.setBounds(x, y, 150, 30);
        add(label);
    }

    private JTextField addTextField(int x, int y) {
        JTextField tf = new JTextField();
        tf.setBounds(x, y, 200, 30);
        add(tf);
        return tf;
    }

    private void registerUser(MainApplication app) {
        String pass = new String(passField.getPassword());
        String confirm = new String(confirmField.getPassword());

        if (nameField.getText().isEmpty() || emailField.getText().isEmpty() || pass.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Name, Email and Password are required.");
            return;
        }

        if (!pass.equals(confirm)) {
            JOptionPane.showMessageDialog(this, "Passwords do not match!");
            return;
        }

        try (Connection conn = DatabaseConnection.getConnection()) {
            String sql = "INSERT INTO users (name, email, phone, dob, cet_score, boards_score, password) VALUES (?, ?, ?, ?::DATE, ?, ?, ?)";
            try (PreparedStatement ps = conn.prepareStatement(sql)) {
                ps.setString(1, nameField.getText());
                ps.setString(2, emailField.getText());
                ps.setString(3, phoneField.getText());
                ps.setString(4, dobField.getText());
                ps.setFloat(5, Float.parseFloat(cetField.getText().isEmpty() ? "0" : cetField.getText()));
                ps.setFloat(6, Float.parseFloat(boardsField.getText().isEmpty() ? "0" : boardsField.getText()));
                ps.setString(7, pass);

                ps.executeUpdate();
                JOptionPane.showMessageDialog(this, "Registration Successful!");
                app.showPanel("Login");
            }
        } catch (Exception ex) {
            ex.printStackTrace();
            JOptionPane.showMessageDialog(this, "Error: " + ex.getMessage());
        }
    }
}
