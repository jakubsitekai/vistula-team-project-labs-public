package edu.vistula.books;

import jakarta.persistence.*;

@Entity
public class Book {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String title;
    private String description;
    private String isbn;

    @ManyToOne(fetch = FetchType.LAZY)
    private Author author;

    public Book() {}

    public Book(String title, String description) {
        this(title, description, null, null);
    }

    public Book(String title, String description, String isbn) {
        this(title, description, isbn, null);
    }

    public Book(String title, String description, String isbn, Author author) {
        this.title = title;
        this.description = description;
        this.isbn = isbn;
        this.author = author;
    }

    public Long getId() {
        return id;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public String getIsbn() {
        return isbn;
    }

    public void setIsbn(String isbn) {
        this.isbn = isbn;
    }

    public Author getAuthor() {
        return author;
    }

    public void setAuthor(Author author) {
        this.author = author;
    }

    @Transient
    public String getStudentId() {
        return "vistula-team-project-73399";
    }
}
