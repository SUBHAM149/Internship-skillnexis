1. Use ArrayList to store student names and print them
File name: StudentArrayList.java

import java.util.ArrayList;

public class StudentArrayList {
    public static void main(String[] args) {

        ArrayList<String> students = new ArrayList<>();

        students.add("Subham");
        students.add("Rahul");
        students.add("Amit");
        students.add("Priya");
        students.add("Sneha");

        System.out.println("Student Names:");

        for (String name : students) {
            System.out.println(name);
        }
    }
}



Explanation:
- ArrayList stores multiple student names.
- add() inserts names into the list.
- Enhanced for loop prints all student names.

Sample Output:
------------------
Student Names:
Subham
Rahul
Amit
Priya
Sneha



2. Implement a HashMap of roll numbers to student names
File name: StudentHashMap.java

import java.util.HashMap;
import java.util.Map;

public class StudentHashMap {
    public static void main(String[] args) {

        HashMap<Integer, String> students = new HashMap<>();

        students.put(101, "Subham");
        students.put(102, "Rahul");
        students.put(103, "Amit");
        students.put(104, "Priya");
        students.put(105, "Sneha");

        System.out.println("Student Records:");

        for (Map.Entry<Integer, String> entry : students.entrySet()) {
            System.out.println(
                "Roll Number: " + entry.getKey()
                + ", Name: " + entry.getValue()
            );
        }

        System.out.println("Student with Roll Number 101: "
                + students.get(101));
    }
}



Explanation:
- HashMap stores data in key-value pairs.
- Roll number is the key.
- Student name is the value.
- put() inserts records.
- get() retrieves a student's name.
Sample Output:
Student Records:
Roll Number: 101, Name: Subham
Roll Number: 102, Name: Rahul
Roll Number: 103, Name: Amit
Roll Number: 104, Name: Priya
Roll Number: 105, Name: Sneha

Student with Roll Number 101: Subham


Note: HashMap does not guarantee insertion order.

3. Sort a list of numbers using Collections
File name: SortNumbers.java

import java.util.ArrayList;
import java.util.Collections;

public class SortNumbers {
    public static void main(String[] args) {

        ArrayList<Integer> numbers = new ArrayList<>();

        numbers.add(50);
        numbers.add(10);
        numbers.add(40);
        numbers.add(20);
        numbers.add(30);

        System.out.println("Original List: " + numbers);

        Collections.sort(numbers);

        System.out.println("Ascending Order: " + numbers);

        Collections.reverse(numbers);

        System.out.println("Descending Order: " + numbers);
    }
}



Explanation:
- Collections.sort() sorts numbers in ascending order.
- Collections.reverse() reverses the list to descending order.
Sample Output:
Original List: [50, 10, 40, 20, 30]
Ascending Order: [10, 20, 30, 40, 50]
Descending Order: [50, 40, 30, 20, 10]



4. Mini Project: Library Management System using OOP + File Handling
Mini Project
 Beginner Friendly


Project features:
- Add new books.
- Display all books.
- Search books by ID.
- Issue a book.
- Return a book.
- Save book records in a text file.
- Load saved records when the program starts.
File name: LibraryManagementSystem.java

import java.util.*;
import java.io.*;

class Book {
    int id;
    String title;
    String author;
    boolean issued;

    Book(int id, String title, String author, boolean issued) {
        this.id = id;
        this.title = title;
        this.author = author;
        this.issued = issued;
    }

    void display() {
        System.out.println(
            "ID: " + id +
            " | Title: " + title +
            " | Author: " + author +
            " | Status: " + (issued ? "Issued" : "Available")
        );
    }

    String toFileString() {
        return id + "," + title + "," + author + "," + issued;
    }
}

public class LibraryManagementSystem {

    static ArrayList<Book> books = new ArrayList<>();
    static Scanner sc = new Scanner(System.in);

    static final String FILE_NAME = "books.txt";

    // Load books from file
    static void loadBooks() {
        File file = new File(FILE_NAME);

        if (!file.exists()) {
            return;
        }

        try (BufferedReader br = new BufferedReader(
                new FileReader(file))) {

            String line;

            while ((line = br.readLine()) != null) {
                String[] data = line.split(",", -1);

                if (data.length == 4) {
                    int id = Integer.parseInt(data[0]);
                    String title = data[1];
                    String author = data[2];
                    boolean issued = Boolean.parseBoolean(data[3]);

                    books.add(new Book(id, title, author, issued));
                }
            }

        } catch (IOException | NumberFormatException e) {
            System.out.println("Error loading books: " + e.getMessage());
        }
    }

    // Save books to file
    static void saveBooks() {
        try (BufferedWriter bw = new BufferedWriter(
                new FileWriter(FILE_NAME))) {

            for (Book book : books) {
                bw.write(book.toFileString());
                bw.newLine();
            }

        } catch (IOException e) {
            System.out.println("Error saving books: " + e.getMessage());
        }
    }

    // Add a new book
    static void addBook() {
        try {
            System.out.print("Enter Book ID: ");
            int id = Integer.parseInt(sc.nextLine());

            if (findBook(id) != null) {
                System.out.println("Book ID already exists!");
                return;
            }

            System.out.print("Enter Book Title: ");
            String title = sc.nextLine();

            System.out.print("Enter Author Name: ");
            String author = sc.nextLine();

            if (title.isBlank() || author.isBlank()
                    || title.contains(",") || author.contains(",")) {
                System.out.println("Invalid book details!");
                return;
            }

            books.add(new Book(id, title, author, false));
            saveBooks();

            System.out.println("Book added successfully!");

        } catch (NumberFormatException e) {
            System.out.println("Please enter a valid numeric ID.");
        }
    }

    // Display all books
    static void displayBooks() {
        if (books.isEmpty()) {
            System.out.println("No books available.");
            return;
        }

        System.out.println("\n--- Library Books ---");

        for (Book book : books) {
            book.display();
        }
    }

    // Find book by ID
    static Book findBook(int id) {
        for (Book book : books) {
            if (book.id == id) {
                return book;
            }
        }
        return null;
    }

    // Search a book
    static void searchBook() {
        try {
            System.out.print("Enter Book ID: ");
            int id = Integer.parseInt(sc.nextLine());

            Book book = findBook(id);

            if (book != null) {
                book.display();
            } else {
                System.out.println("Book not found!");
            }

        } catch (NumberFormatException e) {
            System.out.println("Invalid Book ID!");
        }
    }

    // Issue a book
    static void issueBook() {
        try {
            System.out.print("Enter Book ID to issue: ");
            int id = Integer.parseInt(sc.nextLine());

            Book book = findBook(id);

            if (book == null) {
                System.out.println("Book not found!");
            } else if (book.issued) {
                System.out.println("Book is already issued!");
            } else {
                book.issued = true;
                saveBooks();
                System.out.println("Book issued successfully!");
            }

        } catch (NumberFormatException e) {
            System.out.println("Invalid Book ID!");
        }
    }

    // Return a book
    static void returnBook() {
        try {
            System.out.print("Enter Book ID to return: ");
            int id = Integer.parseInt(sc.nextLine());

            Book book = findBook(id);

            if (book == null) {
                System.out.println("Book not found!");
            } else if (!book.issued) {
                System.out.println("Book is already available!");
            } else {
                book.issued = false;
                saveBooks();
                System.out.println("Book returned successfully!");
            }

        } catch (NumberFormatException e) {
            System.out.println("Invalid Book ID!");
        }
    }

    public static void main(String[] args) {

        loadBooks();

        while (true) {

            System.out.println("\n===== LIBRARY MANAGEMENT SYSTEM =====");
            System.out.println("1. Add Book");
            System.out.println("2. Display Books");
            System.out.println("3. Search Book");
            System.out.println("4. Issue Book");
            System.out.println("5. Return Book");
            System.out.println("6. Exit");

            System.out.print("Enter your choice: ");

            String choice = sc.nextLine();

            switch (choice) {

                case "1":
                    addBook();
                    break;

                case "2":
                    displayBooks();
                    break;

                case "3":
                    searchBook();
                    break;

                case "4":
                    issueBook();
                    break;

                case "5":
                    returnBook();
                    break;

                case "6":
                    saveBooks();
                    System.out.println("Thank you for using Library System!");
                    sc.close();
                    return;

                default:
                    System.out.println("Invalid choice! Try again.");
            }
        }
    }
}



Sample Output








dev.to


===== LIBRARY MANAGEMENT SYSTEM =====
1. Add Book
2. Display Books
3. Search Book
4. Issue Book
5. Return Book
6. Exit

Enter your choice: 1

Enter Book ID: 101
Enter Book Title: Java Programming
Enter Author Name: James Gosling

Book added successfully!

Enter your choice: 2

--- Library Books ---
ID: 101 | Title: Java Programming
| Author: James Gosling | Status: Available

Enter your choice: 4

Enter Book ID to issue: 101
Book issued successfully!


Concepts used
Concept	Purpose
Class and Object	Represent books
Encapsulation basics	Organize book data and operations
ArrayList	Store book records
Scanner	Accept user input
FileWriter	Save records
FileReader	Read records
BufferedReader	Read file line by line
BufferedWriter	Write records
Exception Handling	Handle invalid inputs and file errors
Switch	Manage menu options

Important: The program creates books.txt automatically in your working directory. It saves the records so they remain available after restarting the program.

5. Final Project Report – Library Management System
Here is a ready-to-submit project report.
PROJECT REPORT
Library Management System Using Java
1. Introduction
The Library Management System is a console-based Java application developed to manage library book records efficiently. It allows users to add, display, search, issue, and return books. The project uses Object-Oriented Programming (OOP), Java Collections, and File Handling concepts.
2. Objectives
- To manage book information digitally.
- To store and retrieve book records.
- To simplify book issuing and returning.
- To understand Java Collections and OOP concepts.
- To implement permanent data storage using file handling.
3. Technologies Used
- Programming Language: Java
- IDE: Eclipse / IntelliJ IDEA / VS Code
- Collection Framework: ArrayList
- File Handling: FileReader, FileWriter, BufferedReader, BufferedWriter
- Input Handling: Scanner
4. Project Modules
Add Book: Accepts book ID, title, and author name and stores the information.

Display Books: Displays all available book records and their current status.

Search Book: Searches for a particular book using its ID.

Issue Book: Changes the book status from Available to Issued.

Return Book: Changes the book status from Issued to Available.

File Handling: Saves book information into a text file and loads the records when the application starts.
5. Project Logic
The program starts by loading previously saved book records from a text file. It then displays a menu containing different library operations.

The user selects an operation using the menu. Based on the selected option, the application performs the required operation using ArrayList and Book objects.

Whenever a book is added, issued, or returned, the updated records are saved into the text file. The application continues running until the user selects the Exit option.
6. Concepts Implemented
- Classes and Objects
- Constructors
- ArrayList
- Loops and Conditional Statements
- Switch Case
- File Handling
- Exception Handling
- Methods and Object-Oriented Programming
7. Advantages
- Easy to use and understand.
- Reduces manual record management.
- Provides quick book searching.
- Maintains book issue and return status.
- Stores records permanently using file handling.
8. Conclusion
The Library Management System successfully demonstrates the practical implementation of Java programming concepts. Through this project, I gained practical knowledge of OOP, Collections Framework, ArrayList, and File Handling. This project improved my understanding of developing menu-driven Java applications and managing data efficiently.
9. Future Enhancements
- Add student/member management.
- Introduce login authentication.
- Add book categories.
- Generate issue and return reports.
- Connect the application to a database such as MySQL.





How to organize your project in VS Code
Create one folder with this structure:
Java-Collections-Assignment/
│
├── StudentArrayList.java
├── StudentHashMap.java
├── SortNumbers.java
├── LibraryManagementSystem.java
└── books.txt
