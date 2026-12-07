package labs;

import org.junit.jupiter.api.Test;
import java.util.Optional;
import static org.junit.jupiter.api.Assertions.*;

class MemoryRepositoryTest {
    @Test
    void missingKey() {
        Repository<String, Integer> r = new MemoryRepository<>();
        assertEquals(Optional.empty(), r.get("none"));
        assertFalse(r.remove("none"));
    }
}
