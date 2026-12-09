package edu.vistula.books;

public record BookResponse(Long id, String title, String description, String isbn, Long authorId, String studentId) {
    public static BookResponse from(Book book) {
        Long authorId = book.getAuthor() != null ? book.getAuthor().getId() : null;
        return new BookResponse(
                book.getId(),
                book.getTitle(),
                book.getDescription(),
                book.getIsbn(),
                authorId,
                book.getStudentId()
        );
    }
}
