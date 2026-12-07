package labs;

import org.junit.jupiter.api.*;
import static org.junit.jupiter.api.Assertions.*;

// Bonus: my own test (supplied tests are unchanged)
@Tag("exercise")
class MyRepositoryTest {
    @Test void emptyRepository() {
        Repository<String, Double> r = new MemoryRepository<>();
        assertEquals(0, r.size());
        assertTrue(r.get("x").isEmpty());
        assertFalse(r.remove("x"));
    }

    @Test void severalKeys() {
        Repository<Integer, String> r = new MemoryRepository<>();
        r.put(1, "a"); r.put(2, "b"); r.put(3, "c");
        assertEquals(3, r.size());
        assertTrue(r.remove(2));
        assertEquals(2, r.size());
        assertEquals("c", r.get(3).orElseThrow());
    }
}
