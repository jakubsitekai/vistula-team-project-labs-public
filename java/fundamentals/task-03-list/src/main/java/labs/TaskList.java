package labs;

import java.util.*;

public class TaskList {
    private final List<String> tasks = new ArrayList<>();

    public void add(String title) {
        Objects.requireNonNull(title);
        tasks.add(title);
    }

    public boolean remove(String title) {
        Objects.requireNonNull(title);
        return tasks.remove(title);
    }

    public List<String> all() {
        return List.copyOf(tasks);
    }

    public List<String> containing(String text) {
        Objects.requireNonNull(text);
        List<String> matches = new ArrayList<>();
        for (String task : tasks) {
            if (task.contains(text)) {
                matches.add(task);
            }
        }
        return matches;
    }
}