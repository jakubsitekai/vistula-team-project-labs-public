package labs;

import java.util.*;

public class MemoryRepository<K, V> implements Repository<K, V> {
    private Map<K, V> data = new HashMap<>();

    public void put(K key, V value) {
        data.put(key, value);
    }

    public Optional<V> get(K key) {
        return Optional.ofNullable(data.get(key));
    }

    public boolean remove(K key) {
        return data.remove(key) != null;
    }

    public int size() {
        return data.size();
    }
}
