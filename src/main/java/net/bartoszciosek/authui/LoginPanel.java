package net.bartoszciosek.authui;

import javax.swing.*;

public class LoginPanel extends JFrame {

    private JPanel loginPanel;
    private JLabel textNick;
    private JTextField textField;
    private JPasswordField passwordField;
    private JButton loginButton;
    private JButton createAccountButton;

    public LoginPanel() {
        setTitle("Logowanie");
        setSize(500, 500);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setContentPane(loginPanel);
        setResizable(false);
        createAccountButton.addActionListener(_ -> new RegisterPanel());
    }
}
