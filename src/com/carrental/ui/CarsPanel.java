package com.carrental.ui;

import javax.swing.*;
import java.awt.*;
import com.carrental.data.CarRepository;
import com.carrental.models.Car;

public class CarsPanel extends JPanel {
    public CarsPanel(MainFrame frame){
        setLayout(new BorderLayout());
        JLabel header = new JLabel("Available Cars");
        header.setFont(header.getFont().deriveFont(18f));
        add(header, BorderLayout.NORTH);

        JPanel list = new JPanel();
        list.setLayout(new BoxLayout(list, BoxLayout.Y_AXIS));
        for(Car c : CarRepository.getAll()){
            list.add(new CarCardPanel(c, frame));
            list.add(Box.createVerticalStrut(8));
        }
        add(new JScrollPane(list), BorderLayout.CENTER);
    }
}
