import com.formdev.flatlaf.FlatLightLaf;
import javax.swing.*;

public class BloodBankSystem {
    public static void main(String[] args) {
        // App wide dark/light FlatLaf styling optimization
        try {
            UIManager.setLookAndFeel(new FlatLightLaf());
        } catch (Exception e) {
            System.err.println("Fatal: FlatLaf theme injection engine failed.");
        }

        // Fire viewport context cleanly on UI dispatch thread
        SwingUtilities.invokeLater(() -> {
            new LoginFrame().setVisible(true);
        });
    }
}