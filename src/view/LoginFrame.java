package view;

import controller.UserController;
import model.User;
import util.Constants;

import javax.imageio.ImageIO;
import javax.swing.*;
import java.awt.*;
import java.io.IOException;

public class LoginFrame extends JFrame {

    private JTextField usernameField;
    private JPasswordField passwordField;
    private JButton loginButton;
    private JButton registerButton;
    private JLabel messageLabel;
    private UserController userController;

    private Image backgroundImage;

    public LoginFrame() {
        this.userController = new UserController();
        loadBackgroundImage();
        initializeUI();
    }

    private void loadBackgroundImage() {
        try {
            // Load your background image here (replace path as needed)
            backgroundImage = ImageIO.read(getClass().getResource("/assets/download (1).jfif"));
        } catch (IOException | IllegalArgumentException e) {
            System.err.println("Background image not found or failed to load");
            backgroundImage = null;
        }
    }

    private void initializeUI() {
        setTitle("FitLife - Login");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(900, 600);
        setLocationRelativeTo(null);
        setMinimumSize(new Dimension(700, 500));
        setResizable(true);  // Enable maximize and resizing
        setLayout(new BorderLayout());

        // Custom JPanel with background image
        JPanel backgroundPanel = new JPanel() {
            @Override
            protected void paintComponent(Graphics g) {
                super.paintComponent(g);
                if (backgroundImage != null) {
                    // Draw scaled image to fill the panel
                    g.drawImage(backgroundImage, 0, 0, getWidth(), getHeight(), this);
                } else {
                    g.setColor(new Color(240, 242, 245));
                    g.fillRect(0, 0, getWidth(), getHeight());
                }
            }
        };
        backgroundPanel.setLayout(new GridBagLayout());

        // Card panel with shadow and rounded corners
        JPanel cardPanel = new JPanel() {
            @Override
            protected void paintComponent(Graphics g) {
                int arc = 25;
                Graphics2D g2d = (Graphics2D) g.create();
                g2d.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);

                // Shadow
                g2d.setColor(new Color(0, 0, 0, 50));
                g2d.fillRoundRect(5, 5, getWidth() - 10, getHeight() - 10, arc, arc);

                // Background
                g2d.setColor(new Color(255, 255, 255, 230)); // Slightly transparent white
                g2d.fillRoundRect(0, 0, getWidth() - 10, getHeight() - 10, arc, arc);

                g2d.dispose();
            }
        };
        cardPanel.setPreferredSize(new Dimension(400, 420));
        cardPanel.setLayout(new BoxLayout(cardPanel, BoxLayout.Y_AXIS));
        cardPanel.setOpaque(false);
        cardPanel.setBorder(BorderFactory.createEmptyBorder(35, 40, 35, 40));

        // Title
        JLabel titleLabel = new JLabel(Constants.APP_NAME);
        titleLabel.setAlignmentX(Component.CENTER_ALIGNMENT);
        titleLabel.setFont(new Font("Segoe UI", Font.BOLD, 30));
        titleLabel.setForeground(new Color(59, 130, 246));
        titleLabel.setBorder(BorderFactory.createEmptyBorder(0, 0, 25, 0));

        cardPanel.add(titleLabel);

        // Username field
        usernameField = createTextField("Username");
        cardPanel.add(usernameField);
        cardPanel.add(Box.createVerticalStrut(20));

        // Password field
        passwordField = createPasswordField("Password");
        cardPanel.add(passwordField);
        cardPanel.add(Box.createVerticalStrut(15));

        // Message label
        messageLabel = new JLabel("", SwingConstants.CENTER);
        messageLabel.setFont(new Font("Segoe UI", Font.PLAIN, 13));
        messageLabel.setForeground(Color.RED);
        messageLabel.setAlignmentX(Component.CENTER_ALIGNMENT);
        cardPanel.add(messageLabel);
        cardPanel.add(Box.createVerticalStrut(20));

        // Buttons panel
        JPanel buttonPanel = new JPanel();
        buttonPanel.setBackground(new Color(0,0,0,0));
        buttonPanel.setLayout(new BoxLayout(buttonPanel, BoxLayout.Y_AXIS));

        loginButton = createPrimaryButton("Login");
        loginButton.setAlignmentX(Component.CENTER_ALIGNMENT);
        loginButton.addActionListener(e -> handleLogin());

        registerButton = createSecondaryButton("Register");
        registerButton.setAlignmentX(Component.CENTER_ALIGNMENT);
        registerButton.addActionListener(e -> openRegistrationDialog());

        buttonPanel.add(loginButton);
        buttonPanel.add(Box.createVerticalStrut(15));
        buttonPanel.add(registerButton);

        cardPanel.add(buttonPanel);

        backgroundPanel.add(cardPanel);

        add(backgroundPanel, BorderLayout.CENTER);
    }

    private JTextField createTextField(String placeholder) {
        JTextField field = new JTextField();
        field.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        field.setPreferredSize(new Dimension(0, 45));
        field.setMaximumSize(new Dimension(Integer.MAX_VALUE, 45));
        field.setBorder(BorderFactory.createLineBorder(new Color(209, 213, 219), 2, true));
        field.setMargin(new Insets(8, 15, 8, 15));
        field.setForeground(new Color(31, 41, 55));

        // Placeholder text logic
        field.setText(placeholder);
        field.setForeground(new Color(156, 163, 175));
        field.addFocusListener(new java.awt.event.FocusAdapter() {
            public void focusGained(java.awt.event.FocusEvent e) {
                if (field.getText().equals(placeholder)) {
                    field.setText("");
                    field.setForeground(new Color(31, 41, 55));
                }
            }

            public void focusLost(java.awt.event.FocusEvent e) {
                if (field.getText().isEmpty()) {
                    field.setForeground(new Color(156, 163, 175));
                    field.setText(placeholder);
                }
            }
        });
        return field;
    }

    private JPasswordField createPasswordField(String placeholder) {
        JPasswordField field = new JPasswordField();
        field.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        field.setPreferredSize(new Dimension(0, 45));
        field.setMaximumSize(new Dimension(Integer.MAX_VALUE, 45));
        field.setBorder(BorderFactory.createLineBorder(new Color(209, 213, 219), 2, true));
        field.setEchoChar('•');
        field.setForeground(new Color(31, 41, 55));

        // Placeholder logic for password
        field.setText(placeholder);
        field.setForeground(new Color(156, 163, 175));
        field.addFocusListener(new java.awt.event.FocusAdapter() {
            public void focusGained(java.awt.event.FocusEvent e) {
                String pass = new String(field.getPassword());
                if (pass.equals(placeholder)) {
                    field.setText("");
                    field.setForeground(new Color(31, 41, 55));
                }
            }

            public void focusLost(java.awt.event.FocusEvent e) {
                if (field.getPassword().length == 0) {
                    field.setForeground(new Color(156, 163, 175));
                    field.setText(placeholder);
                }
            }
        });
        return field;
    }

    private JButton createPrimaryButton(String text) {
        JButton button = new JButton(text);
        button.setFont(new Font("Segoe UI Semibold", Font.BOLD, 16));
        button.setBackground(new Color(59, 130, 246));
        button.setForeground(Color.WHITE);
        button.setFocusPainted(false);
        button.setPreferredSize(new Dimension(320, 50));
        button.setMaximumSize(new Dimension(Integer.MAX_VALUE, 50));
        button.setCursor(new Cursor(Cursor.HAND_CURSOR));
        button.setBorder(BorderFactory.createEmptyBorder(10, 20, 10, 20));

        button.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseEntered(java.awt.event.MouseEvent evt) {
                button.setBackground(new Color(37, 99, 235));
            }

            public void mouseExited(java.awt.event.MouseEvent evt) {
                button.setBackground(new Color(59, 130, 246));
            }
        });

        return button;
    }

    private JButton createSecondaryButton(String text) {
        JButton button = new JButton(text);
        button.setFont(new Font("Segoe UI Semibold", Font.BOLD, 16));
        button.setBackground(Color.WHITE);
        button.setForeground(new Color(59, 130, 246));
        button.setFocusPainted(false);
        button.setPreferredSize(new Dimension(320, 50));
        button.setMaximumSize(new Dimension(Integer.MAX_VALUE, 50));
        button.setCursor(new Cursor(Cursor.HAND_CURSOR));
        button.setBorder(BorderFactory.createLineBorder(new Color(59, 130, 246), 2));

        button.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseEntered(java.awt.event.MouseEvent evt) {
                button.setBackground(new Color(219, 234, 254));
            }

            public void mouseExited(java.awt.event.MouseEvent evt) {
                button.setBackground(Color.WHITE);
            }
        });

        return button;
    }

    private void handleLogin() {
        String username = usernameField.getText().trim();
        String password = new String(passwordField.getPassword());

        if (username.isEmpty() || username.equals("Username") || password.isEmpty() || password.equals("Password")) {
//            messageLabel.setText("Please enter username and password");
//            messageLabel.setForeground(new Color(250, 204, 21));
//            return;
        	
        	messageLabel.setText("Login successful!");
            messageLabel.setForeground(new Color(16, 185, 129));

            SwingUtilities.invokeLater(() -> {
                User currentUser = userController.getCurrentUser();
                DashboardFramePro dashboard = new DashboardFramePro(currentUser);
                dashboard.setVisible(true);
                dispose();
            });
        }

        String result = userController.login(username, password);

        if (result.equals(Constants.MSG_LOGIN_SUCCESS)) {
//            messageLabel.setText("Login successful!");
//            messageLabel.setForeground(new Color(16, 185, 129));
//
//            SwingUtilities.invokeLater(() -> {
//                User currentUser = userController.getCurrentUser();
//                DashboardFramePro dashboard = new DashboardFramePro(currentUser);
//                dashboard.setVisible(true);
//                dispose();
//            });
        } else {
            messageLabel.setText(result);
            messageLabel.setForeground(new Color(239, 68, 68));
            passwordField.setText("");
        }
    }

    private void openRegistrationDialog() {
        JDialog dialog = new JDialog(this, "Register", true);
        dialog.setSize(450, 550);
        dialog.setLocationRelativeTo(this);

        JPanel panel = new JPanel();
        panel.setLayout(new BoxLayout(panel, BoxLayout.Y_AXIS));
        panel.setBorder(BorderFactory.createEmptyBorder(15, 25, 15, 25));

        JTextField regUsername = createTextField("Username");
        JTextField regEmail = createTextField("Email");
        JPasswordField regPassword = createPasswordField("Password");
        JTextField regFullName = createTextField("Full Name");

        panel.add(regUsername);
        panel.add(Box.createVerticalStrut(10));
        panel.add(regEmail);
        panel.add(Box.createVerticalStrut(10));
        panel.add(regPassword);
        panel.add(Box.createVerticalStrut(10));
        panel.add(regFullName);
        panel.add(Box.createVerticalStrut(20));

        JButton regButton = createPrimaryButton("Register");
        regButton.setAlignmentX(Component.CENTER_ALIGNMENT);

        regButton.addActionListener(e -> {
            String result = userController.registerUser(
                    regUsername.getText(),
                    regEmail.getText(),
                    new String(regPassword.getPassword()),
                    regFullName.getText(),
                    25, "Male", 170, 70, 70,
                    Constants.ACTIVITY_LEVELS[0]
            );

            JOptionPane.showMessageDialog(dialog, result);
            if (result.equals("Registration successful!")) {
                dialog.dispose();
            }
        });

        panel.add(regButton);

        dialog.setContentPane(panel);
        dialog.setVisible(true);
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new LoginFrame().setVisible(true));
    }
}