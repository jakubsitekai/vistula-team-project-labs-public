package labs;

import org.junit.jupiter.api.Test;
import java.util.Optional;
import static org.junit.jupiter.api.Assertions.*;

class MyRepositoryTest {
    @Test
    void emptyRepository() {
        Repository<Long, String> repo = new MemoryRepository<>();
        assertEquals(0, repo.size());
        assertEquals(Optional.empty(), repo.get(1L));
        assertFalse(repo.remove(1L));
    }

    @Test
    void severalKeys() {
        Repository<String, Double> repo = new MemoryRepository<>();
        repo.put("pi", 3.14);
        repo.put("e", 2.71);
        assertEquals(2, repo.size());
        assertEquals(Optional.of(2.71), repo.get("e"));
    }
}