// MARWA
package Project;  //FOLDER KE LIYE
import java.util.ArrayList; //LIBRARY FILE: FOR STORING DETAILS 
import java.util.Scanner;

class Book {
    String title;
    String author;
    String status;

    public Book(String title, String author) { // FUNCTION 
        this.title = title;
        this.author = author;
        this.status = "Available";
    }
}

//ASHA
public class LibraryManagementSystem { //main class
    static ArrayList<Book> books = new ArrayList<>(); //store books objects
    static Scanner scanner = new Scanner(System.in); // user input read

    public static void main(String[] args) {
        while (true) {
            System.out.println("\nLibrary Management System");
            System.out.println("1. Add Book");
            System.out.println("2. Remove Book");
            System.out.println("3. Search Book");
            System.out.println("4. Issue Book");
            System.out.println("5. Return Book");
            System.out.println("6. Display All Books");
            System.out.println("7. Exit");

            System.out.print("Choose an option: ");
            int choice = scanner.nextInt();
            scanner.nextLine(); // Consume newline left-over

            switch (choice) {
                case 1:
                    addBook();
                    break;
                case 2:
                    removeBook();
                    break;
                case 3:
                    searchBook();
                    break;
                case 4:
                    issueBook();
                    break;
                case 5:
                    returnBook();
                    break;
                case 6:
                    displayAllBooks();
                    break;
                case 7:
                    System.exit(0);
                    break;
                default:
                    System.out.println("Invalid choice. Please choose again.");
            }
        }
    }

//AIZAZ
    static void addBook() {
        System.out.print("Enter book title: ");
        String title = scanner.nextLine();
        System.out.print("Enter book author: ");
        String author = scanner.nextLine();

        Book book = new Book(title, author);
        books.add(book);
        System.out.println("Book added successfully!");
    }

    static void removeBook() {
        System.out.print("Enter book title: ");
        String title = scanner.nextLine();

        for (Book book : books) {
            if (book.title.equalsIgnoreCase(title)) {
                books.remove(book);
                System.out.println("Book removed successfully!");
                return;    
            }
        }
        System.out.println("Book not found!");
    }

//INASS
    static void searchBook() {
        System.out.print("Enter book title: ");
        String title = scanner.nextLine();

        for (Book book : books) {
            if (book.title.equalsIgnoreCase(title)) {
                System.out.println("Book found!");
                System.out.println("Title: " + book.title);
                System.out.println("Author: " + book.author);
                System.out.println("Status: " + book.status);
                return;
            }
        }
        System.out.println("Book not found!");
    }

    static void issueBook() {
        System.out.print("Enter book title: ");
        String title = scanner.nextLine();

        for (Book book : books) {
            if (book.title.equalsIgnoreCase(title)) {
                if (book.status.equalsIgnoreCase("Available")) {
                    book.status = "Issued";
                    System.out.println("Book issued successfully!");
                } else {
                    System.out.println("Book already issued!");
                }
                return;
            }
        }
        System.out.println("Book not found!");
    }

//AYESHA
    static void returnBook() {
        System.out.print("Enter book title: ");
        String title = scanner.nextLine();

        for (Book book : books) {
            if (book.title.equalsIgnoreCase(title)) {
                if (book.status.equalsIgnoreCase("Issued")) {
                    book.status = "Available";
                    System.out.println("Book returned successfully!");
                } else {
                    System.out.println("Book already available!");
                }
                return;
            }
        }
        System.out.println("Book not found!");
    }

    static void displayAllBooks() {
        System.out.println("All Books:");
        for (Book book : books) {
            System.out.println("Title: " + book.title);
            System.out.println("Author: " + book.author);
            System.out.println("Status: " + book.status);
            System.out.println();
        }
    }
}


