package lab11.model;

public abstract class Task {
    private String id;
    private String title;
    private Priority priority;

    public Task(String id, String title, Priority priority) {
        this.id = id;
        this.title = title;
        this.priority = priority;
    }

    public String getId() { return id; }
    public String getTitle() { return title; }
    public Priority getPriority() { return priority; }
    public abstract String getType();
}