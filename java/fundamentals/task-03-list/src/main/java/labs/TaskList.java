package labs;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

public class TaskList {
    private final List<String> tasks = new ArrayList<>();

    public void add(String title) {
        tasks.add(Objects.requireNonNull(title));
    }

    public boolean remove(String title) {
        return tasks.remove(Objects.requireNonNull(title));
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
