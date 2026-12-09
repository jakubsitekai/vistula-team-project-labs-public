package labs;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

public class TaskList {

    private final List<String> tasks = new ArrayList<>();

    public void add(String title) {
        tasks.add(Objects.requireNonNull(title, "title must not be null"));
    }

    public boolean remove(String title) {
        return tasks.remove(Objects.requireNonNull(title, "title must not be null"));
    }

    public List<String> all() {
        return List.copyOf(tasks);
    }

    public List<String> containing(String text) {
        String needle = Objects.requireNonNull(text, "text must not be null");
        return tasks.stream()
                .filter(title -> title.contains(needle))
                .toList();
    }
}
