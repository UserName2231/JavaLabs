package lab11.model;

public class UrgentTask extends Task {
    public UrgentTask(String id, String title, Priority priority) {
        super(id, title, priority);
    }
    @Override
    public String getType() { return "URGENT"; }
}