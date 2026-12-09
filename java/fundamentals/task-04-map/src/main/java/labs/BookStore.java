package labs;

import java.util.HashMap;
import java.util.Map;
import java.util.Objects;
import java.util.Optional;

public class BookStore {

    private final Map<Integer, Book> books = new HashMap<>();

    public boolean create(Book b) {
        Objects.requireNonNull(b, "book must not be null");
        return books.putIfAbsent(b.id(), b) == null;
    }

    public Optional<Book> find(int id) {
        return Optional.ofNullable(books.get(id));
    }

    public boolean update(Book b) {
        Objects.requireNonNull(b, "book must not be null");
        return books.replace(b.id(), b) != null;
    }

    public boolean delete(int id) {
        return books.remove(id) != null;
    }

    public int size() {
        return books.size();
    }
}
