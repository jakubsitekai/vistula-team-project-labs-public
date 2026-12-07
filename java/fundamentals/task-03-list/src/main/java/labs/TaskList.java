package labs;

import java.util.ArrayList;
import java.util.List;

public class TaskList {

    private final List<String> tasks = new ArrayList<>();

    public void add(String title) {
        tasks.add(title);
    }

    public boolean remove(String title) {
        return tasks.remove(title);
    }

    public List<String> all() {
        return new ArrayList<>(tasks);
    }

    public List<String> containing(String text) {
        List<String> result = new ArrayList<>();
        for (String t : tasks) {
            if (t.contains(text)) {
                result.add(t);
            }
        }
        return result;
    }
}
