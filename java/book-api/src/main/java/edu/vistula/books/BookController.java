package edu.vistula.books;
import java.util.List;
import java.util.Optional;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;

@RestController
@RequestMapping("/api/books")
public class BookController {
    private final BookRepository repository;
    private final AuthorRepository authorRepository;

    public BookController(BookRepository repository, AuthorRepository authorRepository){
        this.repository = repository;
        this.authorRepository = authorRepository;
    }

    @GetMapping public List<Book> all(){return repository.findAll();}
    @GetMapping("/{id}") public Book get(@PathVariable Long id){return repository.findById(id).orElseThrow(()->new ResponseStatusException(HttpStatus.NOT_FOUND));}

    @PostMapping @ResponseStatus(HttpStatus.CREATED)
    public Book create(@RequestBody Book book){
        Book toSave = new Book(book.getTitle(), book.getDescription(), book.getIsbn());
        resolveAuthor(book.getRequestedAuthorId()).ifPresent(toSave::setAuthor);
        return repository.save(toSave);
    }

    @PutMapping("/{id}") public Book update(@PathVariable Long id,@RequestBody Book input){
        Book existing=get(id);
        existing.setTitle(input.getTitle());
        existing.setDescription(input.getDescription());
        existing.setIsbn(input.getIsbn());
        resolveAuthor(input.getRequestedAuthorId()).ifPresent(existing::setAuthor);
        return repository.save(existing);
    }

    @DeleteMapping("/{id}") @ResponseStatus(HttpStatus.NO_CONTENT)
    public void delete(@PathVariable Long id){repository.delete(get(id));}

    private Optional<Author> resolveAuthor(Long authorId){
        if (authorId == null) return Optional.empty();
        return Optional.of(authorRepository.findById(authorId).orElseThrow(()->new ResponseStatusException(HttpStatus.NOT_FOUND)));
    }
}
