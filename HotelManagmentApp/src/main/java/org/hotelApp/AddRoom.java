package org.hotelApp;

// AddRoomUI.java
import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.sql.*;

public class AddRoom extends JFrame implements ActionListener {

    JTextField room, type, price;
    JButton save;

    AddRoom() {
        setTitle("Add Room");
        setSize(400, 300);
        setLayout(new BorderLayout());
        getContentPane().setBackground(UITheme.BG);

        JLabel title = new JLabel("Add New Room", JLabel.CENTER);
        title.setFont(UITheme.TITLE);
        title.setBorder(BorderFactory.createEmptyBorder(20,0,20,0));
        add(title, BorderLayout.NORTH);

        JPanel form = new JPanel(new GridLayout(3,2,10,10));
        form.setBorder(BorderFactory.createEmptyBorder(20,40,20,40));
        form.setBackground(UITheme.CARD);

        form.add(new JLabel("Room No"));
        room = new JTextField();
        form.add(room);

        form.add(new JLabel("Type"));
        type = new JTextField();
        form.add(type);

        form.add(new JLabel("Price"));
        price = new JTextField();
        form.add(price);

        save = new JButton("SAVE");
        save.setBackground(UITheme.PRIMARY);
        save.setForeground(Color.WHITE);
        save.setFocusPainted(false);

        JPanel bottom = new JPanel();
        bottom.setBackground(UITheme.BG);
        bottom.add(save);

        add(form, BorderLayout.CENTER);
        add(bottom, BorderLayout.SOUTH);

        save.addActionListener(this);

        setLocationRelativeTo(null);
        setVisible(true);
    }

    public void actionPerformed(ActionEvent e) {
        JOptionPane.showMessageDialog(this, "Room Added Successfully");
        dispose();
    }
}

