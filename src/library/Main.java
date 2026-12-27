package library;

import java.io.IOException;
import java.time.LocalDate;
import java.time.format.DateTimeParseException;
import java.util.Scanner;

public class Main {
    private static final Scanner in = new Scanner(System.in);

    public static void main(String[] args) throws IOException {
        Library lib = new Library();
        lib.load();
        while (true) {
            System.out.println("\n1.Add book 2.Add member 3.Search 4.Issue 5.Return 6.Overdue 0.Exit");
            String choice = ask("Choice");
            if (choice.equals("0")) break;
            try {
                switch (choice) {
                    case "1": lib.addBook(ask("ISBN"), ask("Title"), ask("Author")); break;
                    case "2": System.out.println("Member id: " + lib.addMember(ask("Name")).id); break;
                    case "3": lib.search(ask("Title or author (Enter for all)")).forEach(System.out::println); break;
                    case "4":
                        String isbn = ask("ISBN");
                        int id = Integer.parseInt(ask("Member id"));
                        String date = ask("Issue date yyyy-mm-dd (Enter for today)");
                        lib.issue(isbn, id, date.isEmpty() ? LocalDate.now() : LocalDate.parse(date));
                        System.out.println("Issued");
                        break;
                    case "5": lib.giveBack(ask("ISBN")); System.out.println("Returned"); break;
                    case "6":
                        if (lib.overdue().isEmpty()) System.out.println("No overdue books");
                        else lib.overdue().forEach(System.out::println);
                        break;
                    default: System.out.println("Invalid choice");
                }
                lib.save();
            } catch (NumberFormatException e) {
                System.out.println("Enter a valid number");
            } catch (DateTimeParseException e) {
                System.out.println("Use the date format yyyy-mm-dd");
            } catch (IllegalArgumentException e) {
                System.out.println(e.getMessage());
            }
        }
    }

    private static String ask(String label) {
        System.out.print(label + ": ");
        return in.nextLine().trim();
    }
}
