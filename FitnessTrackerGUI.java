// Here we have used many concepts of GUI in java using using java.swing 
// and we have also used concept like try and catch for exception handling

import javax.swing.*;
import java.awt.*;

public class FitnessTrackerGUI extends JFrame {
    private FitnessTracker tracker;
    private JTextArea outputArea;
    private JTextField nameField, ageField;
    private JTextField workoutNameField, durationField;
    private JTextField foodField, caloriesField;

    public FitnessTrackerGUI() {
        setTitle("Fitness Tracker — Minimal");
        setSize(420, 240);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new BorderLayout(6,6));

        // Top: simple user inputs
        JPanel top = new JPanel(new FlowLayout(FlowLayout.LEFT));
        top.add(new JLabel("Name:"));
        nameField = new JTextField(10);
        top.add(nameField);
        top.add(new JLabel("Age:"));
        ageField = new JTextField(3);
        top.add(ageField);
        JButton createBtn = new JButton("Create User");
        top.add(createBtn);

        // Center: add inline input fields above the output area (no popups)
        JPanel centerPanel = new JPanel(new BorderLayout(4,4));

        JPanel controls = new JPanel(new GridLayout(2, 1, 4, 4));

        JPanel workoutPanel = new JPanel(new FlowLayout(FlowLayout.LEFT));
        workoutPanel.add(new JLabel("Workout:"));
        workoutNameField = new JTextField(10);
        workoutPanel.add(workoutNameField);
        workoutPanel.add(new JLabel("Duration:"));
        durationField = new JTextField(3);
        workoutPanel.add(durationField);
        JButton addW = new JButton("Add Workout");
        workoutPanel.add(addW);

        JPanel dietPanel = new JPanel(new FlowLayout(FlowLayout.LEFT));
        dietPanel.add(new JLabel("Food:"));
        foodField = new JTextField(10);
        dietPanel.add(foodField);
        dietPanel.add(new JLabel("Cal:"));
        caloriesField = new JTextField(4);
        dietPanel.add(caloriesField);
        JButton addD = new JButton("Add Diet");
        dietPanel.add(addD);

        controls.add(workoutPanel);
        controls.add(dietPanel);

        outputArea = new JTextArea();
        outputArea.setEditable(false);
        JScrollPane scroll = new JScrollPane(outputArea);

        centerPanel.add(controls, BorderLayout.NORTH);
        centerPanel.add(scroll, BorderLayout.CENTER);

        // Bottom: view button only
        JPanel bottom = new JPanel(new FlowLayout(FlowLayout.LEFT));
        JButton view = new JButton("View");
        bottom.add(view);

        add(top, BorderLayout.NORTH);
        add(centerPanel, BorderLayout.CENTER);
        add(bottom, BorderLayout.SOUTH);

        
        createBtn.addActionListener(e -> {
            try {
                String name = nameField.getText().trim();
                if (name.isEmpty()) throw new IllegalArgumentException("Please enter a name.");
                int age = Integer.parseInt(ageField.getText().trim());
                tracker = new FitnessTracker(new User(name, age, 0.0, ""));
                outputArea.setText("User created: " + name + " (age " + age + ")");
            } catch (NumberFormatException nfe) {
                outputArea.setText("Enter a valid age number.");
            } catch (IllegalArgumentException iae) {
                outputArea.setText(iae.getMessage());
            } catch (Exception ex) {
                outputArea.setText("Invalid user info.");
            }
        });

        addW.addActionListener(e -> {
            try {
                if (tracker == null) throw new IllegalStateException("Create a user first.");
                String w = workoutNameField.getText();
                if (w == null || w.trim().isEmpty()) throw new IllegalArgumentException("Enter workout name.");
                int d = Integer.parseInt(durationField.getText().trim());
                tracker.addWorkout(new WorkoutCardio(w.trim(), d));
                outputArea.setText("Added workout: " + w.trim() + " (" + d + "m)");
            } catch (IllegalStateException ise) {
                outputArea.setText(ise.getMessage());
            } catch (NumberFormatException nfe) {
                outputArea.setText("Enter a valid number for duration.");
            } catch (IllegalArgumentException iae) {
                outputArea.setText(iae.getMessage());
            } catch (Exception ex) {
                outputArea.setText("Could not add workout.");
            }
        });

        addD.addActionListener(e -> {
            try {
                if (tracker == null) throw new IllegalStateException("Create a user first.");
                String f = foodField.getText();
                if (f == null || f.trim().isEmpty()) throw new IllegalArgumentException("Enter food name.");
                double c = Double.parseDouble(caloriesField.getText().trim());
                tracker.addDiet(new Diett(f.trim(), c));
                outputArea.setText("Added food: " + f.trim() + " (" + c + " cal)");
            } catch (IllegalStateException ise) {
                outputArea.setText(ise.getMessage());
            } catch (NumberFormatException nfe) {
                outputArea.setText("Enter a valid number for calories.");
            } catch (IllegalArgumentException iae) {
                outputArea.setText(iae.getMessage());
            } catch (Exception ex) {
                outputArea.setText("Could not add food.");
            }
        });

        view.addActionListener(e -> {
            try {
                if (tracker == null) throw new IllegalStateException("Create a user first.");
                outputArea.setText(tracker.viewProgress());
            } catch (IllegalStateException ise) {
                outputArea.setText(ise.getMessage());
            } catch (Exception ex) {
                outputArea.setText("Could not retrieve progress.");
            }
        });
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            FitnessTrackerGUI g = new FitnessTrackerGUI();
            g.setLocationRelativeTo(null);
            g.setVisible(true);
        });
    }
}