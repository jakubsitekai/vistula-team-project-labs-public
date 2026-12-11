package labs;
import org.junit.jupiter.api.*;
import static org.junit.jupiter.api.Assertions.*;
import java.util.*;

class MemoryRepositoryOwnTest {
    @Test void overwritesExistingValueWithoutGrowingSize() {
        Repository<String,Integer> r = new MemoryRepository<>();
        r.put("a", 1);
        r.put("a", 2);
        assertEquals(Optional.of(2), r.get("a"));
        assertEquals(1, r.size());
    }

    @Test void missingKeyReturnsEmptyOptional() {
        Repository<String,Integer> r = new MemoryRepository<>();
        assertTrue(r.get("missing").isEmpty());
        assertFalse(r.remove("missing"));
    }
}
