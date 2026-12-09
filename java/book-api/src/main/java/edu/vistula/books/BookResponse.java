package edu.vistula.books;

public record BookResponse(
        Long id,
        String title,
        String description,
        String isbn,
        String studentId,
        Long authorId
) {
}