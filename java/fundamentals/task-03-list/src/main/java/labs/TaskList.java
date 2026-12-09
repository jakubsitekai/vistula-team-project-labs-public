package labs;

import java.util.*;

public class TaskList {
    private final List<String> titles = new ArrayList<>();

    public void add(String title) { titles.add(title); }

    // List.remove(Object) removes only the first match and reports whether it existed
    public boolean remove(String title) { return titles.remove(title); }

    // Return a copy so callers can't see or change later modifications
    public List<String> all() { return new ArrayList<>(titles); }

    public List<String> containing(String text) {
        List<String> result = new ArrayList<>();
        for (String title : titles) {
            if (title.contains(text)) {
                result.add(title);
            }
        }
        return result;
    }
}