package labs;

import java.util.HashMap;
import java.util.Map;
import java.util.Objects;
import java.util.Optional;

public class MemoryRepository<K, V> implements Repository<K, V> {

    private final Map<K, V> storage = new HashMap<>();

    @Override
    public void put(K key, V value) {
        Objects.requireNonNull(key, "key must not be null");
        Objects.requireNonNull(value, "value must not be null");
        storage.put(key, value);
    }

    @Override
    public Optional<V> get(K key) {
        Objects.requireNonNull(key, "key must not be null");
        return Optional.ofNullable(storage.get(key));
    }

    @Override
    public boolean remove(K key) {
        Objects.requireNonNull(key, "key must not be null");
        return storage.remove(key) != null;
    }

    @Override
    public int size() {
        return storage.size();
    }
}
