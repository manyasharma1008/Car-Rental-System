import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class BookingConfirmationPage extends JFrame {
    private JTextField nameField;

    public BookingConfirmationPage(String carType, boolean withDriver) {
        setTitle("Confirm Booking");
        setSize(400, 300);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(new GridLayout(4, 1));

        add(new JLabel("Car Type: " + carType, SwingConstants.CENTER));
        add(new JLabel("With Driver: " + (withDriver ? "Yes" : "No"), SwingConstants.CENTER));

        JPanel namePanel = new JPanel();
        namePanel.add(new JLabel("Enter your name:"));
        nameField = new JTextField(15);
        namePanel.add(nameField);
        add(namePanel);

        JButton continueButton = new JButton("Continue");
        continueButton.addActionListener(e -> {
            if (nameField.getText().trim().isEmpty()) {
                JOptionPane.showMessageDialog(this, "Please enter your name!");
            } else {
                new LocationAccessPrompt(nameField.getText(), carType, withDriver);
                dispose();
            }
        });
        add(continueButton);

        setVisible(true);
    }
}