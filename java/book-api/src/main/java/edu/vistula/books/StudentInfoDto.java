package edu.vistula.books;

public record StudentInfoDto(
        String studentId,
        int groupId,
        String firstName,
        String lastName
) {
}
