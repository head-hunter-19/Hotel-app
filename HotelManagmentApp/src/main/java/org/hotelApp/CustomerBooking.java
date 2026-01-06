package org.hotelApp;

// CustomerBookingUI.java
import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class CustomerBooking extends JFrame implements ActionListener {

    JTextField name, mobile, room;
    JButton book;

    CustomerBooking() {
        setTitle("Customer Booking");
        setSize(420, 320);
        setLayout(new BorderLayout());
        getContentPane().setBackground(UITheme.BG);

        JLabel title = new JLabel("Customer Booking", JLabel.CENTER);
        title.setFont(UITheme.TITLE);
        title.setBorder(BorderFactory.createEmptyBorder(20,0,20,0));
        add(title, BorderLayout.NORTH);

        JPanel form = new JPanel(new GridLayout(3,2,10,10));
        form.setBorder(BorderFactory.createEmptyBorder(20,40,20,40));
        form.setBackground(UITheme.CARD);

        form.add(new JLabel("Customer Name"));
        name = new JTextField();
        form.add(name);

        form.add(new JLabel("Mobile"));
        mobile = new JTextField();
        form.add(mobile);

        form.add(new JLabel("Room No"));
        room = new JTextField();
        form.add(room);

        book = new JButton("BOOK ROOM");
        book.setBackground(UITheme.PRIMARY);
        book.setForeground(Color.WHITE);
        book.setFocusPainted(false);

        JPanel bottom = new JPanel();
        bottom.setBackground(UITheme.BG);
        bottom.add(book);

        add(form, BorderLayout.CENTER);
        add(bottom, BorderLayout.SOUTH);

        book.addActionListener(this);

        setLocationRelativeTo(null);
        setVisible(true);
    }

    public void actionPerformed(ActionEvent e) {
        JOptionPane.showMessageDialog(this, "Room Booked Successfully");
        dispose();
    }
}
