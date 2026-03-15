import javax.swing.*;
import java.awt.*;

public class LoginFrame extends JFrame {
    private JTextField userField;
    private JPasswordField passField;
    private JButton loginBtn, exitBtn;

    public LoginFrame() {
        setTitle("Login - Cuba Pet Shop");
        setSize(750, 400);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setResizable(false);
        setLayout(null);

        // === Left Panel ===
        JPanel leftPanel = new JPanel();
        leftPanel.setLayout(null);
        leftPanel.setBackground(new Color(0, 77, 64));
        leftPanel.setBounds(0, 0, 370, 400);

        JLabel titleLabel = new JLabel("Welcome to Cuba Pet Shop", SwingConstants.CENTER);
        titleLabel.setFont(new Font("Segoe UI", Font.BOLD, 22));
        titleLabel.setForeground(Color.YELLOW);
        titleLabel.setBounds(0, 30, 370, 30); // Full width for centering
        leftPanel.add(titleLabel);

        JLabel userLabel = new JLabel("Username:");
        userLabel.setFont(new Font("Segoe UI", Font.BOLD, 15));
        userLabel.setForeground(Color.WHITE);
        userLabel.setBounds(40, 90, 100, 25);
        leftPanel.add(userLabel);

        userField = new JTextField();
        userField.setBounds(150, 90, 160, 25);
        userField.setBorder(null);
        userField.setBackground(Color.WHITE);
        leftPanel.add(userField);

        JLabel passLabel = new JLabel("Password:");
        passLabel.setFont(new Font("Segoe UI", Font.BOLD, 15));
        passLabel.setForeground(Color.WHITE);
        passLabel.setBounds(40, 140, 100, 25);
        leftPanel.add(passLabel);

        passField = new JPasswordField();
        passField.setBounds(150, 140, 160, 25);
        passField.setBorder(null);
        passField.setBackground(Color.WHITE);
        leftPanel.add(passField);

        loginBtn = new JButton("Login");
        loginBtn.setBounds(80, 200, 90, 30);
        loginBtn.setBackground(new Color(255, 249, 196));
        loginBtn.setForeground(new Color(0, 77, 64));
        loginBtn.setFocusPainted(false);
        leftPanel.add(loginBtn);

        exitBtn = new JButton("Exit");
        exitBtn.setBounds(190, 200, 90, 30);
        exitBtn.setBackground(new Color(183, 28, 28));
        exitBtn.setForeground(Color.WHITE);
        exitBtn.setFocusPainted(false);
        leftPanel.add(exitBtn);

        // === Right Panel ===
        JPanel rightPanel = new JPanel();
        rightPanel.setBounds(370, 0, 380, 400);
        rightPanel.setLayout(null);

        // Load and scale the image
        ImageIcon imgIcon = new ImageIcon("cubapetshop.png"); // Ensure the image is present
        Image scaledImg = imgIcon.getImage().getScaledInstance(380, 400, Image.SCALE_SMOOTH);

        JLabel imageLabel = new JLabel();
        imageLabel.setBounds(0, 0, 380, 400);
        imageLabel.setIcon(new ImageIcon(scaledImg));

        rightPanel.add(imageLabel);
        add(rightPanel);
        add(leftPanel);

        // Button actions
        loginBtn.addActionListener(e -> {
            String user = userField.getText();
            String pass = new String(passField.getPassword());
            if (user.equals("admin") && pass.equals("123")) {
                dispose();
                new MainFrame(); // Ensure MainFrame class exists
            } else {
                JOptionPane.showMessageDialog(this, "Invalid credentials", "Login Failed", JOptionPane.ERROR_MESSAGE);
            }
        });

        exitBtn.addActionListener(e -> System.exit(0));

        setVisible(true);
    }

}
