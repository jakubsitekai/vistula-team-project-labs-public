package labs;

import java.util.*;

public class MemoryRepository<K, V> implements Repository<K, V> {
    private final Map<K, V> storage = new HashMap<>();

    @Override
    public void put(K key, V value) {
        Objects.requireNonNull(key);
        Objects.requireNonNull(value);
        storage.put(key, value);
    }

    @Override
    public Optional<V> get(K key) {
        Objects.requireNonNull(key);
        return Optional.ofNullable(storage.get(key));
    }

    @Override
    public boolean remove(K key) {
        Objects.requireNonNull(key);
        return storage.remove(key) != null;
    }

    @Override
    public int size() {
        return storage.size();
    }
}