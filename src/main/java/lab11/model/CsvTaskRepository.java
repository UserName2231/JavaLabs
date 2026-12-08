package lab11.model;

import java.io.*;
import java.util.ArrayList;
import java.util.List;

public class CsvTaskRepository implements TaskRepository {
    private String filePath;

    public CsvTaskRepository(String filePath) {
        this.filePath = filePath;
    }

    @Override
    public void save(List<Task> tasks) throws IOException {
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(filePath))) {
            for (Task t : tasks) {
                writer.write(t.getType() + ";" + t.getId() + ";" + t.getTitle() + ";" + t.getPriority().name());
                writer.newLine();
            }
        }
    }

    @Override
    public List<Task> load() throws Exception {
        List<Task> tasks = new ArrayList<>();
        File file = new File(filePath);
        if (!file.exists()) return tasks;
        
        try (BufferedReader reader = new BufferedReader(new FileReader(file))) {
            String line;
            while ((line = reader.readLine()) != null) {
                String[] parts = line.split(";");
                if (parts.length == 4) {
                    tasks.add(TaskFactory.createTask(parts[0], parts[1], parts[2], Priority.valueOf(parts[3])));
                }
            }
        }
        return tasks;
    }
}