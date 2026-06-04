import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class TrafficLight extends JFrame {

    // Radio buttons
    private JRadioButton redButton;
    private JRadioButton yellowButton;
    private JRadioButton greenButton;

    // Message label
    private JLabel messageLabel;

    // Traffic light circles
    private TrafficLightPanel lightPanel;

    public TrafficLight() {
        setTitle("Traffic Light Simulator");
        setSize(400, 550);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setResizable(false);

        // Main panel
        JPanel mainPanel = new JPanel();
        mainPanel.setLayout(new BorderLayout(10, 10));
        mainPanel.setBackground(Color.DARK_GRAY);
        mainPanel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));

        // Title
        JLabel title = new JLabel("TRAFFIC LIGHT SIMULATOR", JLabel.CENTER);
        title.setFont(new Font("Arial", Font.BOLD, 18));
        title.setForeground(Color.WHITE);
        mainPanel.add(title, BorderLayout.NORTH);

        // Traffic light panel (circles)
        lightPanel = new TrafficLightPanel();
        mainPanel.add(lightPanel, BorderLayout.CENTER);

        // Bottom panel - message + radio buttons
        JPanel bottomPanel = new JPanel();
        bottomPanel.setLayout(new BoxLayout(bottomPanel, BoxLayout.Y_AXIS));
        bottomPanel.setBackground(Color.DARK_GRAY);

        // Message label
        messageLabel = new JLabel(" ", JLabel.CENTER);
        messageLabel.setFont(new Font("Arial", Font.BOLD, 28));
        messageLabel.setAlignmentX(Component.CENTER_ALIGNMENT);
        messageLabel.setForeground(Color.WHITE);
        bottomPanel.add(messageLabel);
        bottomPanel.add(Box.createVerticalStrut(15));

        // Radio buttons
        redButton    = new JRadioButton("Red");
        yellowButton = new JRadioButton("Yellow");
        greenButton  = new JRadioButton("Green");

        // Style radio buttons
        styleRadioButton(redButton,    Color.RED);
        styleRadioButton(yellowButton, Color.YELLOW);
        styleRadioButton(greenButton,  Color.GREEN);

        // Group them so only one can be selected
        ButtonGroup group = new ButtonGroup();
        group.add(redButton);
        group.add(yellowButton);
        group.add(greenButton);

        // Radio button panel
        JPanel radioPanel = new JPanel();
        radioPanel.setBackground(Color.DARK_GRAY);
        radioPanel.add(redButton);
        radioPanel.add(yellowButton);
        radioPanel.add(greenButton);
        bottomPanel.add(radioPanel);

        mainPanel.add(bottomPanel, BorderLayout.SOUTH);
        add(mainPanel);

        // Action Listeners
        redButton.addActionListener(e -> {
            messageLabel.setText("STOP!");
            messageLabel.setForeground(Color.RED);
            lightPanel.setActiveLight("red");
        });

        yellowButton.addActionListener(e -> {
            messageLabel.setText("READY");
            messageLabel.setForeground(Color.YELLOW);
            lightPanel.setActiveLight("yellow");
        });

        greenButton.addActionListener(e -> {
            messageLabel.setText("GO!");
            messageLabel.setForeground(Color.GREEN);
            lightPanel.setActiveLight("green");
        });

        setVisible(true);
    }

    private void styleRadioButton(JRadioButton btn, Color color) {
        btn.setForeground(color);
        btn.setBackground(Color.DARK_GRAY);
        btn.setFont(new Font("Arial", Font.BOLD, 14));
        btn.setFocusPainted(false);
    }

    // Inner class - draws the traffic light circles
    class TrafficLightPanel extends JPanel {
        private String activeLight = "none";

        public TrafficLightPanel() {
            setBackground(Color.DARK_GRAY);
            setPreferredSize(new Dimension(200, 300));
        }

        public void setActiveLight(String light) {
            this.activeLight = light;
            repaint(); // redraws the panel
        }

        @Override
        protected void paintComponent(Graphics g) {
            super.paintComponent(g);
            Graphics2D g2d = (Graphics2D) g;
            g2d.setRenderingHint(RenderingHints.KEY_ANTIALIASING,
                                 RenderingHints.VALUE_ANTIALIAS_ON);

            int width  = getWidth();
            int circleSize = 80;
            int x = (width - circleSize) / 2;

            // Traffic light box
            g2d.setColor(Color.BLACK);
            g2d.fillRoundRect(x - 15, 10, circleSize + 30, 280, 20, 20);

            // Red light
            g2d.setColor(activeLight.equals("red") ? Color.RED : new Color(80, 0, 0));
            g2d.fillOval(x, 25, circleSize, circleSize);

            // Yellow light
            g2d.setColor(activeLight.equals("yellow") ? Color.YELLOW : new Color(80, 80, 0));
            g2d.fillOval(x, 115, circleSize, circleSize);

            // Green light
            g2d.setColor(activeLight.equals("green") ? Color.GREEN : new Color(0, 80, 0));
            g2d.fillOval(x, 205, circleSize, circleSize);
        }
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new TrafficLight());
    }
}