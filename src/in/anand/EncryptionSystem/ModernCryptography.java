package in.anand.EncryptionSystem;

import java.nio.*;
import java.nio.channels.*;
import java.io.*;
import java.awt.*;
import java.awt.event.*;
import javax.swing.*;
import javax.swing.filechooser.FileFilter;
import javax.swing.border.*;

class ModernFileFilter extends FileFilter {
    public boolean accept(File file) {
        if (file.getName().endsWith(".txt")) return true;
        if (file.getName().endsWith(".java")) return true;
        if (file.isDirectory()) return true;
        return false;
    }
    
    public String getDescription() {
        return "Text and Java files (*.txt, *.java)";
    }
}

public class ModernCryptography extends JFrame implements ActionListener {
    private JButton browseBtn, encryptBtn, decryptBtn, exitBtn;
    private JLabel titleLabel, fileLabel, statusLabel;
    private JTextField filePathField;
    private JFileChooser fileChooser;
    private File selectedFile;
    private JProgressBar progressBar;
    
    // Modern color scheme
    private final Color PRIMARY_COLOR = new Color(33, 150, 243);
    private final Color SECONDARY_COLOR = new Color(63, 81, 181);
    private final Color BACKGROUND_COLOR = new Color(245, 245, 245);
    private final Color SURFACE_COLOR = new Color(255, 255, 255);
    private final Color TEXT_COLOR = new Color(33, 33, 33);
    private final Color SUCCESS_COLOR = new Color(76, 175, 80);
    private final Color ERROR_COLOR = new Color(244, 67, 54);
    
    public ModernCryptography() {
        super("Modern Encryption Tool");
        initializeComponents();
        setupLayout();
        applyStyling();
        setupEventHandlers();
        
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(600, 450);
        setLocationRelativeTo(null);
        setResizable(false);
        setVisible(true);
    }
    
    private void initializeComponents() {
        // Labels
        titleLabel = new JLabel("🔐 File Encryption Tool");
        titleLabel.setFont(new Font("Segoe UI", Font.BOLD, 24));
        
        fileLabel = new JLabel("Selected File:");
        fileLabel.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        
        statusLabel = new JLabel("Ready to encrypt/decrypt files");
        statusLabel.setFont(new Font("Segoe UI", Font.PLAIN, 12));
        
        // Text field
        filePathField = new JTextField(35);
        filePathField.setEditable(false);
        filePathField.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        
        // Buttons
        browseBtn = new JButton("📁 Browse");
        encryptBtn = new JButton("🔒 Encrypt");
        decryptBtn = new JButton("🔓 Decrypt");
        exitBtn = new JButton("❌ Exit");
        
        encryptBtn.setEnabled(false);
        decryptBtn.setEnabled(false);
        
        // Progress bar
        progressBar = new JProgressBar();
        progressBar.setVisible(false);
        progressBar.setStringPainted(true);
        
        // File chooser
        fileChooser = new JFileChooser();
        fileChooser.setFileFilter(new ModernFileFilter());
    }
    
    private void setupLayout() {
        JPanel mainPanel = new JPanel(new BorderLayout(20, 20));
        mainPanel.setBorder(BorderFactory.createEmptyBorder(30, 30, 30, 30));
        mainPanel.setBackground(BACKGROUND_COLOR);
        
        // Header
        JPanel headerPanel = new JPanel(new BorderLayout());
        headerPanel.setOpaque(false);
        headerPanel.add(titleLabel, BorderLayout.CENTER);
        
        // File selection panel
        JPanel filePanel = new JPanel(new BorderLayout(10, 10));
        filePanel.setBackground(SURFACE_COLOR);
        filePanel.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(new Color(224, 224, 224)),
            BorderFactory.createEmptyBorder(20, 20, 20, 20)));
        
        JPanel fileInputPanel = new JPanel(new BorderLayout(10, 10));
        fileInputPanel.setOpaque(false);
        fileInputPanel.add(fileLabel, BorderLayout.WEST);
        fileInputPanel.add(filePathField, BorderLayout.CENTER);
        fileInputPanel.add(browseBtn, BorderLayout.EAST);
        
        filePanel.add(fileInputPanel, BorderLayout.CENTER);
        
        // Button panel
        JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 15, 10));
        buttonPanel.setOpaque(false);
        buttonPanel.add(encryptBtn);
        buttonPanel.add(decryptBtn);
        buttonPanel.add(exitBtn);
        
        // Status panel
        JPanel statusPanel = new JPanel(new BorderLayout(10, 10));
        statusPanel.setOpaque(false);
        statusPanel.add(statusLabel, BorderLayout.WEST);
        statusPanel.add(progressBar, BorderLayout.CENTER);
        
        // Add all panels
        mainPanel.add(headerPanel, BorderLayout.NORTH);
        mainPanel.add(filePanel, BorderLayout.CENTER);
        mainPanel.add(buttonPanel, BorderLayout.SOUTH);
        mainPanel.add(statusPanel, BorderLayout.SOUTH);
        
        setContentPane(mainPanel);
    }
    
    private void applyStyling() {
        // Style buttons
        styleButton(browseBtn, PRIMARY_COLOR, Color.WHITE);
        styleButton(encryptBtn, SUCCESS_COLOR, Color.WHITE);
        styleButton(decryptBtn, SECONDARY_COLOR, Color.WHITE);
        styleButton(exitBtn, ERROR_COLOR, Color.WHITE);
        
        // Style text field
        filePathField.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(new Color(224, 224, 224)),
            BorderFactory.createEmptyBorder(8, 12, 8, 12)));
    }
    
    private void styleButton(JButton button, Color bgColor, Color fgColor) {
        button.setBackground(bgColor);
        button.setForeground(fgColor);
        button.setFocusPainted(false);
        button.setBorder(BorderFactory.createEmptyBorder(12, 24, 12, 24));
        button.setFont(new Font("Segoe UI", Font.BOLD, 14));
        button.setCursor(new Cursor(Cursor.HAND_CURSOR));
        button.setOpaque(true);
        button.setBorderPainted(false);
    }
    
    private void setupEventHandlers() {
        browseBtn.addActionListener(this);
        encryptBtn.addActionListener(this);
        decryptBtn.addActionListener(this);
        exitBtn.addActionListener(this);
    }
    
    public void actionPerformed(ActionEvent e) {
        if (e.getSource() == browseBtn) {
            handleBrowse();
        } else if (e.getSource() == encryptBtn) {
            handleEncrypt();
        } else if (e.getSource() == decryptBtn) {
            handleDecrypt();
        } else if (e.getSource() == exitBtn) {
            System.exit(0);
        }
    }
    
    private void handleBrowse() {
        int result = fileChooser.showOpenDialog(this);
        if (result == JFileChooser.APPROVE_OPTION) {
            selectedFile = fileChooser.getSelectedFile();
            filePathField.setText(selectedFile.getAbsolutePath());
            encryptBtn.setEnabled(true);
            decryptBtn.setEnabled(true);
            statusLabel.setText("File selected: " + selectedFile.getName());
        } else {
            filePathField.setText("");
            encryptBtn.setEnabled(false);
            decryptBtn.setEnabled(false);
            statusLabel.setText("No file selected");
        }
    }
    
    private void handleEncrypt() {
        try {
            String keyStr = JOptionPane.showInputDialog(this, 
                "Enter encryption key (number):", 
                "Encryption Key", 
                JOptionPane.QUESTION_MESSAGE);
            
            if (keyStr != null && !keyStr.trim().isEmpty()) {
                long key = Long.parseLong(keyStr.trim());
                if (key >= 1) {
                    performOperation(-key, "Encrypt");
                }
            }
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this, 
                "Please enter a valid number", 
                "Invalid Key", 
                JOptionPane.WARNING_MESSAGE);
        }
    }
    
    private void handleDecrypt() {
        try {
            String keyStr = JOptionPane.showInputDialog(this, 
                "Enter decryption key (number):", 
                "Decryption Key", 
                JOptionPane.QUESTION_MESSAGE);
            
            if (keyStr != null && !keyStr.trim().isEmpty()) {
                long key = Long.parseLong(keyStr.trim());
                if (key >= 1) {
                    performOperation(key, "Decrypt");
                }
            }
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this, 
                "Please enter a valid number", 
                "Invalid Key", 
                JOptionPane.WARNING_MESSAGE);
        }
    }
    
    private void performOperation(long key, String operation) {
        progressBar.setVisible(true);
        progressBar.setIndeterminate(true);
        statusLabel.setText(operation + "ing file...");
        
        SwingWorker<Void, Void> worker = new SwingWorker<Void, Void>() {
            @Override
            protected Void doInBackground() throws Exception {
                convert(key);
                return null;
            }
            
            @Override
            protected void done() {
                progressBar.setVisible(false);
                try {
                    get();
                    statusLabel.setText(operation + "ion completed successfully!");
                    JOptionPane.showMessageDialog(ModernCryptography.this,
                        operation + "ion completed successfully!",
                        "Success",
                        JOptionPane.INFORMATION_MESSAGE);
                } catch (Exception e) {
                    statusLabel.setText(operation + "ion failed");
                    JOptionPane.showMessageDialog(ModernCryptography.this,
                        "Error: " + e.getMessage(),
                        "Error",
                        JOptionPane.ERROR_MESSAGE);
                }
            }
        };
        
        worker.execute();
    }
    
    private void convert(long secureKey) throws IOException {
        JFileChooser saveChooser = new JFileChooser();
        saveChooser.addChoosableFileFilter(new SaveJavaFileFilter());
        saveChooser.addChoosableFileFilter(new SaveTextFileFilter());
        saveChooser.setSelectedFile(new File("processed_file.txt"));
        
        int response = saveChooser.showSaveDialog(this);
        if (response == JFileChooser.APPROVE_OPTION) {
            String extension = saveChooser.getFileFilter().getDescription();
            String ext = extension.equals("*.java") ? ".java" : ".txt";
            
            try (FileInputStream fin = new FileInputStream(selectedFile);
                 FileOutputStream fout = new FileOutputStream(saveChooser.getSelectedFile() + ext);
                 FileChannel fichan = fin.getChannel();
                 FileChannel fochan = fout.getChannel()) {
                
                long fsize = fichan.size();
                ByteBuffer mbuf = ByteBuffer.allocate((int) fsize);
                ByteBuffer ombuf = ByteBuffer.allocate((int) fsize);
                
                fichan.read(mbuf);
                mbuf.rewind();
                
                for (int i = 0; i < fsize; i++) {
                    long data = ((long) mbuf.get());
                    ombuf.put((byte) (data + secureKey));
                }
                
                ombuf.rewind();
                fochan.write(ombuf);
            }
        }
    }
    
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new ModernCryptography());
    }
}
