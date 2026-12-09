package labs;
import java.util.*;
public class TaskList {
    private final List<String> titles = new ArrayList<>();
    public void add(String title)
    {
        titles.add(Objects.requireNonNull(title));
    }
    public boolean remove(String title) 
    { 
        return titles.remove(Objects.requireNonNull(title));
    }
    public List<String> all() 
    { 
        return new ArrayList<>(titles); 
    }
    public List<String> containing(String text) 
    { 
        Objects.requireNonNull(text);
        List<String> result = new ArrayList<>();
        for (String t : titles) {
            if (t.contains(text)) {
                result.add(t);
            }
        }
        return result; 
    }
}
