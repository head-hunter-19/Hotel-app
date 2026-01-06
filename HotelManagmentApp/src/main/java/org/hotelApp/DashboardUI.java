package org.hotelApp;

// DashboardUI.java
import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class DashboardUI extends JFrame implements ActionListener {

    JButton addRoom, booking;

    DashboardUI() {
        setTitle("Hotel Dashboard");
        setSize(600, 400);
        setLayout(new BorderLayout());
        getContentPane().setBackground(UITheme.BG);

        JLabel title = new JLabel("Hotel Management Dashboard", JLabel.CENTER);
        title.setFont(UITheme.TITLE);
        title.setBorder(BorderFactory.createEmptyBorder(20,0,20,0));
        add(title, BorderLayout.NORTH);

        JPanel cards = new JPanel(new GridLayout(1,2,20,20));
        cards.setBorder(BorderFactory.createEmptyBorder(40,40,40,40));
        cards.setBackground(UITheme.BG);

        addRoom = createCard("Add Room");
        booking = createCard("Customer Booking");

        cards.add(addRoom);
        cards.add(booking);

        add(cards, BorderLayout.CENTER);

        addRoom.addActionListener(this);
        booking.addActionListener(this);

        setLocationRelativeTo(null);
        setVisible(true);
    }

    JButton createCard(String text) {
        JButton btn = new JButton(text);
        btn.setFont(UITheme.NORMAL);
        btn.setBackground(UITheme.CARD);
        btn.setFocusPainted(false);
        btn.setBorder(BorderFactory.createLineBorder(UITheme.PRIMARY, 2));
        return btn;
    }

    public void actionPerformed(ActionEvent e) {
        if (e.getSource() == addRoom) new AddRoom();
        else new CustomerBooking();
    }
}
