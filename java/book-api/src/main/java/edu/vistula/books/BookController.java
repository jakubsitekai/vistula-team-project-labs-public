package edu.vistula.books;

import java.util.List;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;

@RestController
@RequestMapping("/api/books")
public class BookController {
    private final BookRepository books;
    private final AuthorRepository authors;

    public BookController(BookRepository books, AuthorRepository authors) {
        this.books = books;
        this.authors = authors;
    }

    public record BookInput(String title, String description, String isbn, Long authorId) {}

    @GetMapping
    public List<Book> all() { return books.findAll(); }

    @GetMapping("/{id}")
    public Book get(@PathVariable Long id) {
        return books.findById(id)
            .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND));
    }

    private Author resolveAuthor(Long authorId) {
        if (authorId == null) return null;
        return authors.findById(authorId)
            .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Author not found"));
    }

    @PostMapping @ResponseStatus(HttpStatus.CREATED)
    public Book create(@RequestBody BookInput input) {
        Author author = resolveAuthor(input.authorId());
        Book book = new Book(input.title(), input.description());
        book.setIsbn(input.isbn());
        book.setAuthor(author);
        return books.save(book);
    }

    @PutMapping("/{id}")
    public Book update(@PathVariable Long id, @RequestBody BookInput input) {
        Book book = get(id);
        Author author = resolveAuthor(input.authorId());
        book.setTitle(input.title());
        book.setDescription(input.description());
        book.setIsbn(input.isbn());
        book.setAuthor(author);
        return books.save(book);
    }

    @DeleteMapping("/{id}") @ResponseStatus(HttpStatus.NO_CONTENT)
    public void delete(@PathVariable Long id) { books.delete(get(id)); }
}
