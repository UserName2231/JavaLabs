package lab11.view;

import lab11.controller.TaskController;
import lab11.model.CsvTaskRepository;
import lab11.model.PrioritySortStrategy;
import lab11.model.Task;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.List;

public class MainFrame extends JFrame {
    private TaskController controller;
    private DefaultTableModel tableModel;
    private JTable table;

    public MainFrame() {
        setTitle("Менеджер Задач (Лаба 11)");
        setSize(600, 400);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        controller = new TaskController(new CsvTaskRepository("tasks.csv"));
        
        tableModel = new DefaultTableModel(new String[]{"ID", "Название", "Приоритет", "Тип"}, 0);
        table = new JTable(tableModel);
        add(new JScrollPane(table), BorderLayout.CENTER);

        JPanel panel = new JPanel();
        JButton addBtn = new JButton("Добавить");
        addBtn.addActionListener(e -> {
            new TaskDialog(this, controller).setVisible(true);
            updateTable();
        });

        JButton delBtn = new JButton("Удалить");
        delBtn.addActionListener(e -> {
            int row = table.getSelectedRow();
            if (row != -1) {
                String id = (String) tableModel.getValueAt(row, 0);
                controller.removeTask(id);
                updateTable();
            }
        });

        JButton aboutBtn = new JButton("О программе");
        aboutBtn.addActionListener(e -> JOptionPane.showMessageDialog(this, "Лабораторная работа №11\nMVC, Swing, Log4j2, JUnit", "О программе", JOptionPane.INFORMATION_MESSAGE));

        panel.add(addBtn);
        panel.add(delBtn);
        panel.add(aboutBtn);
        add(panel, BorderLayout.SOUTH);

        updateTable();
    }

    private void updateTable() {
        tableModel.setRowCount(0);
        List<Task> tasks = controller.getSortedTasks(new PrioritySortStrategy());
        for (Task t : tasks) {
            tableModel.addRow(new Object[]{t.getId(), t.getTitle(), t.getPriority(), t.getType()});
        }
    }
}