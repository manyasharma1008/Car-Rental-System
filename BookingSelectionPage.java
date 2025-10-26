import java.awt.*;
import javax.swing.*;

public class BookingSelectionPage extends JFrame {
    private String carType;
    private boolean withDriver;

    public BookingSelectionPage(String carType, boolean withDriver) {
        this.carType = carType;
        this.withDriver = withDriver;

        setTitle("Car Booking - " + carType);
        setSize(400, 300);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout());

        JLabel infoLabel = new JLabel("<html><center>You selected: <b>" + carType +
                "</b><br>Driver: " + (withDriver ? "Yes" : "No") + "</center></html>", SwingConstants.CENTER);
        add(infoLabel, BorderLayout.CENTER);

        JButton continueButton = new JButton("Continue");
        continueButton.addActionListener(e -> {
            new BookingConfirmationPage(carType, withDriver);
            dispose();
        });
        add(continueButton, BorderLayout.SOUTH);

        setVisible(true);
    }
}