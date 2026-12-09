package edu.vistula.books;

/** REST 02/03: student information as JSON. */
public record Student(String studentId, int groupId, String firstName, String lastName) {}