package labs;
import java.util.*;
public class TaskList {
  private final List<String> tasks__ = new ArrayList<>();

    public void add(String title) {
        tasks_.add(title);
    }

    public boolean remove(String title) {
        return tasks_.remove(title);
    }

    public List<String> all() {
        return new ArrayList<>(tasks_);
    }

    public List<String> containing(String text) {
        List<String> result = new ArrayList<>();
        for (String t : tasks_) {
            if (t.contains(text)) {
                 result.add(t);
            }
        }
        return result;
    }
}

