package edu.vistula.books;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;

@RestController
@RequestMapping("/api/books")
public class BookController {

    private final BookRepository repository;
    private final AuthorRepository authorRepository;

    public BookController(
            BookRepository repository,
            AuthorRepository authorRepository) {
        this.repository = repository;
        this.authorRepository = authorRepository;
    }

    @GetMapping
    public List<BookResponse> all() {
        return repository.findAll()
                .stream()
                .map(this::toResponse)
                .toList();
    }

    @GetMapping("/{id}")
    public BookResponse get(@PathVariable Long id) {
        return toResponse(findBook(id));
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public BookResponse create(@RequestBody BookRequest request) {

        Book book = new Book(
                request.title(),
                request.description(),
                request.isbn());

        if (request.authorId() != null) {
            Author author = authorRepository.findById(request.authorId())
                    .orElseThrow(() ->
                            new ResponseStatusException(HttpStatus.NOT_FOUND));

            book.setAuthor(author);
        }

        return toResponse(repository.save(book));
    }

    @PutMapping("/{id}")
    public BookResponse update(
            @PathVariable Long id,
            @RequestBody BookRequest request) {

        Book existing = findBook(id);

        existing.setTitle(request.title());
        existing.setDescription(request.description());
        existing.setIsbn(request.isbn());

        if (request.authorId() == null) {
            existing.setAuthor(null);
        } else {
            Author author = authorRepository.findById(request.authorId())
                    .orElseThrow(() ->
                            new ResponseStatusException(HttpStatus.NOT_FOUND));

            existing.setAuthor(author);
        }

        return toResponse(repository.save(existing));
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void delete(@PathVariable Long id) {
        repository.delete(findBook(id));
    }

    private Book findBook(Long id) {
        return repository.findById(id)
                .orElseThrow(() ->
                        new ResponseStatusException(HttpStatus.NOT_FOUND));
    }

    private BookResponse toResponse(Book book) {
        return new BookResponse(
                book.getId(),
                book.getTitle(),
                book.getDescription(),
                book.getIsbn(),
                book.getStudentId(),
                book.getAuthor() == null
                        ? null
                        : book.getAuthor().getId()
        );
    }
}