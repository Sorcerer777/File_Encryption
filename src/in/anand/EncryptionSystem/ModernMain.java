package in.anand.EncryptionSystem;

import javax.swing.SwingUtilities;

public class ModernMain {
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            new ModernCryptography();
        });
    }
}
