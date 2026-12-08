package edu.vistula.books;

import java.util.List;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;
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

    @GetMapping
    public List<Author> all() {
        return authors.findAll();
    }

    @GetMapping("/{id}")
    public Author get(@PathVariable Long id) {
        return authors.findById(id)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND));
    }

    @GetMapping("/{id}/books")
    public List<Book> books(@PathVariable Long id) {
        get(id);
        return books.findAllByAuthor_Id(id);
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public Author create(@RequestBody AuthorRequest input) {
        return authors.save(new Author(input.firstName(), input.lastName()));
    }

    public record AuthorRequest(String firstName, String lastName) {}
}
