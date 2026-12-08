package labs;

import java.util.*;

public class TaskList {
    private final List<String> titles = new ArrayList<>();

    public void add(String title) {
        titles.add(title);
    }

    public boolean remove(String title) {
        return titles.remove(title);
    }

    public List<String> all() {
        return new ArrayList<>(titles);
    }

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