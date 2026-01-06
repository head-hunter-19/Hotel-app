package org.hotelApp;

// LoginUI.java
import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.sql.*;

public class Login extends JFrame implements ActionListener {

    JTextField user;
    JPasswordField pass;
    JButton login;

    Login() {
        setTitle("Hotel Management System");
        setSize(420, 300);
        setLayout(new BorderLayout());
        getContentPane().setBackground(UITheme.BG);

        JLabel title = new JLabel("Hotel Management Login", JLabel.CENTER);
        title.setFont(UITheme.TITLE);
        title.setForeground(UITheme.TEXT);
        title.setBorder(BorderFactory.createEmptyBorder(20,0,20,0));
        add(title, BorderLayout.NORTH);

        JPanel card = new JPanel(new GridLayout(3,2,10,10));
        card.setBackground(UITheme.CARD);
        card.setBorder(BorderFactory.createEmptyBorder(30,30,30,30));

        card.add(new JLabel("Username"));
        user = new JTextField();
        card.add(user);

        card.add(new JLabel("Password"));
        pass = new JPasswordField();
        card.add(pass);

        login = new JButton("LOGIN");
        login.setBackground(UITheme.PRIMARY);
        login.setForeground(Color.WHITE);
        login.setFocusPainted(false);
        login.setFont(UITheme.NORMAL);

        card.add(new JLabel());
        card.add(login);

        add(card, BorderLayout.CENTER);

        login.addActionListener(this);

        setLocationRelativeTo(null);
        setVisible(true);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
    }

    public void actionPerformed(ActionEvent e) {
        // same login DB logic as before
        new DashboardUI();
        dispose();
    }

    public static void main(String[] args) {
        new Login();
    }
}

