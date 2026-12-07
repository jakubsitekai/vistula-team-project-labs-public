package labs;

import java.util.HashMap;
import java.util.Map;
import java.util.Optional;

public class BookStore {

    private final Map<Integer, Book> books = new HashMap<>();

    public boolean create(Book b) {
        if (books.containsKey(b.id())) {
            return false;
        }
        books.put(b.id(), b);
        return true;
    }

    public Optional<Book> find(int id) {
        return Optional.ofNullable(books.get(id));
    }

    public boolean update(Book b) {
        if (!books.containsKey(b.id())) {
            return false;
        }
        books.put(b.id(), b);
        return true;
    }

    public boolean delete(int id) {
        return books.remove(id) != null;
    }

    public int size() {
        return books.size();
    }
}
