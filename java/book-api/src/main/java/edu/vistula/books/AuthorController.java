package edu.vistula.books;

import java.util.List;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;

@RestController
@RequestMapping("/api/authors")
public class AuthorController {
    private final AuthorRepository authors;
    private final BookRepository books;

    public AuthorController(AuthorRepository authors, BookRepository books) {
        this.authors = authors;
        this.books = books;
    }

    @PostMapping @ResponseStatus(HttpStatus.CREATED)
    public Author create(@RequestBody Author author) { return authors.save(author); }

    @GetMapping
    public List<Author> all() { return authors.findAll(); }

    @GetMapping("/{id}")
    public Author get(@PathVariable Long id) {
        return authors.findById(id)
            .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND));
    }

    @GetMapping("/{id}/books")
    public List<Book> booksByAuthor(@PathVariable Long id) {
        get(id);
        return books.findByAuthor_Id(id);
    }
}
