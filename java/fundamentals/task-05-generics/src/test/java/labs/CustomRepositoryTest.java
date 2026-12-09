package labs;

import org.junit.jupiter.api.Test;
import java.util.List;
import java.util.Optional;
import static org.junit.jupiter.api.Assertions.*;

class CustomRepositoryTest {
    @Test
    void supportsComplexGenericTypesAndUpdates() {
        Repository<Long, List<String>> repo = new MemoryRepository<>();
        assertEquals(0, repo.size());
        assertTrue(repo.get(100L).isEmpty());

        repo.put(100L, List.of("Java", "Generics"));
        assertEquals(1, repo.size());
        assertEquals(Optional.of(List.of("Java", "Generics")), repo.get(100L));

        repo.put(100L, List.of("Updated"));
        assertEquals(1, repo.size());
        assertEquals(Optional.of(List.of("Updated")), repo.get(100L));

        assertTrue(repo.remove(100L));
        assertFalse(repo.remove(100L));
        assertEquals(0, repo.size());
    }
}
