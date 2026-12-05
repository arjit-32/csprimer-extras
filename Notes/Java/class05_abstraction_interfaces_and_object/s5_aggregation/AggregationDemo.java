package class05_abstraction_interfaces_and_object.s5_aggregation;

import java.util.ArrayList;
import java.util.List;

/**
 * AggregationDemo — weak "has-a": parts are created outside and survive if the whole is gone.
 */
public class AggregationDemo {

    static class Book {
        final String title;
        Book(String title) { this.title = title; }
    }

    static class Library {
        final String name;
        final List<Book> books = new ArrayList<>();

        Library(String name) { this.name = name; }

        void addBook(Book book) { books.add(book); }   // passed in from outside

        void displayInfo() {
            System.out.println("Library: " + name);
            books.forEach(b -> System.out.println("  - " + b.title));
        }
    }

    public static void main(String[] args) {
        Book b1 = new Book("Head First Java");
        Book b2 = new Book("Clean Code");

        Library library = new Library("City Library");
        library.addBook(b1);
        library.addBook(b2);
        library.displayInfo();

        // Library goes away, but books still exist independently
        library = null;
        System.out.println("Library removed; still have book: " + b1.title);
    }
}
