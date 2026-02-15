class LibraryBook {
    String title;
    int price;

    // 1. Default constructor (no data provided)
    LibraryBook() {
        title = "Unknown";
        price = 0;
    }

    // 2. Constructor with title only
    LibraryBook(String t) {
        title = t;
        price = 500;
    }

    // 3. Constructor with title and price
    LibraryBook(String t, int p) {
        title = t;
        price = p;
    }

    void display() {
        System.out.println("Title: " + title);
        System.out.println("Price: " + price);
        System.out.println("-------------------");
    }
}

public class Main {
    public static void main(String[] args) {

        // Object using default constructor
        LibraryBook b1 = new LibraryBook();

        // Object using constructor with title
        LibraryBook b2 = new LibraryBook("Java Programming");

        // Object using constructor with title and price
        LibraryBook b3 = new LibraryBook("Data Structures", 900);

        b1.display();
        b2.display();
        b3.display();
    }
}
