
import java.util.ArrayList;

public class Library {

    private ArrayList<Book> books = new ArrayList<>();

    // Add Book
    public void addBook(Book book) {
        books.add(book);
        System.out.println(book.getBookName() + " added successfully!");
    }

    // Borrow Book
    public void borrowBook(int bookId, User user) {

        for (Book book : books) {

            if (book.getBookId() == bookId) {

                if (book.isAvailable()) {
                    book.setAvailable(false);

                    System.out.println(user.getUserName()
                            + " borrowed " + book.getBookName());
                } else {
                    System.out.println("Book is already borrowed!");
                }

                return;
            }
        }

        System.out.println("Book not found!");
    }

    // Return Book
    public void returnBook(int bookId) {

        for (Book book : books) {

            if (book.getBookId() == bookId) {

                if (!book.isAvailable()) {
                    book.setAvailable(true);
                    System.out.println(book.getBookName()
                            + " returned successfully!");
                } else {
                    System.out.println("Book is already available!");
                }

                return;
            }
        }

        System.out.println("Book not found!");
    }

    // Display all books
    public void displayBooks() {

        System.out.println("\n--- Library Books ---");

        for (Book book : books) {
            book.displayBook();
            System.out.println("----------------");
        }
    }

    // Main method
    public static void main(String[] args) {

        Library library = new Library();

        // Create books
        Book b1 = new Book(101, "Java Programming", "James Gosling");
        Book b2 = new Book(102, "Python Programming", "Guido van Rossum");

        // Add books
        library.addBook(b1);
        library.addBook(b2);

        // Create student user
        User user = new StudentUser(1, "Subham");

        // Display user information
        user.displayRole();

        // Display books
        library.displayBooks();

        // Borrow book
        library.borrowBook(101, user);

        // Return book
        library.returnBook(101);

        // Display updated books
        library.displayBooks();
    }
}
