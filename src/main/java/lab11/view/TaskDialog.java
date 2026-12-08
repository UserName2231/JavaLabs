package lab11.view;

import lab11.controller.TaskController;
import lab11.model.Priority;
import javax.swing.*;
import java.awt.*;
import java.util.UUID;

public class TaskDialog extends JDialog {
    private JTextField titleField = new JTextField(20);
    private JComboBox<Priority> priorityBox = new JComboBox<>(Priority.values());
    private JComboBox<String> typeBox = new JComboBox<>(new String[]{"SIMPLE", "URGENT"});
    private TaskController controller;

    public TaskDialog(JFrame parent, TaskController controller) {
        super(parent, "Добавить задачу", true);
        this.controller = controller;
        setLayout(new GridLayout(4, 2, 5, 5));

        add(new JLabel("Название:"));
        add(titleField);
        add(new JLabel("Приоритет:"));
        add(priorityBox);
        add(new JLabel("Тип:"));
        add(typeBox);

        JButton saveBtn = new JButton("Сохранить");
        saveBtn.addActionListener(e -> saveTask());
        add(saveBtn);

        JButton cancelBtn = new JButton("Отмена");
        cancelBtn.addActionListener(e -> dispose());
        add(cancelBtn);

        pack();
        setLocationRelativeTo(parent);
    }

    private void saveTask() {
        try {
            String id = UUID.randomUUID().toString().substring(0, 5);
            controller.addTask((String) typeBox.getSelectedItem(), id, titleField.getText(), (Priority) priorityBox.getSelectedItem());
            dispose();
        } catch (Exception ex) {
            // Вывод ошибки в UI без стектрейса
            JOptionPane.showMessageDialog(this, ex.getMessage(), "Ошибка ввода", JOptionPane.ERROR_MESSAGE);
        }
    }
}