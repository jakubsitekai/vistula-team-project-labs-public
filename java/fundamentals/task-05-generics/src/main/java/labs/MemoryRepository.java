package labs;

import java.util.HashMap;
import java.util.Map;
import java.util.Optional;

public class MemoryRepository<K, V> implements Repository<K, V> {
    private final Map<K, V> entries = new HashMap<>();

    @Override
    public void put(K key, V value) {
        entries.put(key, value);
    }

    @Override
    public Optional<V> get(K key) {
        return Optional.ofNullable(entries.get(key));
    }

    @Override
    public boolean remove(K key) {
        return entries.remove(key) != null;
    }

    @Override
    public int size() {
        return entries.size();
    }
}
