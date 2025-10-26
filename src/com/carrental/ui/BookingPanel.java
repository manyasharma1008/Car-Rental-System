package com.carrental.ui;

import javax.swing.*;
import java.awt.*;
import java.time.*;
import java.util.Date;
import com.carrental.data.CarRepository;
import com.carrental.models.Car;
import com.carrental.models.Booking;
import com.carrental.services.BookingService;

public class BookingPanel extends JPanel {
    private MainFrame parent;
    private JComboBox<Car> carCombo;
    private JTextField nameField;
    private JSpinner fromSpinner, toSpinner;

    public BookingPanel(MainFrame frame){
        this.parent = frame;
        setLayout(new GridBagLayout());
        GridBagConstraints c = new GridBagConstraints(); c.insets = new Insets(6,6,6,6);
        carCombo = new JComboBox<>(CarRepository.getAll().toArray(new Car[0]));
        nameField = new JTextField(20);
        fromSpinner = new JSpinner(new SpinnerDateModel());
        toSpinner = new JSpinner(new SpinnerDateModel());
        JComponent fromEditor = new JSpinner.DateEditor(fromSpinner, "yyyy-MM-dd");
        fromSpinner.setEditor(fromEditor);
        JComponent toEditor = new JSpinner.DateEditor(toSpinner, "yyyy-MM-dd");
        toSpinner.setEditor(toEditor);

        JButton submit = new JButton("Confirm Booking");
        submit.addActionListener(e -> onSubmit());

        c.gridx=0; c.gridy=0; add(new JLabel("Car:"), c);
        c.gridx=1; add(carCombo, c);
        c.gridx=0; c.gridy=1; add(new JLabel("Name:"), c);
        c.gridx=1; add(nameField, c);
        c.gridx=0; c.gridy=2; add(new JLabel("From:"), c);
        c.gridx=1; add(fromSpinner, c);
        c.gridx=0; c.gridy=3; add(new JLabel("To:"), c);
        c.gridx=1; add(toSpinner, c);
        c.gridy=4; add(submit, c);
    }

    public void setSelectedCarId(int carId){
        for (int i = 0; i < carCombo.getItemCount(); i++){
            if (carCombo.getItemAt(i).getId() == carId){
                carCombo.setSelectedIndex(i);
                break;
            }
        }
    }

    private void onSubmit(){
        Car car = (Car) carCombo.getSelectedItem();
        String name = nameField.getText().trim();
        Date f = (Date) fromSpinner.getValue();
        Date t = (Date) toSpinner.getValue();
        if (name.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Enter name.", "Validation", JOptionPane.WARNING_MESSAGE);
            return;
        }
        if (f.after(t)) {
            JOptionPane.showMessageDialog(this, "'From' must be before 'To'.", "Validation", JOptionPane.WARNING_MESSAGE);
            return;
        }
        LocalDate from = Instant.ofEpochMilli(f.getTime()).atZone(ZoneId.systemDefault()).toLocalDate();
        LocalDate to = Instant.ofEpochMilli(t.getTime()).atZone(ZoneId.systemDefault()).toLocalDate();
        Booking b = new Booking((int)(System.currentTimeMillis()%100000), car.getId(), name, from, to);
        BookingService.save(b);
        JOptionPane.showMessageDialog(this, "Booking saved!");
        // Optionally clear form:
        nameField.setText("");
    }
}
