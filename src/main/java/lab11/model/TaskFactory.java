package lab11.model;

import lab11.exception.TaskValidationException;

public class TaskFactory {
    public static Task createTask(String type, String id, String title, Priority priority) throws TaskValidationException {
        if (title == null || title.trim().isEmpty()) {
            throw new TaskValidationException("Название задачи не может быть пустым");
        }
        if (type.equalsIgnoreCase("SIMPLE")) {
            return new SimpleTask(id, title, priority);
        } else {
            return new UrgentTask(id, title, priority);
        }
    }
}