package lab11;

import lab11.controller.TaskController;
import lab11.exception.TaskValidationException;
import lab11.model.*;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;
import org.mockito.Mockito;

import java.util.ArrayList;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.anyList;
import static org.mockito.Mockito.verify;

public class TaskTest {

    @Test
    public void testFactoryCreatesSimpleTask() throws TaskValidationException {
        Task t = TaskFactory.createTask("SIMPLE", "1", "Test", Priority.LOW);
        assertEquals("SIMPLE", t.getType());
    }

    @Test
    public void testFactoryCreatesUrgentTask() throws TaskValidationException {
        Task t = TaskFactory.createTask("URGENT", "2", "Test", Priority.HIGH);
        assertEquals("URGENT", t.getType());
    }

    @ParameterizedTest
    @ValueSource(strings = {"", "   "})
    public void testFactoryThrowsOnEmptyTitle(String title) {
        assertThrows(TaskValidationException.class, () -> {
            TaskFactory.createTask("SIMPLE", "3", title, Priority.MEDIUM);
        });
    }

    @Test
    public void testControllerAddTask() throws Exception {
        TaskRepository mockRepo = Mockito.mock(TaskRepository.class);
        TaskController controller = new TaskController(mockRepo);
        controller.addTask("SIMPLE", "4", "New Task", Priority.LOW);
        verify(mockRepo).save(anyList()); // Проверка вызова Mockito
    }

    @Test
    public void testRepositorySaveAndLoad() throws Exception {
        CsvTaskRepository repo = new CsvTaskRepository("test_tasks.csv");
        List<Task> tasks = new ArrayList<>();
        tasks.add(new SimpleTask("1", "A", Priority.HIGH));
        repo.save(tasks);
        
        List<Task> loaded = repo.load();
        assertEquals(1, loaded.size());
        assertEquals("A", loaded.get(0).getTitle());
    }
}