// TaskManagerGUI.java
// Very simple GUI for managing tasks (Add + Complete)

import javax.swing.*;
import java.awt.*;
import java.util.ArrayList;

public class TaskManagerGUI extends JFrame {
    private ArrayList<Task> tasks = new ArrayList<>();
    private DefaultListModel<String> taskListModel = new DefaultListModel<>();
    private JList<String> taskList = new JList<>(taskListModel);
    private JTextField taskInput = new JTextField(20);

    public TaskManagerGUI() {
        setTitle("Simple Task Manager");
        setSize(400, 300);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLayout(new BorderLayout());

        // Top panel with input + button
        JPanel inputPanel = new JPanel();
        JButton addButton = new JButton("Add Task");
        addButton.addActionListener(e -> addTask());

        inputPanel.add(new JLabel("Task:"));
        inputPanel.add(taskInput);
        inputPanel.add(addButton);

        // Button to mark complete
        JButton completeButton = new JButton("Mark Complete");
        completeButton.addActionListener(e -> markComplete());

        // Add components to window
        add(inputPanel, BorderLayout.NORTH);
        add(new JScrollPane(taskList), BorderLayout.CENTER);
        add(completeButton, BorderLayout.SOUTH);

        setVisible(true);
    }

    private void addTask() {
        String title = taskInput.getText().trim();
        if (!title.isEmpty()) {
            Task newTask = new Task(title);
            tasks.add(newTask);
            taskListModel.addElement(newTask.toString());
            taskInput.setText(""); // clear input
        }
    }

    private void markComplete() {
        int selectedIndex = taskList.getSelectedIndex();
        if (selectedIndex != -1) {
            Task task = tasks.get(selectedIndex);
            task.markCompleted();
            taskListModel.set(selectedIndex, task.toString());
        }
    }

    public static void main(String[] args) {
        new TaskManagerGUI();
    }
}
