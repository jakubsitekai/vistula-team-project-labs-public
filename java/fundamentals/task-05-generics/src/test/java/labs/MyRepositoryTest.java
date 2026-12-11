package labs;

import org.junit.jupiter.api.Test;
import java.util.Optional;
import static org.junit.jupiter.api.Assertions.*;

class MyRepositoryTest {
    @Test
    void storesBooksByIdAndCountsCorrectly() {
        Repository<Integer, Book> r = new MemoryRepository<>();
        assertEquals(0, r.size());
        r.put(1, new Book(1, "Java"));
        r.put(2, new Book(2, "Git"));
        assertEquals(2, r.size());
        assertEquals(Optional.of(new Book(2, "Git")), r.get(2));
        assertTrue(r.get(99).isEmpty());
    }

    record Book(int id, String title) {}
}
