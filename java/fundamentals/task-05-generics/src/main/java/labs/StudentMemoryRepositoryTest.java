package labs;

import org.junit.jupiter.api.Test;
import java.util.Optional;
import static org.junit.jupiter.api.Assertions.*;

class StudentMemoryRepositoryTest {

    @Test
    void supportsGenericCrudOperations() {
        Repository<String, Integer> scores = new MemoryRepository<>();
        scores.put("Alice", 10);
        scores.put("Alice", 25);

        assertEquals(1, scores.size());
        assertEquals(Optional.of(25), scores.get("Alice"));
        assertTrue(scores.remove("Alice"));
        assertFalse(scores.remove("Alice"));
        assertEquals(Optional.empty(), scores.get("Alice"));
    }
}
