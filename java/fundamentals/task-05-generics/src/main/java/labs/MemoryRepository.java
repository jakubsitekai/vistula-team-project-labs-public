package labs;

import java.util.*;

public class MemoryRepository<K,V> implements Repository<K,V> {

    private final Map<K, V> data = new HashMap<>();

    @Override
    public void put(K key, V value) {
        data.put(key, value);
    }

    @Override
    public Optional<V> get(K key) {
        return Optional.ofNullable(data.get(key));
    }

    @Override
    public boolean remove(K key) {
        return data.remove(key) != null;
    }

    @Override
    public int size() {
        return data.size();
    }
}