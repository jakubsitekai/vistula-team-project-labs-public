package labs;

import java.util.HashMap;
import java.util.Map;
import java.util.Objects;
import java.util.Optional;

public class MemoryRepository<K, V> implements Repository<K, V> {
    private final Map<K, V> storage = new HashMap<>();

    @Override
    public void put(K key, V value) {
        storage.put(Objects.requireNonNull(key), Objects.requireNonNull(value));
    }

    @Override
    public Optional<V> get(K key) {
        return Optional.ofNullable(storage.get(Objects.requireNonNull(key)));
    }

    @Override
    public boolean remove(K key) {
        return storage.remove(Objects.requireNonNull(key)) != null;
    }

    @Override
    public int size() {
        return storage.size();
    }
}
