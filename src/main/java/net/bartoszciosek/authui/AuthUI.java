package net.bartoszciosek.authui;

import javax.swing.*;

public class AuthUI extends JFrame {

    static void main() {
        var panel = new LoginPanel();
        panel.setVisible(true);
    }
}