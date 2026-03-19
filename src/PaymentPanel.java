import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

public class PaymentPanel extends JPanel {
    private JTextField cardField, expiryField, cvvField;

    public PaymentPanel(MainApplication app) {
        setLayout(null);
        setBackground(new Color(240, 248, 255));

        JLabel titleLabel = new JLabel("Payment Gateway");
        titleLabel.setFont(new Font("Arial", Font.BOLD, 22));
        titleLabel.setBounds(300, 30, 250, 30);
        add(titleLabel);

        JLabel feeLabel = new JLabel("Application Fee: ₹1500");
        feeLabel.setFont(new Font("Arial", Font.PLAIN, 18));
        feeLabel.setBounds(300, 80, 250, 30);
        feeLabel.setForeground(Color.RED);
        add(feeLabel);

        JLabel cardLabel = new JLabel("Card Number:");
        cardLabel.setBounds(200, 150, 150, 30);
        add(cardLabel);
        cardField = new JTextField();
        cardField.setBounds(350, 150, 250, 30);
        add(cardField);

        JLabel expiryLabel = new JLabel("Expiry (MM/YY):");
        expiryLabel.setBounds(200, 200, 150, 30);
        add(expiryLabel);
        expiryField = new JTextField();
        expiryField.setBounds(350, 200, 250, 30);
        add(expiryField);

        JLabel cvvLabel = new JLabel("CVV:");
        cvvLabel.setBounds(200, 250, 150, 30);
        add(cvvLabel);
        cvvField = new JTextField();
        cvvField.setBounds(350, 250, 250, 30);
        add(cvvField);

        JButton payBtn = new JButton("Pay Now");
        payBtn.setBounds(300, 350, 100, 40);
        payBtn.addActionListener((ActionEvent e) -> processPayment(app));
        add(payBtn);

        JButton backBtn = new JButton("Back");
        backBtn.setBounds(450, 350, 100, 40);
        backBtn.addActionListener((ActionEvent e) -> app.showPanel("Dashboard"));
        add(backBtn);
    }

    private void processPayment(MainApplication app) {
        if(cardField.getText().isEmpty() || expiryField.getText().isEmpty() || cvvField.getText().isEmpty()) {
            JOptionPane.showMessageDialog(this, "Please fill in all payment details.");
            return;
        }

        try (Connection conn = DatabaseConnection.getConnection()) {
            String checkSql = "SELECT status FROM applications WHERE user_id = ?";
            try (PreparedStatement checkPs = conn.prepareStatement(checkSql)) {
                checkPs.setInt(1, UserSession.getUserId());
                try(ResultSet rs = checkPs.executeQuery()) {
                    if (rs.next()) {
                        if ("Paid".equals(rs.getString("status"))) {
                            JOptionPane.showMessageDialog(this, "Fee is already paid.");
                            return;
                        }
                    } else {
                        JOptionPane.showMessageDialog(this, "Please apply for a course first.");
                        return;
                    }
                }
            }

            String sql = "UPDATE applications SET status='Paid' WHERE user_id=?";
            try (PreparedStatement ps = conn.prepareStatement(sql)) {
                ps.setInt(1, UserSession.getUserId());
                ps.executeUpdate();
                JOptionPane.showMessageDialog(this, "Payment Successful!");
                cardField.setText("");
                expiryField.setText("");
                cvvField.setText("");
                app.showPanel("Dashboard");
            }
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, "Database Error: " + ex.getMessage());
        }
    }
}
