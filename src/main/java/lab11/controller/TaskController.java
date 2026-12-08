package lab11.controller;

import lab11.exception.TaskValidationException;
import lab11.model.*;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

public class TaskController {
    private static final Logger logger = LogManager.getLogger(TaskController.class);
    private List<Task> tasks = new ArrayList<>();
    private TaskRepository repository;

    public TaskController(TaskRepository repository) {
        this.repository = repository;
        try {
            tasks = repository.load();
            logger.info("Загружено задач: {}", tasks.size());
        } catch (Exception e) {
            logger.error("Ошибка загрузки", e);
        }
    }

    public void addTask(String type, String id, String title, Priority priority) throws TaskValidationException {
        Task task = TaskFactory.createTask(type, id, title, priority);
        tasks.add(task);
        saveToRepo();
        logger.info("Добавлена задача: {}", title);
    }

    public void removeTask(String id) {
        tasks.removeIf(t -> t.getId().equals(id));
        saveToRepo();
        logger.warn("Удалена задача с ID: {}", id);
    }

    public List<Task> getSortedTasks(SortStrategy strategy) {
        return tasks.stream().sorted(strategy.getComparator()).collect(Collectors.toList());
    }

    private void saveToRepo() {
        try {
            repository.save(tasks);
        } catch (Exception e) {
            logger.error("Ошибка сохранения", e);
        }
    }
}