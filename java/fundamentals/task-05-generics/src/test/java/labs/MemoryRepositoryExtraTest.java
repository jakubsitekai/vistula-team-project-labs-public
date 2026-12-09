package labs;

import org.junit.jupiter.api.Test;
import java.util.Optional;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

class MemoryRepositoryExtraTest {

    @Test
    void supportsBooleanValuesAndRejectsNullKeys() {
        Repository<String, Boolean> flags = new MemoryRepository<>();
        flags.put("active", Boolean.TRUE);
        assertEquals(Optional.of(Boolean.TRUE), flags.get("active"));
        assertThrows(NullPointerException.class, () -> flags.put(null, Boolean.FALSE));
        assertTrue(flags.remove("active"));
        assertEquals(0, flags.size());
    }
}
