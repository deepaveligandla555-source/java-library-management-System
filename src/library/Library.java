package library;

import java.io.IOException;
import java.nio.file.*;
import java.time.LocalDate;
import java.util.*;

public class Library {
    final Map<String, Book> books = new HashMap<>();
    final List<Member> members = new ArrayList<>();
    private final Path file = Paths.get("library.txt");

    void addBook(String isbn, String title, String author) {
        check(isbn, title, author);
        if (books.containsKey(isbn)) throw new IllegalArgumentException("ISBN already exists");
        books.put(isbn, new Book(isbn, title, author));
    }

    Member addMember(String name) {
        check(name);
        Member m = new Member(members.size() + 1, name);
        members.add(m);
        return m;
    }

    private void check(String... values) {
        for (String v : values) {
            if (v.isEmpty() || v.contains("|")) throw new IllegalArgumentException("Empty value or | not allowed");
        }
    }

    List<Book> search(String word) {
        String w = word.toLowerCase();
        List<Book> found = new ArrayList<>();
        for (Book b : books.values()) {
            if (b.title.toLowerCase().contains(w) || b.author.toLowerCase().contains(w)) found.add(b);
        }
        found.sort(Comparator.comparing((Book b) -> b.title, String.CASE_INSENSITIVE_ORDER));
        return found;
    }

    void issue(String isbn, int memberId, LocalDate date) {
        Book b = findBook(isbn);
        Member m = findMember(memberId);
        if (!b.available) throw new IllegalArgumentException("Book is already issued");
        b.available = false;
        b.issueDate = date;
        b.dueDate = date.plusDays(14);
        m.borrowedBooks.add(b);
    }

    void giveBack(String isbn) {
        Book b = findBook(isbn);
        if (b.available) throw new IllegalArgumentException("Book is not issued");
        for (Member m : members) m.borrowedBooks.remove(b);
        b.available = true;
        b.issueDate = null;
        b.dueDate = null;
    }

    List<Book> overdue() {
        List<Book> list = new ArrayList<>();
        for (Book b : books.values()) {
            if (!b.available && b.dueDate.isBefore(LocalDate.now())) list.add(b);
        }
        list.sort(Comparator.comparing((Book b) -> b.dueDate));
        return list;
    }

    private Book findBook(String isbn) {
        Book b = books.get(isbn);
        if (b == null) throw new IllegalArgumentException("Book not found");
        return b;
    }

    private Member findMember(int id) {
        for (Member m : members) if (m.id == id) return m;
        throw new IllegalArgumentException("Member not found");
    }

    void save() throws IOException {
        List<String> lines = new ArrayList<>();
        for (Book b : books.values()) lines.add("B|" + b.isbn + "|" + b.title + "|" + b.author);
        for (Member m : members) {
            lines.add("M|" + m.name);
            for (Book b : m.borrowedBooks) lines.add("L|" + b.isbn + "|" + m.id + "|" + b.issueDate);
        }
        Files.write(file, lines);
    }

    void load() throws IOException {
        if (!Files.exists(file)) return; // first run
        for (String line : Files.readAllLines(file)) {
            String[] p = line.split("\\|");
            if (p[0].equals("B")) addBook(p[1], p[2], p[3]);
            else if (p[0].equals("M")) addMember(p[1]);
            else if (p[0].equals("L")) issue(p[1], Integer.parseInt(p[2]), LocalDate.parse(p[3]));
        }
    }
}
