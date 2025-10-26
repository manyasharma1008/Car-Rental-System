package com.carrental.ui;

import javax.swing.*;
import java.awt.*;

public class MainFrame extends JFrame {
    private CardLayout cardLayout = new CardLayout();
    private JPanel mainPanel = new JPanel(cardLayout);

    private CarsPanel carsPanel;
    private BookingPanel bookingPanel;
    private HomePanel homePanel;

    public MainFrame() {
        setTitle("Car Rental System");
        setSize(1000, 700);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        initUI();
    }

    private void initUI(){
        JPanel nav = new JPanel(new FlowLayout(FlowLayout.LEFT));
        JButton homeBtn = new JButton("Home");
        JButton carsBtn = new JButton("Cars");
        JButton bookingBtn = new JButton("Booking");
        nav.add(homeBtn); nav.add(carsBtn); nav.add(bookingBtn);

        homePanel = new HomePanel(this);
        carsPanel = new CarsPanel(this);
        bookingPanel = new BookingPanel(this);

        mainPanel.add(homePanel, "home");
        mainPanel.add(carsPanel, "cars");
        mainPanel.add(bookingPanel, "booking");

        add(nav, BorderLayout.NORTH);
        add(mainPanel, BorderLayout.CENTER);

        homeBtn.addActionListener(e -> cardLayout.show(mainPanel, "home"));
        carsBtn.addActionListener(e -> cardLayout.show(mainPanel, "cars"));
        bookingBtn.addActionListener(e -> cardLayout.show(mainPanel, "booking"));
    }

    // allow other panels to show booking view with a preselected car
    public void openBookingForCar(int carId){
        bookingPanel.setSelectedCarId(carId);
        cardLayout.show(mainPanel, "booking");
    }
}
