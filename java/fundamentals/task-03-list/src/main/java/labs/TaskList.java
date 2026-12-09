package labs;
import java.text.Collator;
import java.util.*;
public class TaskList {
    private List<String> tasks = new ArrayList<>();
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
        return tasks.stream().filter(task -> contains(text).collect(Collators.toList))
    }
}
