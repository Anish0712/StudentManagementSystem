
package com.sms;

import javax.swing.*;
import java.awt.*;

import com.sms.dao.AdminDAO;
import com.sms.model.Admin;

public class LoginFrame extends JFrame {

    private static final long serialVersionUID = 1L;

    private JTextField txtUsername;
    private JPasswordField txtPassword;

    private AdminDAO dao = new AdminDAO();

    private final Color NAVY = new Color(28, 43, 75);
    private final Color BLUE = new Color(48, 91, 150);
    private final Color LIGHT_BG = new Color(240, 244, 249);
    private final Color WHITE = Color.WHITE;

    public LoginFrame() {

        setTitle("Admin Login");
        setSize(450, 380);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setResizable(false);

        JPanel mainPanel = new JPanel(new BorderLayout());
        mainPanel.setBackground(LIGHT_BG);

        // Header
        JPanel header = new JPanel(new GridLayout(2, 1));
        header.setBackground(NAVY);
        header.setPreferredSize(new Dimension(450, 90));

        JLabel title = new JLabel(
                "STUDENT MANAGEMENT SYSTEM",
                SwingConstants.CENTER);

        title.setFont(new Font("Arial", Font.BOLD, 19));
        title.setForeground(WHITE);

        JLabel subtitle = new JLabel(
                "ADMIN LOGIN",
                SwingConstants.CENTER);

        subtitle.setFont(new Font("Arial", Font.PLAIN, 14));
        subtitle.setForeground(WHITE);

        header.add(title);
        header.add(subtitle);

        mainPanel.add(header, BorderLayout.NORTH);

        // Login Form
        JPanel formPanel = new JPanel(new GridLayout(2, 2, 12, 20));

        formPanel.setBackground(WHITE);
        formPanel.setBorder(BorderFactory.createEmptyBorder(
                30, 30, 25, 30));

        txtUsername = new JTextField();
        txtPassword = new JPasswordField();

        addField(formPanel, "Username:", txtUsername);
        addField(formPanel, "Password:", txtPassword);

        mainPanel.add(formPanel, BorderLayout.CENTER);

        // Buttons
        JPanel buttonPanel = new JPanel(
                new FlowLayout(FlowLayout.CENTER, 15, 15));

        buttonPanel.setBackground(LIGHT_BG);

        JButton btnLogin = new JButton("Login");
        JButton btnRegister = new JButton("Register");

        styleButton(btnLogin, BLUE);
        styleButton(btnRegister, new Color(40, 120, 75));

        buttonPanel.add(btnLogin);
        buttonPanel.add(btnRegister);

        mainPanel.add(buttonPanel, BorderLayout.SOUTH);

        add(mainPanel);

        // Button Actions
        btnLogin.addActionListener(e -> loginAdmin());

        btnRegister.addActionListener(e -> {
            new RegisterFrame();
            dispose();
        });

        txtPassword.addActionListener(e -> loginAdmin());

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
        button.setFont(new Font("Arial", Font.BOLD, 13));
        button.setForeground(WHITE);
        button.setBackground(color);
        button.setFocusPainted(false);
        button.setBorderPainted(false);
        button.setCursor(new Cursor(Cursor.HAND_CURSOR));
    }

    // Admin Login
    private void loginAdmin() {

        String username = txtUsername.getText().trim();

        String password =
                new String(txtPassword.getPassword());

        if (username.isEmpty() || password.isEmpty()) {

            JOptionPane.showMessageDialog(this,
                    "Please enter username and password!");

            return;
        }

        Admin admin = dao.loginAdmin(username, password);

        if (admin != null) {

            JOptionPane.showMessageDialog(this,
                    "Welcome, " + admin.getName() + "!");

            dispose();

            new Main();

        } else {

            JOptionPane.showMessageDialog(this,
                    "Invalid Username or Password!",
                    "Login Failed",
                    JOptionPane.ERROR_MESSAGE);
        }
    }
}
