package lab11.model;

import java.util.List;

public interface TaskRepository {
    void save(List<Task> tasks) throws Exception;
    List<Task> load() throws Exception;
}