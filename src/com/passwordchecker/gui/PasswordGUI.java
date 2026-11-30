
package com.passwordchecker.gui;

import com.passwordchecker.analyzer.PasswordAnalyzer;
import com.passwordchecker.model.PasswordResult;
import com.passwordchecker.simulator.BruteForceSimulator;

import javax.swing.*;
import java.awt.*;

public class PasswordGUI extends JFrame {

    private JPasswordField passwordField;
    private JPasswordField simulationField;

    private JLabel strengthLabel;
    private JLabel scoreLabel;
    private JTextArea resultArea;

    private PasswordAnalyzer analyzer;
    private BruteForceSimulator simulator;

    public PasswordGUI() {

        analyzer = new PasswordAnalyzer();
        simulator = new BruteForceSimulator();

        setTitle("Brute Force Password Checker");

        setSize(550, 600);

        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        setLocationRelativeTo(null);

        setLayout(new BorderLayout(10, 10));

        // Main heading
        JLabel heading = new JLabel(
                "PASSWORD SECURITY CHECKER",
                SwingConstants.CENTER
        );

        heading.setFont(new Font("Arial", Font.BOLD, 22));

        add(heading, BorderLayout.NORTH);

        // Main panel
        JPanel panel = new JPanel();

        panel.setLayout(new GridLayout(0, 1, 8, 8));

        panel.setBorder(
                BorderFactory.createEmptyBorder(15, 20, 15, 20)
        );

        // Password analyzer section
        panel.add(new JLabel("Enter Password:"));

        passwordField = new JPasswordField(20);

        panel.add(passwordField);

        JButton analyzeButton = new JButton(
                "Analyze Password"
        );

        panel.add(analyzeButton);

        strengthLabel = new JLabel("Strength: Not Analyzed");

        scoreLabel = new JLabel("Score: 0/5");

        panel.add(strengthLabel);

        panel.add(scoreLabel);

        // Recommendations
        panel.add(new JLabel("Security Recommendations:"));

        resultArea = new JTextArea(5, 30);

        resultArea.setEditable(false);

        resultArea.setLineWrap(true);

        resultArea.setWrapStyleWord(true);

        panel.add(new JScrollPane(resultArea));

        // Simulator section
        panel.add(new JLabel(
                "Enter Dummy Password for Simulation (abc123 only):"
        ));

        simulationField = new JPasswordField(20);

        panel.add(simulationField);

        JButton simulateButton = new JButton(
                "Run Brute Force Simulation"
        );

        panel.add(simulateButton);

        // Simulation result
        JLabel simulationResult = new JLabel(
                "Simulation Result: Not Started"
        );

        panel.add(simulationResult);

        add(panel, BorderLayout.CENTER);

        // Analyze button action
        analyzeButton.addActionListener(e -> {

            String password = new String(
                    passwordField.getPassword()
            );

            if (password.isEmpty()) {

                JOptionPane.showMessageDialog(
                        this,
                        "Please enter a password."
                );

                return;
            }

            PasswordResult result =
                    analyzer.analyzePassword(password);

            strengthLabel.setText(
                    "Strength: " + result.getStrength()
            );

            scoreLabel.setText(
                    "Score: " + result.getScore() + "/5"
            );

            resultArea.setText("");

            if (result.getSuggestions().isEmpty()) {

                resultArea.setText(
                        "All five basic checks passed!"
                );

            } else {

                for (String suggestion :
                        result.getSuggestions()) {

                    resultArea.append(
                            "- " + suggestion + "\n"
                    );
                }
            }
        });

        // Simulation button action
        simulateButton.addActionListener(e -> {

            String target = new String(
                    simulationField.getPassword()
            );

            if (target.isEmpty()) {

                JOptionPane.showMessageDialog(
                        this,
                        "Please enter a dummy password."
                );

                return;
            }

            boolean found = simulator.simulate(target, 4);

            if (found) {

                simulationResult.setText(
                        "Password Found! Attempts: "
                                + simulator.getAttempts()
                );

            } else {

                simulationResult.setText(
                        "Not Found. Attempts: "
                                + simulator.getAttempts()
                );
            }
        });
    }
}
