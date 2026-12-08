package labs;

import java.util.HashMap;
import java.util.Map;
import java.util.Optional;

public class BookStore {
    private final Map<Integer, Book> books = new HashMap<>();

    public boolean create(Book book) {
        return books.putIfAbsent(book.id(), book) == null;
    }

    public Optional<Book> find(int id) {
        return Optional.ofNullable(books.get(id));
    }

    public boolean update(Book book) {
        return books.replace(book.id(), book) != null;
    }

    public boolean delete(int id) {
        return books.remove(id) != null;
    }

    public int size() {
        return books.size();
    }
}
