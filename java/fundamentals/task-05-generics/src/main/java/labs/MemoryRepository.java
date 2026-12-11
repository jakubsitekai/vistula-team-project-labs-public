package labs;

import java.util.*;

public class MemoryRepository<K, V> implements Repository<K, V> {
    private final Map<K, V> items = new HashMap<>();

    public void put(K key, V value) {
        items.put(key, value);
    }

    public Optional<V> get(K key) {
        return Optional.ofNullable(items.get(key));
    }

    public boolean remove(K key) {
        return items.remove(key) != null;
    }

    public int size() {
        return items.size();
    }
}
