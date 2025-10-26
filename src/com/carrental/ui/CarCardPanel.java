package com.carrental.ui;

import javax.swing.*;
import java.awt.*;
import com.carrental.models.Car;
import java.net.URL;

public class CarCardPanel extends JPanel {
    public CarCardPanel(Car car, MainFrame frame){
        setBorder(BorderFactory.createLineBorder(Color.GRAY));
        setLayout(new BorderLayout(8,8));
        JLabel img = new JLabel();
        img.setPreferredSize(new Dimension(150, 90));
        try {
            URL url = new URL(car.getImageUrl());
            ImageIcon icon = new ImageIcon(url);
            Image scaled = icon.getImage().getScaledInstance(150, 90, Image.SCALE_SMOOTH);
            img.setIcon(new ImageIcon(scaled));
        } catch (Exception ex) {
            img.setText(car.getMake() + " " + car.getModel());
            img.setHorizontalAlignment(SwingConstants.CENTER);
        }
        add(img, BorderLayout.WEST);

        JPanel info = new JPanel(new GridLayout(0,1));
        info.add(new JLabel(car.getMake() + " " + car.getModel()));
        info.add(new JLabel(car.getType() + " • " + car.getSeats() + " seats"));
        info.add(new JLabel("₹" + car.getPricePerDay() + "/day"));
        add(info, BorderLayout.CENTER);

        JButton book = new JButton("Book");
        book.addActionListener(e -> frame.openBookingForCar(car.getId()));
        add(book, BorderLayout.EAST);
        setMaximumSize(new Dimension(Integer.MAX_VALUE, 110));
    }
}
