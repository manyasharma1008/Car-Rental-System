package com.carrental.ui;

import javax.swing.*;
import java.awt.*;
import com.carrental.data.CarRepository;
import com.carrental.models.Car;

public class HomePanel extends JPanel {
    public HomePanel(MainFrame frame){
        setLayout(new BorderLayout());
        JLabel title = new JLabel("Rent a car in minutes", SwingConstants.CENTER);
        title.setFont(title.getFont().deriveFont(24f));
        add(title, BorderLayout.NORTH);

        JPanel list = new JPanel();
        list.setLayout(new BoxLayout(list, BoxLayout.Y_AXIS));
        java.util.List<Car> sample = CarRepository.getAll();
        int end = Math.min(3, sample.size());
        for(int i = 0; i < end; i++){
            list.add(new CarCardPanel(sample.get(i), frame));
            list.add(Box.createVerticalStrut(8));
        }
        add(new JScrollPane(list), BorderLayout.CENTER);
    }
}
