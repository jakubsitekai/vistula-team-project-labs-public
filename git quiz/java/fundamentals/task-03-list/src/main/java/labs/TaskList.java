package labs;

import java.util.*;

public class TaskList {
    private final List<String> titles = new ArrayList<>();

    public void add(String title) { titles.add(title); }

    // removes the first matching title only
    public boolean remove(String title) { return titles.remove(title); }

    // snapshot: a copy, so later changes do not affect it
    public List<String> all() { return new ArrayList<>(titles); }

    public List<String> containing(String text) {
        List<String> result = new ArrayList<>();
        for (String t : titles) {
            if (t.contains(text)) result.add(t);
        }
        return result;
    }
}
