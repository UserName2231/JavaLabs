package lab11.model;

public class SimpleTask extends Task {
    public SimpleTask(String id, String title, Priority priority) {
        super(id, title, priority);
    }
    @Override
    public String getType() { return "SIMPLE"; }
}