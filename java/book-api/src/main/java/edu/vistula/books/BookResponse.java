package edu.vistula.books;

public record BookResponse(
        Long id,
        String title,
        String description,
        String isbn,
        String studentId,
        Long authorId
) {
    public static BookResponse from(Book book) {
        Long resolvedAuthorId = book.getAuthor() != null ? book.getAuthor().getId() : null;
        return new BookResponse(
                book.getId(),
                book.getTitle(),
                book.getDescription(),
                book.getIsbn(),
                book.getStudentId(),
                resolvedAuthorId
        );
    }
}
