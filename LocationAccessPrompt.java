import javax.swing.*;
import java.awt.*;

public class LocationAccessPrompt {

    public LocationAccessPrompt(String name, String carType, boolean withDriver) {
        int result = JOptionPane.showConfirmDialog(
                null,
                "Allow location access to confirm your booking?",
                "Location Access Required",
                JOptionPane.YES_NO_OPTION
        );

        if (result == JOptionPane.YES_OPTION) {
            JOptionPane.showMessageDialog(null,
                    "✅ Booking Confirmed!\n" +
                            "Name: " + name + "\n" +
                            "Car: " + carType + "\n" +
                            "Driver: " + (withDriver ? "Yes" : "No"),
                    "Confirmation",
                    JOptionPane.INFORMATION_MESSAGE
            );
        } else {
            JOptionPane.showMessageDialog(null,
                    "Booking cancelled. Location access denied.",
                    "Cancelled",
                    JOptionPane.WARNING_MESSAGE
            );
        }
    }
}