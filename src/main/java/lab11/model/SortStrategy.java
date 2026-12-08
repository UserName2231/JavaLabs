package lab11.model;

import java.util.Comparator;

public interface SortStrategy {
    Comparator<Task> getComparator();
}