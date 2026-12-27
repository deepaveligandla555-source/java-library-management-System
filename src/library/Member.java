package library;

import java.util.ArrayList;
import java.util.List;

public class Member {
    final int id;
    final String name;
    final List<Book> borrowedBooks = new ArrayList<>();

    Member(int id, String name) {
        this.id = id;
        this.name = name;
    }
}
