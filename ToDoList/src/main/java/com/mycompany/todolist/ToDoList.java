/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.todolist;
import javax.swing.*;
import java.awt.*;

/**
 *
 * @author tiyis
 */
public class ToDoList extends JFrame {
    
    // Making the colour theme pink
    Color backgroundPink = new Color(255,240, 245);
    Color buttonPink = new Color(255, 105, 180);
    Color darkPink = new Color(219, 36, 119);
    Color white = Color.WHITE;
    
    private JTextField taskField;
    private DefaultListModel<String> taskModel;
    private JList<String> taskList;
    
    public ToDoList() {
        
        // Window settings
        setTitle("My Pink To-Do List");
        setSize(500, 500);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setResizable(false);
        
        // Main panel.
        JPanel panel = new JPanel();
        panel.setLayout(new BorderLayout(15, 15));
        panel.setBackground(backgroundPink);
        
        panel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20,20));
        
        // Heading:
        JLabel heading = new JLabel("My Daily To-Do List", SwingConstants.CENTER );
        
        heading.setFont(new Font("Serif", Font.BOLD,27));
        heading.setForeground(darkPink);
        
        panel.add(heading, BorderLayout.NORTH);
        
        //Task inpit
        taskField = new JTextField();
        taskField.setFont(new Font ("SansSerif", Font.PLAIN, 15));
        taskField.setBorder(BorderFactory.createCompoundBorder(
                    BorderFactory.createLineBorder(buttonPink, 2),
                    BorderFactory.createEmptyBorder(8, 8, 8, 8)
        )
        );
        
        JButton addButton = new JButton("Add Task");
        styleButton(addButton, buttonPink);
        
        JPanel inputPanel = new JPanel (new BorderLayout(10,10));
        inputPanel.setBackground(backgroundPink);
        
        inputPanel.add(taskField, BorderLayout.CENTER);
        inputPanel.add(addButton, BorderLayout.EAST);
        
        // Task List:
        taskModel = new DefaultListModel<>();
        taskList = new JList<>(taskModel);
        
        taskList.setFont(new Font("SansSerif", Font.PLAIN, 16));
        taskList.setForeground(darkPink);
        taskList.setBackground(white);
        taskList.setSelectionBackground(new Color(255, 182, 193));
        taskList.setSelectionForeground(Color.BLACK);
        taskList.setFixedCellHeight(35);
        
        JScrollPane scrollPane = new JScrollPane(taskList);

        scrollPane.setBorder(
            BorderFactory.createLineBorder(buttonPink, 2)
        );
        
        // Buttons
        JButton completeButton = new JButton("✓ Complete");
        JButton deleteButton = new JButton("✕ Delete");
        JButton clearButton = new JButton("Clear All");

        styleButton(completeButton, buttonPink);
        styleButton(deleteButton, darkPink);
        styleButton(clearButton, new Color(255, 150, 180));

        JPanel buttonPanel = new JPanel();
        buttonPanel.setBackground(backgroundPink);

        buttonPanel.add(completeButton);
        buttonPanel.add(deleteButton);
        buttonPanel.add(clearButton);

        // Centre panel
        JPanel centrePanel = new JPanel(new BorderLayout(10, 10));
        centrePanel.setBackground(backgroundPink);

        centrePanel.add(inputPanel, BorderLayout.NORTH);
        centrePanel.add(scrollPane, BorderLayout.CENTER);
        centrePanel.add(buttonPanel, BorderLayout.SOUTH);

        panel.add(centrePanel, BorderLayout.CENTER);

        // Footer
        JLabel footer = new JLabel(
            "You can do it! ",
            SwingConstants.CENTER
        );

        footer.setFont(new Font("Serif", Font.ITALIC, 16));
        footer.setForeground(darkPink);

        panel.add(footer, BorderLayout.SOUTH);

        add(panel);

        // Add task action
        addButton.addActionListener(e -> addTask());

        // Press Enter to add a task
        taskField.addActionListener(e -> addTask());

        // Complete task action
        completeButton.addActionListener(e -> {

            int index = taskList.getSelectedIndex();

            if (index != -1) {

                String task = taskModel.get(index);

                if (!task.startsWith("✓ ")) {
                    taskModel.set(index, "✓ " + task);
                }

            } else {

                JOptionPane.showMessageDialog(
                    this,
                    "Please select a task first! "
                );
            }
        });

        // Delete task action
        deleteButton.addActionListener(e -> {

            int index = taskList.getSelectedIndex();

            if (index != -1) {
                taskModel.remove(index);
            } else {
                JOptionPane.showMessageDialog(
                    this,
                    "Please select a task to delete! "
                );
            }
        });

        // Clear all tasks
        clearButton.addActionListener(e -> {

            if (!taskModel.isEmpty()) {

                int choice = JOptionPane.showConfirmDialog(
                    this,
                    "Are you sure you want to clear all tasks?",
                    "Clear Tasks",
                    JOptionPane.YES_NO_OPTION
                );

                if (choice == JOptionPane.YES_OPTION) {
                    taskModel.clear();
                }

            } else {
                JOptionPane.showMessageDialog(
                    this,
                    "Your list is already empty! "
                );
            }
        });
    }

    // Method to add tasks
    private void addTask() {

        String task = taskField.getText().trim();

        if (!task.isEmpty()) {

            taskModel.addElement(task);
            taskField.setText("");

        } else {

            JOptionPane.showMessageDialog(
                this,
                "Please enter a task! "
            );
        }
    }

    // Method to style buttons
    private void styleButton(JButton button, Color colour) {

        button.setBackground(colour);
        button.setForeground(Color.WHITE);
        button.setFont(new Font("SansSerif", Font.BOLD, 13));
        button.setFocusPainted(false);
        button.setBorder(
            BorderFactory.createEmptyBorder(10, 15, 10, 15)
        );
        button.setOpaque(true);
    }

    // Main method
    public static void main(String[] args) {

        SwingUtilities.invokeLater(() -> {
            new ToDoList().setVisible(true);
        });
    }
}
