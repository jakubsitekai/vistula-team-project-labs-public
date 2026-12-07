package edu.vistula.books;

/** Student metadata (synthetic first/last name). */
public record Student(String studentId, int groupId, String firstName, String lastName) {}
