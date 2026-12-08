package edu.vistula.books;
import java.util.List;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;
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

    @GetMapping
    public List<Book> all() {
        return books.findAll();
    }

    @GetMapping("/{id}")
    public Book get(@PathVariable Long id) {
        return books.findById(id)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND));
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public Book create(@RequestBody BookRequest input) {
        Book book = new Book(input.title(), input.description());
        book.setIsbn(input.isbn());
        book.setAuthor(authorFor(input.authorId()));
        return books.save(book);
    }

    @PutMapping("/{id}")
    public Book update(@PathVariable Long id, @RequestBody BookRequest input) {
        Book existing = get(id);
        Author author = authorFor(input.authorId());
        existing.setTitle(input.title());
        existing.setDescription(input.description());
        existing.setIsbn(input.isbn());
        existing.setAuthor(author);
        return books.save(existing);
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void delete(@PathVariable Long id) {
        books.delete(get(id));
    }

    private Author authorFor(Long id) {
        if (id == null) {
            return null;
        }
        return authors.findById(id)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND));
    }

    public record BookRequest(String title, String description, String isbn, Long authorId) {}
}
