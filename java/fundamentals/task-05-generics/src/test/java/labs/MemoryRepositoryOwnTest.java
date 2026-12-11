package labs;

import org.junit.jupiter.api.*;
import static org.junit.jupiter.api.Assertions.*;
import java.util.*;

@Tag("exercise")
class MemoryRepositoryOwnTest {
    @Test
    void missingKeyIsEmptyAndSizeCountsDistinctKeys() {
        Repository<Long, Book> repo = new MemoryRepository<>();
        assertTrue(repo.get(1L).isEmpty());
        repo.put(1L, new Book("Clean Code"));
        repo.put(2L, new Book("Effective Java"));
        repo.put(1L, new Book("Refactoring"));
        assertEquals(2, repo.size());
        assertEquals(Optional.of(new Book("Refactoring")), repo.get(1L));
    }

    record Book(String title) {}
}
