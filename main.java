import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Dimension;
import java.awt.Font;
import java.awt.GridLayout;

import javax.swing.BorderFactory;
import javax.swing.Box;
import javax.swing.BoxLayout;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JTextField;
import javax.swing.SwingConstants;
import javax.swing.SwingUtilities;
import javax.swing.UIManager;

public class main {
    private static final String WINDOW_TITLE = "Project 1 - Greeting App";

    public static void main(String[] args) {
        SwingUtilities.invokeLater(main::createAndShowGui);
    }

    private static void createAndShowGui() {
        applySystemLookAndFeel();

        JFrame frame = new JFrame(WINDOW_TITLE);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setContentPane(buildContent(frame));
        frame.pack();
        frame.setMinimumSize(new Dimension(420, 260));
        frame.setLocationRelativeTo(null);
        frame.setVisible(true);
    }

    private static JPanel buildContent(JFrame frame) {
        JPanel root = new JPanel(new BorderLayout(0, 18));
        root.setBorder(BorderFactory.createEmptyBorder(24, 24, 24, 24));
        root.setBackground(new Color(245, 247, 250));

        JLabel titleLabel = new JLabel("Welcome");
        titleLabel.setFont(new Font("SansSerif", Font.BOLD, 24));

        JLabel subtitleLabel = new JLabel("Type your name and get a personalized greeting.");
        subtitleLabel.setFont(new Font("SansSerif", Font.PLAIN, 14));
        subtitleLabel.setForeground(new Color(90, 98, 108));

        JPanel header = new JPanel();
        header.setLayout(new BoxLayout(header, BoxLayout.Y_AXIS));
        header.setOpaque(false);
        header.add(titleLabel);
        header.add(Box.createVerticalStrut(6));
        header.add(subtitleLabel);

        JTextField nameField = new JTextField();
        nameField.setFont(new Font("SansSerif", Font.PLAIN, 15));

        JLabel nameLabel = new JLabel("Your name");
        nameLabel.setFont(new Font("SansSerif", Font.BOLD, 13));

        JPanel inputPanel = new JPanel(new GridLayout(2, 1, 0, 6));
        inputPanel.setOpaque(false);
        inputPanel.add(nameLabel);
        inputPanel.add(nameField);

        JButton submitButton = new JButton("Say Hello");
        submitButton.setFocusPainted(false);

        JLabel resultLabel = new JLabel(" ");
        resultLabel.setHorizontalAlignment(SwingConstants.CENTER);
        resultLabel.setFont(new Font("SansSerif", Font.BOLD, 16));
        resultLabel.setForeground(new Color(25, 118, 210));

        submitButton.addActionListener(e -> showGreeting(frame, nameField, resultLabel));
        nameField.addActionListener(e -> showGreeting(frame, nameField, resultLabel));

        JPanel centerPanel = new JPanel();
        centerPanel.setOpaque(false);
        centerPanel.setLayout(new BoxLayout(centerPanel, BoxLayout.Y_AXIS));
        centerPanel.add(inputPanel);
        centerPanel.add(Box.createVerticalStrut(14));
        centerPanel.add(submitButton);
        centerPanel.add(Box.createVerticalStrut(18));
        centerPanel.add(resultLabel);

        root.add(header, BorderLayout.NORTH);
        root.add(centerPanel, BorderLayout.CENTER);
        return root;
    }

    private static void showGreeting(JFrame frame, JTextField nameField, JLabel resultLabel) {
        String name = nameField.getText().trim();

        if (name.isEmpty()) {
            resultLabel.setText("Please enter your name first.");
            JOptionPane.showMessageDialog(
                frame,
                "Please type your name before submitting.",
                "Missing Name",
                JOptionPane.WARNING_MESSAGE
            );
            nameField.requestFocusInWindow();
            return;
        }

        resultLabel.setText("Hello, " + name + "! Nice to meet you.");
        nameField.selectAll();
    }

    private static void applySystemLookAndFeel() {
        try {
            UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName());
        } catch (Exception ignored) {
            // If the system look and feel is unavailable, Swing falls back automatically.
        }
    }
}
