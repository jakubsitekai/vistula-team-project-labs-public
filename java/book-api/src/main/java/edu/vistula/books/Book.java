package edu.vistula.books;
import jakarta.persistence.*;
import com.fasterxml.jackson.annotation.JsonIgnore;

@Entity
public class Book {
    @Id @GeneratedValue(strategy=GenerationType.IDENTITY)
    private Long id;
    private String title;
    private String description;
    private String isbn;

    @ManyToOne
    @JoinColumn(name = "author_id")
    @JsonIgnore
    private Author author;

    @Transient
    private Long requestedAuthorId;

    public Book() {}
    public Book(String title,String description){this.title=title;this.description=description;}
    public Book(String title,String description,String isbn){this.title=title;this.description=description;this.isbn=isbn;}

    public Long getId(){return id;}
    public String getTitle(){return title;}
    public void setTitle(String title){this.title=title;}
    public String getDescription(){return description;}
    public void setDescription(String description){this.description=description;}
    public String getIsbn(){return isbn;}
    public void setIsbn(String isbn){this.isbn=isbn;}

    public Author getAuthor(){return author;}
    public void setAuthor(Author author){this.author=author;}

    @Transient
    public Long getAuthorId(){return author==null?null:author.getId();}
    public void setAuthorId(Long authorId){this.requestedAuthorId=authorId;}

    @JsonIgnore
    public Long getRequestedAuthorId(){return requestedAuthorId;}

    @Transient
    public String getStudentId(){return "79726-rida";}
}
