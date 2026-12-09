package labs;

import java.util.*;

public class BookStore {
    private final Map<Integer, Book> books = new HashMap<>();

    public boolean create(Book b) {
        if (books.containsKey(b.id())) {
            return false;            // duplicate ID: don't overwrite
        }
        books.put(b.id(), b);
        return true;
    }

    public Optional<Book> find(int id) { return Optional.ofNullable(books.get(id)); }

    public boolean update(Book b) {
        if (!books.containsKey(b.id())) {
            return false;            // only existing records can be updated
        }
        books.put(b.id(), b);
        return true;
    }

    public boolean delete(int id) { return books.remove(id) != null; }

    public int size() { return books.size(); }
}