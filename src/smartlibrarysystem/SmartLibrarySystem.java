package smartlibrarysystem;

import com.slcas.gui.MainWindow;

/**
 * Main entry point for the Smart Library Circulation & Automation System (SLCAS).
 */
public class SmartLibrarySystem {

    public static void main(String[] args) {
        // Use AWT event thread for GUI startup
        java.awt.EventQueue.invokeLater(() -> {
            new MainWindow().setVisible(true);
        });
    }
}
