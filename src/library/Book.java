package library;

import java.time.LocalDate;

public class Book {
    final String isbn, title, author;
    boolean available = true;
    LocalDate issueDate, dueDate;

    Book(String isbn, String title, String author) {
        this.isbn = isbn;
        this.title = title;
        this.author = author;
    }

    @Override
    public String toString() {
        return isbn + " - " + title + " by " + author
                + (available ? " [Available]" : " [Issued " + issueDate + ", due " + dueDate + "]");
    }
}
