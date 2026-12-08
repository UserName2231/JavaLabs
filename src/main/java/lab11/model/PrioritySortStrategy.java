package lab11.model;

import java.util.Comparator;

public class PrioritySortStrategy implements SortStrategy {
    @Override
    public Comparator<Task> getComparator() {
        return Comparator.comparing(Task::getPriority);
    }
}