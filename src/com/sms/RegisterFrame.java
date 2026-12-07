
package com.sms;

import javax.swing.*;
import java.awt.*;

import com.sms.dao.AdminDAO;
import com.sms.model.Admin;

public class RegisterFrame extends JFrame {

    private static final long serialVersionUID = 1L;

    private JTextField txtName;
    private JTextField txtUsername;
    private JPasswordField txtPassword;
    private JPasswordField txtConfirmPassword;

    private AdminDAO dao = new AdminDAO();

    private final Color NAVY = new Color(28, 43, 75);
    private final Color BLUE = new Color(48, 91, 150);
    private final Color LIGHT_BG = new Color(240, 244, 249);
    private final Color WHITE = Color.WHITE;

    public RegisterFrame() {

        setTitle("Admin Registration");
        setSize(450, 430);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setResizable(false);

        JPanel mainPanel = new JPanel(new BorderLayout());
        mainPanel.setBackground(LIGHT_BG);

        // Header
        JPanel header = new JPanel(new GridLayout(2, 1));
        header.setBackground(NAVY);
        header.setPreferredSize(new Dimension(450, 85));

        JLabel title = new JLabel(
                "ADMIN REGISTRATION",
                SwingConstants.CENTER);

        title.setFont(new Font("Arial", Font.BOLD, 22));
        title.setForeground(WHITE);

        JLabel subtitle = new JLabel(
                "Create Your Administrator Account",
                SwingConstants.CENTER);

        subtitle.setFont(new Font("Arial", Font.PLAIN, 13));
        subtitle.setForeground(WHITE);

        header.add(title);
        header.add(subtitle);

        mainPanel.add(header, BorderLayout.NORTH);

        // Registration Form
        JPanel formPanel = new JPanel(new GridLayout(4, 2, 12, 18));

        formPanel.setBackground(WHITE);
        formPanel.setBorder(BorderFactory.createEmptyBorder(
                30, 30, 25, 30));

        txtName = new JTextField();
        txtUsername = new JTextField();
        txtPassword = new JPasswordField();
        txtConfirmPassword = new JPasswordField();

        addField(formPanel, "Full Name:", txtName);
        addField(formPanel, "Username:", txtUsername);
        addField(formPanel, "Password:", txtPassword);
        addField(formPanel, "Confirm Password:", txtConfirmPassword);

        mainPanel.add(formPanel, BorderLayout.CENTER);

        // Buttons
        JPanel buttonPanel = new JPanel(
                new FlowLayout(FlowLayout.CENTER, 15, 15));

        buttonPanel.setBackground(LIGHT_BG);

        JButton btnRegister = new JButton("Register");
        JButton btnBack = new JButton("Back to Login");

        styleButton(btnRegister, BLUE);
        styleButton(btnBack, new Color(90, 105, 125));

        buttonPanel.add(btnRegister);
        buttonPanel.add(btnBack);

        mainPanel.add(buttonPanel, BorderLayout.SOUTH);

        add(mainPanel);

        btnRegister.addActionListener(e -> registerAdmin());

        btnBack.addActionListener(e -> {
            dispose();
            new LoginFrame();
        });

        setVisible(true);
    }

    // Add Form Field
    private void addField(
            JPanel panel, String label, JTextField field) {

        JLabel lbl = new JLabel(label);
        lbl.setFont(new Font("Arial", Font.BOLD, 13));
        lbl.setForeground(NAVY);

        field.setFont(new Font("Arial", Font.PLAIN, 13));

        panel.add(lbl);
        panel.add(field);
    }

    // Button Design
    private void styleButton(JButton button, Color color) {

        button.setPreferredSize(new Dimension(145, 38));
        button.setFont(new Font("Arial", Font.BOLD, 12));
        button.setForeground(WHITE);
        button.setBackground(color);
        button.setFocusPainted(false);
        button.setBorderPainted(false);
        button.setCursor(new Cursor(Cursor.HAND_CURSOR));
    }

    // Register Admin
    private void registerAdmin() {

        String name = txtName.getText().trim();
        String username = txtUsername.getText().trim();

        String password =
                new String(txtPassword.getPassword());

        String confirmPassword =
                new String(txtConfirmPassword.getPassword());

        if (name.isEmpty() || username.isEmpty()
                || password.isEmpty()
                || confirmPassword.isEmpty()) {

            JOptionPane.showMessageDialog(this,
                    "All fields are required!");

            return;
        }

        if (!name.matches("[a-zA-Z ]+")) {

            JOptionPane.showMessageDialog(this,
                    "Name must contain only letters.");

            return;
        }

        if (!username.matches("[a-zA-Z0-9_]{4,50}")) {

            JOptionPane.showMessageDialog(this,
                    "Username must be 4-50 characters "
                            + "and contain only letters, numbers or underscores.");

            return;
        }

        if (password.length() < 8) {

            JOptionPane.showMessageDialog(this,
                    "Password must contain at least 8 characters.");

            return;
        }

        if (!password.equals(confirmPassword)) {

            JOptionPane.showMessageDialog(this,
                    "Passwords do not match!");

            return;
        }

        Admin admin = new Admin(
                0, name, username, password);

        if (dao.registerAdmin(admin)) {

            JOptionPane.showMessageDialog(this,
                    "Admin Registered Successfully!");

            dispose();
            new LoginFrame();

        } else {

            JOptionPane.showMessageDialog(this,
                    "Registration Failed!\n"
                            + "Username may already exist or database error occurred.");
        }
    }
}
