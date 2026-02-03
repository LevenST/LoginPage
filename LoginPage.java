import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.KeyEvent;
import java.awt.event.KeyListener;
import java.util.Random;

public class LoginPage extends JFrame implements ActionListener, KeyListener {
    private JTextField usernameField;
    private JPasswordField passwordField;
    private JButton loginButton;
    private JButton clearButton;
    private JLabel messageLabel;
    private JLabel titleLabel;
    private JPanel mainPanel;
    private AnimatedTextLabel animatedLabel;
    private SpinningCircle spinningCircle;
    private Timer animationTimer;
    
    
    // Default credentials for demonstration
    private final String VALID_USERNAME = "admin";
    private final String VALID_PASSWORD = "password123";
    
    public LoginPage() {
        initializeComponents();
        setupLayout();
        setupEventListeners();
        setupFrame();
    }
    
    private void initializeComponents() {
        // Title
        titleLabel = new JLabel("Login", SwingConstants.CENTER);
        titleLabel.setFont(new Font("Arial", Font.BOLD, 24));
        titleLabel.setForeground(new Color(51, 51, 51));
        
        // Updated to use custom gradient-enabled text field for username (top-to-bottom red to black)
        usernameField = new GradientTextField(20, Color.RED, Color.BLACK, true);  // true for vertical gradient
        usernameField.setFont(new Font("Arial", Font.PLAIN, 14));
        usernameField.setForeground(Color.WHITE);
        usernameField.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(new Color(200, 200, 200), 1),
            BorderFactory.createEmptyBorder(8, 10, 8, 10)
        ));
        
        // Updated to use custom gradient-enabled password field (left-to-right blue to gray)
        passwordField = new GradientPasswordField(20, Color.BLUE, Color.GRAY, false);  // false for horizontal gradient
        passwordField.setFont(new Font("Arial", Font.PLAIN, 14));
        passwordField.setForeground(Color.WHITE);
        passwordField.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(new Color(200, 200, 200), 1),
            BorderFactory.createEmptyBorder(8, 10, 8, 10)
        ));
        
        // Login button
        loginButton = new JButton("Login");
        loginButton.setFont(new Font("Arial", Font.BOLD, 14));
        loginButton.setBackground(new Color(70, 130, 180));
        loginButton.setForeground(Color.WHITE);
        loginButton.setFocusPainted(false);
        loginButton.setBorder(BorderFactory.createEmptyBorder(10, 20, 10, 20));
        loginButton.setCursor(new Cursor(Cursor.HAND_CURSOR));
        
        // Clear button
        clearButton = new JButton("Clear");
        clearButton.setFont(new Font("Arial", Font.PLAIN, 14));
        clearButton.setBackground(new Color(220, 220, 220));
        clearButton.setForeground(new Color(51, 51, 51));
        clearButton.setFocusPainted(false);
        clearButton.setBorder(BorderFactory.createEmptyBorder(10, 20, 10, 20));
        clearButton.setCursor(new Cursor(Cursor.HAND_CURSOR));
        
        // Message label
        messageLabel = new JLabel("", SwingConstants.CENTER);
        messageLabel.setFont(new Font("Arial", Font.PLAIN, 12));
    }
    
    private void setupLayout() {
        setLayout(new BorderLayout());
        
        // Main panel
        mainPanel = new JPanel();
        mainPanel.setLayout(new BoxLayout(mainPanel, BoxLayout.Y_AXIS));
        mainPanel.setBackground(Color.WHITE);
        mainPanel.setBorder(BorderFactory.createEmptyBorder(0, 0, 0, 0));
        
        // Title panel
        JPanel titlePanel = new JPanel(new FlowLayout());
        titlePanel.setBackground(Color.WHITE);
        titlePanel.add(titleLabel);
        
        // Form panel
        JPanel formPanel = new JPanel(new GridBagLayout());
        formPanel.setBackground(Color.WHITE);
        GridBagConstraints gbc = new GridBagConstraints();
        
        // Username label and field
        gbc.gridx = 0; gbc.gridy = 0;
        gbc.anchor = GridBagConstraints.WEST;
        gbc.insets = new Insets(10, 0, 5, 0);
        JLabel usernameLabel = new JLabel("Username:");
        usernameLabel.setFont(new Font("Arial", Font.PLAIN, 14));
        formPanel.add(usernameLabel, gbc);
        
        gbc.gridy = 1;
        gbc.insets = new Insets(0, 0, 15, 0);
        formPanel.add(usernameField, gbc);
        
        // Password label and field
        gbc.gridy = 2;
        gbc.insets = new Insets(10, 0, 5, 0);
        JLabel passwordLabel = new JLabel("Password:");
        passwordLabel.setFont(new Font("Arial", Font.PLAIN, 14));
        formPanel.add(passwordLabel, gbc);
        
        gbc.gridy = 3;
        gbc.insets = new Insets(0, 0, 20, 0);
        formPanel.add(passwordField, gbc);
        
        // Button panel
        JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 10, 0));
        buttonPanel.setBackground(Color.WHITE);
        buttonPanel.add(loginButton);
        buttonPanel.add(clearButton);
        
        gbc.gridy = 4;
        gbc.insets = new Insets(0, 0, 15, 0);
        formPanel.add(buttonPanel, gbc);
        
        // Message panel
        JPanel messagePanel = new JPanel(new FlowLayout());
        messagePanel.setBackground(Color.WHITE);
        messagePanel.add(messageLabel);
        
        // Add all panels to main panel
        mainPanel.add(titlePanel);
        mainPanel.add(Box.createVerticalStrut(20));
        mainPanel.add(formPanel);
        mainPanel.add(messagePanel);
        
        add(mainPanel, BorderLayout.CENTER);
    }
    
    private void setupEventListeners() {
        loginButton.addActionListener(this);
        clearButton.addActionListener(this);
        usernameField.addKeyListener(this);
        passwordField.addKeyListener(this);
    }
    
    private void setupFrame() {
        setTitle("Login Page");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(400, 350);
        setLocationRelativeTo(null); // Center the window
        setResizable(false);
        
        // Set application icon (optional)
        try {
            setIconImage(Toolkit.getDefaultToolkit().getImage("icon.png"));
        } catch (Exception e) {
            // Icon not found, continue without it
        }
    }
    
    @Override
    public void actionPerformed(ActionEvent e) {
        if (e.getSource() == loginButton) {
            performLogin();
        } else if (e.getSource() == clearButton) {
            clearFields();
        }
    }
    
    @Override
    public void keyPressed(KeyEvent e) {
        if (e.getKeyCode() == KeyEvent.VK_ENTER) {
            performLogin();
        }
    }
    
    @Override
    public void keyTyped(KeyEvent e) {}
    
    @Override
    public void keyReleased(KeyEvent e) {}
    
    private void performLogin() {
        String username = usernameField.getText().trim();
        String password = new String(passwordField.getPassword());
        
        // Clear previous message
        messageLabel.setText("");
        
        // Validate input
        if (username.isEmpty() || password.isEmpty()) {
            showMessage("Please enter both username and password.", Color.RED);
            return;
        }
        
        // Check credentials
        if (username.equals(VALID_USERNAME) && password.equals(VALID_PASSWORD)) {
            showMessage("Login successful! Welcome, " + username + "!", new Color(0, 150, 0));
            
            // Clear the main panel and start animated text
            mainPanel.removeAll();
            mainPanel.setLayout(null); // Use absolute positioning for animation
            
            // Create animated text label
            animatedLabel = new AnimatedTextLabel("hello " + username);
            mainPanel.add(animatedLabel);
            
            // NEW: Add spinning red circle in the center
            int circleSize = 50;  // Size of the circle (adjustable)
            spinningCircle = new SpinningCircle(animatedLabel);
            mainPanel.add(spinningCircle);
            // Position in the center of the main panel (defer until layout sizes are known)
            SwingUtilities.invokeLater(() -> centerSpinningCircle(circleSize));
            
            // Start animation (updated to also animate the circle)
            startAnimation();
            
            mainPanel.revalidate();
            mainPanel.repaint();
        } else {
            showMessage("Invalid username or password. Please try again.", Color.RED);
            passwordField.setText(""); // Clear password field for security
            usernameField.requestFocus();
        }
    }
    
    private void clearFields() {
        usernameField.setText("");
        passwordField.setText("");
        messageLabel.setText("");
        usernameField.requestFocus();
    }
    
    private void showMessage(String message, Color color) {
        messageLabel.setText(message);
        messageLabel.setForeground(color);
    }
    
    private void startAnimation() {
        if (animationTimer != null) {
            animationTimer.stop();
        }
        
        animationTimer = new Timer(50, new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                animatedLabel.updateAnimation();
                animatedLabel.repaint();
                // NEW: Update and repaint the spinning circle for animation
                if (spinningCircle != null) {
                    spinningCircle.updateAngle();
                    spinningCircle.repaint();
                }
            }
        });
        animationTimer.start();
    }

    private void centerSpinningCircle(int circleSize) {
        if (spinningCircle == null || mainPanel == null) return;
        int x = (mainPanel.getWidth() - circleSize) / 2;
        int y = (mainPanel.getHeight() - circleSize) / 2;
        spinningCircle.setBounds(x, y, circleSize, circleSize);
    }

    // NEW: Custom class for the spinning red circle
    private static class SpinningCircle extends JComponent {
        private final JComponent target;
        private double angle = 0.0;  // Rotation angle for spinning effect
        private final int spinSpeed = 5;  // Degrees per timer tick (adjust for faster/slower spin)
        private final Color[] spokeColors = new Color[] {
            new Color(255, 255, 255),   // white
            new Color(0, 255, 255),     // cyan
            new Color(255, 255, 0)      // yellow
        };

        public SpinningCircle(JComponent target) {
            this.target = target;
            setOpaque(false);
        }
        
        // Method to update the spin angle
        public void updateAngle() {
            angle += spinSpeed;  // Increment angle for continuous rotation
            if (angle >= 360) {
                angle = 0;  // Reset after full circle
            }
        }
        
        @Override
        protected void paintComponent(Graphics g) {
            super.paintComponent(g);
            Graphics2D g2d = (Graphics2D) g.create();
            g2d.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
            
            int width = getWidth();
            int height = getHeight();
            int centerX = width / 2;
            int centerY = height / 2;

            // Draw red circle (solid fill)
            g2d.setColor(Color.RED);
            g2d.fillOval(0, 0, width - 1, height - 1);

            // Add a rotating highlight arc so the "spin" is visible even if the fill is uniform.
            int pad = Math.max(2, Math.min(width, height) / 10);
            g2d.setColor(new Color(255, 255, 255, 140));
            g2d.setStroke(new BasicStroke(
                Math.max(2f, Math.min(width, height) / 10f),
                BasicStroke.CAP_ROUND,
                BasicStroke.JOIN_ROUND
            ));
            g2d.drawArc(pad, pad, width - 2 * pad, height - 2 * pad, (int) angle, 60);

            // Compute the angle that points from the circle center to the animated text.
            double pointerAngleRad = Math.toRadians(angle); // fallback
            Container parent = getParent();
            if (parent != null && target != null && target.getParent() != null) {
                try {
                    Point circleCenterOnParent = SwingUtilities.convertPoint(this, centerX, centerY, parent);
                    Point targetCenterOnParent = SwingUtilities.convertPoint(
                        target,
                        target.getWidth() / 2,
                        target.getHeight() / 2,
                        parent
                    );
                    pointerAngleRad = Math.atan2(
                        targetCenterOnParent.y - circleCenterOnParent.y,
                        targetCenterOnParent.x - circleCenterOnParent.x
                    );
                } catch (IllegalComponentStateException ignored) {
                    // Keep fallback angle if components aren't in a stable state yet.
                }
            }

            // Draw 3 spokes equally spaced; the first always points at the text.
            float spokeStroke = Math.max(2f, Math.min(width, height) / 10f);
            float pointerStroke = spokeStroke + 1f;
            int radius = (int) (Math.min(width, height) * 0.48);

            for (int i = 0; i < 3; i++) {
                double spokeAngle = pointerAngleRad + i * (2.0 * Math.PI / 3.0);
                int x2 = centerX + (int) Math.round(Math.cos(spokeAngle) * radius);
                int y2 = centerY + (int) Math.round(Math.sin(spokeAngle) * radius);

                g2d.setColor(spokeColors[i % spokeColors.length]);
                g2d.setStroke(new BasicStroke(
                    i == 0 ? pointerStroke : spokeStroke,
                    BasicStroke.CAP_ROUND,
                    BasicStroke.JOIN_ROUND
                ));
                g2d.drawLine(centerX, centerY, x2, y2);

                // Add a small arrowhead only for the pointer spoke.
                if (i == 0) {
                    int arrowLen = Math.max(6, Math.min(width, height) / 6);
                    double arrowWing = Math.toRadians(25);
                    int ax1 = x2 - (int) Math.round(Math.cos(spokeAngle - arrowWing) * arrowLen);
                    int ay1 = y2 - (int) Math.round(Math.sin(spokeAngle - arrowWing) * arrowLen);
                    int ax2 = x2 - (int) Math.round(Math.cos(spokeAngle + arrowWing) * arrowLen);
                    int ay2 = y2 - (int) Math.round(Math.sin(spokeAngle + arrowWing) * arrowLen);
                    g2d.drawLine(x2, y2, ax1, ay1);
                    g2d.drawLine(x2, y2, ax2, ay2);
                }
            }
            
            g2d.dispose();
        }
    }
    
    public static void main(String[] args) {
        // Set look and feel to system default
        try {
            UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName());
        } catch (Exception e) {
            e.printStackTrace();
        }
        
        // Create and show the login page
        SwingUtilities.invokeLater(new Runnable() {
            @Override
            public void run() {
                new LoginPage().setVisible(true);
            }
        });
    }

    // Added custom class for gradient text field (for usernameField)
    private static class GradientTextField extends JTextField {
        private final Color startColor;
        private final Color endColor;
        private final boolean isVertical;
        
        public GradientTextField(int columns, Color startColor, Color endColor, boolean isVertical) {
            super(columns);
            this.startColor = startColor;
            this.endColor = endColor;
            this.isVertical = isVertical;
            setOpaque(false);  // Allow custom painting
        }
        
        @Override
        protected void paintComponent(Graphics g) {
            Graphics2D g2d = (Graphics2D) g.create();
            int width = getWidth();
            int height = getHeight();
            GradientPaint gradient;
            if (isVertical) {
                // Top-to-bottom gradient (for username)
                gradient = new GradientPaint(0, 0, startColor, 0, height, endColor);
            } else {
                // Left-to-right gradient (fallback, though not used here)
                gradient = new GradientPaint(0, 0, startColor, width, 0, endColor);
            }
            g2d.setPaint(gradient);
            g2d.fillRect(0, 0, width, height);
            g2d.dispose();
            super.paintComponent(g);  // Paint text and other components on top
        }
    }
    
    // Added custom class for gradient password field (for passwordField)
    private static class GradientPasswordField extends JPasswordField {
        private final Color startColor;
        private final Color endColor;
        private final boolean isVertical;
        
        public GradientPasswordField(int columns, Color startColor, Color endColor, boolean isVertical) {
            super(columns);
            this.startColor = startColor;
            this.endColor = endColor;
            this.isVertical = isVertical;
            setOpaque(false);  // Allow custom painting
        }
        
        @Override
        protected void paintComponent(Graphics g) {
            Graphics2D g2d = (Graphics2D) g.create();
            int width = getWidth();
            int height = getHeight();
            GradientPaint gradient;
            if (isVertical) {
                // Top-to-bottom gradient (fallback, though not used here)
                gradient = new GradientPaint(0, 0, startColor, 0, height, endColor);
            } else {
                // Left-to-right gradient (for password)
                gradient = new GradientPaint(0, 0, startColor, width, 0, endColor);
            }
            g2d.setPaint(gradient);
            g2d.fillRect(0, 0, width, height);
            g2d.dispose();
            super.paintComponent(g);  // Paint text and other components on top
        }
    }
    
    // Custom animated text label class
    private static class AnimatedTextLabel extends JLabel {
        private String text;
        private int x, y;
        private int direction; // 0=right, 1=down, 2=left, 3=up
        private int speed = 6;
        private Color[] sideColors = {Color.RED, Color.BLUE, Color.GREEN, Color.ORANGE};
        private int currentSideColorIndex = 0;
        private int rotationCount = 0;
        private int redCharCount = 0;
        private boolean reversingRed = false;
        private boolean firstLoopAllRed = true;
        private Random random = new Random();
        private Color[] originalColors;
        
        public AnimatedTextLabel(String text) {
            super(text);
            this.text = text;
            setFont(new Font("Arial", Font.BOLD, 24));
            
            // Initialize all characters as red
            originalColors = new Color[text.length()];
            for (int i = 0; i < text.length(); i++) {
                originalColors[i] = Color.RED;
            }
            
            // Start at top-left
            x = 0;
            y = 0;
            direction = 0; // Start moving right
            
            FontMetrics fm = getFontMetrics(getFont());
            int textWidth = fm.stringWidth(text);
            int textHeight = fm.getAscent();
            setBounds(x, y, textWidth + 2, textHeight);
        }
        
        public void updateAnimation() {
            Container parent = getParent();
            if (parent == null) return;
            
            int parentWidth = parent.getWidth();
            int parentHeight = parent.getHeight();
            int labelWidth = getWidth();
            int labelHeight = getHeight();
            
            // Move based on direction
            switch (direction) {
                case 0: // Moving right
                    x += speed;
                    // UPDATED: Allow touching right border
                    if (x + labelWidth >= parentWidth) {  // Changed from >= parentWidth - 10
                        x = parentWidth - labelWidth;  // Changed from parentWidth - labelWidth - 10
                        direction = 1; // Change to down
                        changeColorAfterSide();
                    }
                    break;
                case 1: // Moving down
                    y += speed;
                    // UPDATED: Allow touching bottom border
                    if (y + labelHeight >= parentHeight) {  // Changed from >= parentHeight - 10
                        y = parentHeight - labelHeight;  // Changed from parentHeight - labelHeight - 10
                        direction = 2; // Change to left
                        changeColorAfterSide();
                    }
                    break;
                case 2: // Moving left
                    x -= speed;
                    // UPDATED: Allow touching left border
                    if (x <= 0) {  // Changed from <= 10
                        x = 0;  // Changed from 10
                        direction = 3; // Change to up
                        changeColorAfterSide();
                    }
                    break;
                case 3: // Moving up
                    y -= speed;
                    // UPDATED: Allow touching top border
                    if (y <= 0) {  // Changed from <= 30
                        y = 0;  // Changed from 30
                        direction = 0; // Change to right
                        changeColorAfterSide();
                        completeRotation();
                    }
                    break;
            }
            
            setBounds(x, y, labelWidth, labelHeight);
        }
        
        private void changeColorAfterSide() {
            currentSideColorIndex = (currentSideColorIndex + 1) % sideColors.length;
            updateTextColors();
        }
        
        private void completeRotation() {
            rotationCount++;

            // Requirement: the entire first loop around the screen stays red.
            if (firstLoopAllRed) {
                firstLoopAllRed = false;
                redCharCount = 0;
                reversingRed = false;
                updateTextColors();
                return;
            }
            
            if (!reversingRed) {
                // Increase red characters
                redCharCount = Math.min(redCharCount + 1, text.length());
                if (redCharCount >= text.length()) {
                    reversingRed = true;
                }
            } else {
                // Decrease red characters
                redCharCount = Math.max(redCharCount - 1, 0);
                if (redCharCount <= 0) {
                    reversingRed = false;
                }
            }
            
            updateTextColors();
        }
        
        private void updateTextColors() {
            if (firstLoopAllRed) {
                for (int i = 0; i < text.length(); i++) {
                    originalColors[i] = Color.RED;
                }
                return;
            }

            for (int i = 0; i < text.length(); i++) {
                if (i < redCharCount) {
                    originalColors[i] = Color.RED;
                } else {
                    // Random color based on current side color
                    originalColors[i] = generateRandomColor(sideColors[currentSideColorIndex]);
                }
            }
        }
        
        private Color generateRandomColor(Color baseColor) {
            // Generate a color similar to the base color with some variation
            int r = Math.max(0, Math.min(255, baseColor.getRed() + random.nextInt(100) - 50));
            int g = Math.max(0, Math.min(255, baseColor.getGreen() + random.nextInt(100) - 50));
            int b = Math.max(0, Math.min(255, baseColor.getBlue() + random.nextInt(100) - 50));
            return new Color(r, g, b);
        }
        
        @Override
        protected void paintComponent(Graphics g) {
            Graphics2D g2d = (Graphics2D) g.create();
            g2d.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
            
            FontMetrics fm = g2d.getFontMetrics(getFont());
            int textY = 0 + fm.getAscent() - 1;
            int currentX = 0;
            
            // Draw each character with its individual color
            for (int i = 0; i < text.length(); i++) {
                char c = text.charAt(i);
                g2d.setColor(originalColors[i]);
                g2d.setFont(getFont());
                g2d.drawString(String.valueOf(c), currentX, textY);
                currentX += fm.charWidth(c);
            }
            
            g2d.dispose();
        }
    }
}
