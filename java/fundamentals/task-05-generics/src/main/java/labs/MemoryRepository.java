package labs;
import java.util.*;
public class MemoryRepository<K,V> implements Repository<K,V> {
      private final Map<K,V> store = new HashMap<>();
    public void put(K key,V value){ store.put(key, value); }
    public Optional<V> get(K key){return Optional.ofNullable(store.get(key));}
    public boolean remove(K key){return store.remove(key) != null;}
    public int size(){return store.size();}
}
