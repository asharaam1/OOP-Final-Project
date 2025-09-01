# Library Management System

A simple console-based Library Management System implemented in Java. This project allows users to manage a collection of books, including adding, removing, searching, issuing, and returning books.

## Features

- **Add Book**: Add a new book to the library with title and author.
- **Remove Book**: Remove an existing book from the library by title.
- **Search Book**: Search for a book by title and display its details.
- **Issue Book**: Issue an available book to a user.
- **Return Book**: Return an issued book to the library.
- **Display All Books**: View all books in the library with their details.
- **Exit**: Exit the application.

## Prerequisites

- Java Development Kit (JDK) installed on your system (version 8 or higher recommended).

## How to Compile

Navigate to the project directory and compile the Java file:

```bash
javac Project/LibraryManagementSystem.java
```

## How to Run

After compilation, run the program:

```bash
java Project.LibraryManagementSystem
```

## Usage

Upon running the program, you will see a menu with the following options:

1. **Add Book**: Enter the book title and author when prompted.
2. **Remove Book**: Enter the book title to remove it.
3. **Search Book**: Enter the book title to search and view details.
4. **Issue Book**: Enter the book title to issue it (if available).
5. **Return Book**: Enter the book title to return it (if issued).
6. **Display All Books**: View all books in the library.
7. **Exit**: Close the application.

## Code Structure

### Book Class
```java
class Book {
    String title;
    String author;
    String status;

    public Book(String title, String author) {
        this.title = title;
        this.author = author;
        this.status = "Available";
    }
}
```

- Represents a book with title, author, and status (Available or Issued).

### LibraryManagementSystem Class
- Main class containing the menu-driven interface and static methods for each operation.
- Uses an ArrayList to store Book objects.
- Utilizes Scanner for user input.

## Contributors

- MARWA: Package declaration and Book class
- ASHA RAM (me): Main class and menu system
- AIZAZ KHAN: Add and remove book functionalities
- INASS AMJAD: Search and issue book functionalities
- AYESHA RIAZ: Return book and display functionalities

## Example Interaction

```
Library Management System
1. Add Book
2. Remove Book
3. Search Book
4. Issue Book
5. Return Book
6. Display All Books
7. Exit
Choose an option: 1
Enter book title: Java Programming
Enter book author: John Doe
Book added successfully!
```

## License

This project is for educational purposes. Feel free to modify and distribute.