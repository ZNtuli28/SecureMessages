/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package securemessages;
// No package declaration
import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.io.*;
import javax.swing.border.BevelBorder;

public class SecureMessageFrame extends JFrame {
    
    private JMenuBar menuBar;
    private JMenu fileMenu;
    private JMenuItem openItem;
    private JMenuItem encryptItem;
    private JMenuItem saveItem;
    private JMenuItem clearItem;
    private JMenuItem exitItem;
    private JPanel topPanel;
    private JPanel titlePanel;
    private JPanel textPanel;
    private JPanel leftPanel;
    private JPanel rightPanel;

    //isihloko
    private JLabel titleLabel;

    //La utlolela khona
    private JTextArea plainTextArea;
    private JTextArea encryptedTextArea;

    // Scroll panes
    private JScrollPane plainScroll;
    private JScrollPane encryptedScroll;

    public SecureMessageFrame() {
        // Setting up the menu
        menuBar = new JMenuBar();
        fileMenu = new JMenu("i-Fayela");

        openItem = new JMenuItem("Vula i-fayela...");
        openItem.addActionListener(new OpenListener());

        encryptItem = new JMenuItem("Tjhugulula umlayezo...");
        encryptItem.addActionListener(new EncryptListener());

        saveItem = new JMenuItem("Bulunga Umlayezo Otjhugululiweko...");
        saveItem.addActionListener(new SaveListener());

        clearItem = new JMenuItem("Susa Obekutloliwe");
        clearItem.addActionListener(new ClearListener());

        exitItem = new JMenuItem("Phuma");
        exitItem.addActionListener(new ExitListener());

        // Adding items to menu
        fileMenu.add(openItem);
        fileMenu.add(encryptItem);
        fileMenu.add(saveItem);
        fileMenu.addSeparator();
        fileMenu.add(clearItem);
        fileMenu.add(exitItem);

        menuBar.add(fileMenu);

        // Top panel with menu and title
        topPanel = new JPanel(new BorderLayout());
        topPanel.add(menuBar, BorderLayout.NORTH);
        
        titlePanel = new JPanel(new FlowLayout(FlowLayout.CENTER));
        titleLabel = new JLabel("Umberego kaZinhle Wokutjhugulula Imilayezo");
        titleLabel.setFont(new Font("Arial", Font.BOLD, 26));
        titleLabel.setForeground(Color.MAGENTA);
        titleLabel.setBorder(BorderFactory.createBevelBorder(BevelBorder.RAISED));
        titlePanel.add(titleLabel);
        topPanel.add(titlePanel, BorderLayout.CENTER);
        
        // Text areas setup
        plainTextArea = new JTextArea(12, 35);
        encryptedTextArea = new JTextArea(12, 35);
        encryptedTextArea.setEditable(false);
        
        // Making text wrap
        plainTextArea.setLineWrap(true);
        encryptedTextArea.setLineWrap(true);
        
        plainScroll = new JScrollPane(plainTextArea);
        encryptedScroll = new JScrollPane(encryptedTextArea);
        
        // Panels for text areas with borders
        leftPanel = new JPanel();
        leftPanel.setBorder(BorderFactory.createTitledBorder(
            BorderFactory.createLineBorder(Color.magenta, 2), "Umlayezo Otlolwe qangi"));
        leftPanel.add(plainScroll);
        
        rightPanel = new JPanel();
        rightPanel.setBorder(BorderFactory.createTitledBorder(
            BorderFactory.createLineBorder(Color.magenta, 2), "Umlayezo Otjhugululiweko"));
        rightPanel.add(encryptedScroll);
        
        textPanel = new JPanel(new GridLayout(1, 2, 5, 0));
        textPanel.add(leftPanel);
        textPanel.add(rightPanel);
        
        //sifaka koke ku frame
        add(topPanel, BorderLayout.NORTH);
        add(textPanel, BorderLayout.CENTER);
        
       
        setTitle("Ukutjhugulula Umlayezo Kalula");
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setSize(800, 600);
        setLocationRelativeTo(null);
        setVisible(true);
    }

    // Action listener classes
    private class OpenListener implements ActionListener {
        @Override
        public void actionPerformed(ActionEvent e) {
            JFileChooser fileChooser = new JFileChooser();
            int result = fileChooser.showOpenDialog(null);
            
            if (result == JFileChooser.APPROVE_OPTION) {
                File selectedFile = fileChooser.getSelectedFile();
                try {
                    BufferedReader reader = new BufferedReader(new FileReader(selectedFile));
                    String line = reader.readLine();
                    String allText = "";
                    
                    while (line != null) {
                        allText = allText + line + "\n";
                        line = reader.readLine();
                    }
                    
                    plainTextArea.setText(allText);
                    reader.close();
                } catch (IOException ex) {
                    JOptionPane.showMessageDialog(null, "Kube Nobudisi Ekufundeni i-fayela: " + ex.getMessage());
                }
            }
        }
    }

    private class EncryptListener implements ActionListener {
        @Override
        public void actionPerformed(ActionEvent e) {
            String message = plainTextArea.getText();
            
            if (message.isEmpty()) {
                JOptionPane.showMessageDialog(null, "Faka Umlayezo Ukuze Utjhugululwe!");
                return;
            }
            
            Message myMsg = new Message(message);
            MessageEncryptor myEncryptor = new MessageEncryptor(myMsg.getText());
            String encrypted = myEncryptor.getEncryptedMessage();
            encryptedTextArea.setText(encrypted);
            
            JOptionPane.showMessageDialog(null, "Kuphumelelwe ekutjhugululeni umlayezo!");
        }
    }

    private class SaveListener implements ActionListener {
        @Override
        public void actionPerformed(ActionEvent e) {
            String encryptedContent = encryptedTextArea.getText();
            
            if (encryptedContent.isEmpty()) {
                JOptionPane.showMessageDialog(null, "Akunalitho engabulungwako! Tlola Namkhana kunye.");
                return;
            }
            
            JFileChooser fileChooser = new JFileChooser();
            int result = fileChooser.showSaveDialog(null);
            
            if (result == JFileChooser.APPROVE_OPTION) {
                try {
                    FileWriter fw = new FileWriter(fileChooser.getSelectedFile());
                    BufferedWriter bw = new BufferedWriter(fw);
                    PrintWriter pw = new PrintWriter(bw);
                    
                    pw.print(encryptedContent);
                    pw.close();
                    
                    JOptionPane.showMessageDialog(null, "Kuphumelelwe ekubulungeni i-fayela!");
                } catch (IOException ex) {
                    JOptionPane.showMessageDialog(null, "Kunobudisi bokubulunga i-fayela: " + ex.getMessage());
                }
            }
        }
    }

    private class ClearListener implements ActionListener {
        @Override
        public void actionPerformed(ActionEvent e) {
            plainTextArea.setText("");
            encryptedTextArea.setText("");
        }
    }

    private class ExitListener implements ActionListener {
        @Override
        public void actionPerformed(ActionEvent e) {
            System.exit(0);
        }
    }
}