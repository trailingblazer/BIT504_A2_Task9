// BIT504 - YourName - YourStudentID - Assessment 2
package library;

import java.util.Scanner;

public class LibraryApp {

    private static Library library = Library.getInstance();
    private static Scanner scanner = library.getScanner();

    public static void main(String[] args) {
        System.out.println("========================================");
        System.out.println("   Welcome to the Library System");
        System.out.println("========================================");

        while (true) {
            displayMainMenu();
            int choice = getIntInput("Enter your choice (0 to exit): ");

            if (choice == 0) {
                System.out.println("Thank you for using the Library System. Goodbye!");
                break;
            }

            switch (choice) {
                case 1 -> bookManagementMenu();
                case 2 -> memberManagementMenu();
                case 3 -> loanManagementMenu();
                default -> System.out.println("Invalid choice. Please try again.");
            }
        }
        scanner.close();
    }

    private static void displayMainMenu() {
        System.out.println("\n--- Main Menu ---");
        System.out.println("1. Book Management");
        System.out.println("2. Member Management");
        System.out.println("3. Loan Management");
        System.out.println("0. Exit");
    }

    private static void bookManagementMenu() {
        while (true) {
            System.out.println("\n--- Book Management ---");
            System.out.println("1. Display all books");
            System.out.println("2. Add new book");
            System.out.println("3. Search book by ID");
            System.out.println("0. Back to main menu");

            int choice = getIntInput("Enter choice: ");
            if (choice == 0) break;

            switch (choice) {
                case 1 -> displayAllBooks();
                case 2 -> library.addNewBook();
                case 3 -> searchBookById();
                default -> System.out.println("Invalid option.");
            }
        }
    }

    private static void memberManagementMenu() {
        while (true) {
            System.out.println("\n--- Member Management ---");
            System.out.println("1. Display all members");
            System.out.println("2. Add new member");
            System.out.println("3. Search member by ID");
            System.out.println("0. Back to main menu");

            int choice = getIntInput("Enter choice: ");
            if (choice == 0) break;

            switch (choice) {
                case 1 -> displayAllMembers();
                case 2 -> library.addNewMember();
                case 3 -> searchMemberById();
                default -> System.out.println("Invalid option.");
            }
        }
    }

    private static void loanManagementMenu() {
        while (true) {
            System.out.println("\n--- Loan Management ---");
            System.out.println("1. Borrow a book");
            System.out.println("2. Return a book");
            System.out.println("3. Display borrowed books");
            System.out.println("0. Back to main menu");

            int choice = getIntInput("Enter choice: ");
            if (choice == 0) break;

            switch (choice) {
                case 1 -> borrowBook();
                case 2 -> returnBook();
                case 3 -> displayBorrowedBooks();
                default -> System.out.println("Invalid option.");
            }
        }
    }

    private static void displayAllBooks() {
        System.out.println("\n--- All Books ---");
        for (Book b : library.getBooks()) {
            System.out.println(b);
        }
    }

    private static void displayAllMembers() {
        System.out.println("\n--- All Members ---");
        for (Member m : library.getMembers()) {
            System.out.println(m);
        }
    }

    private static void displayBorrowedBooks() {
        System.out.println("\n--- Currently Borrowed Books ---");
        boolean found = false;
        for (Book b : library.getBooks()) {
            if (b.isBorrowed()) {
                System.out.println(b);
                found = true;
            }
        }
        if (!found) System.out.println("No books are currently borrowed.");
    }

    private static void searchBookById() {
        System.out.print("Enter Book ID: ");
        String id = scanner.nextLine().trim();
        Book book = library.findBookById(id);
        if (book != null) {
            System.out.println("Found: " + book);
        } else {
            System.out.println("Book not found.");
        }
    }

    private static void searchMemberById() {
        System.out.print("Enter Member ID: ");
        String id = scanner.nextLine().trim();
        Member member = library.findMemberById(id);
        if (member != null) {
            System.out.println("Found: " + member);
        } else {
            System.out.println("Member not found.");
        }
    }

    private static void borrowBook() {
        System.out.print("Enter Member ID: ");
        String memberId = scanner.nextLine().trim();
        Member member = library.findMemberById(memberId);
        if (member == null) {
            System.out.println("Member not found.");
            return;
        }

        System.out.print("Enter Book ID to borrow: ");
        String bookId = scanner.nextLine().trim();
        Book book = library.findBookById(bookId);
        if (book == null) {
            System.out.println("Book not found.");
            return;
        }
        if (book.isBorrowed()) {
            System.out.println("Book is already borrowed.");
            return;
        }
        if (member.getAge() < book.getAgeRating()) {
            System.out.println("Member is too young for this book (Age rating: " + book.getAgeRating() + ")");
            return;
        }

        book.borrow(memberId);
        System.out.println("Book successfully borrowed by " + member.getFullName());
    }

    private static void returnBook() {
        System.out.print("Enter Book ID to return: ");
        String bookId = scanner.nextLine().trim();
        Book book = library.findBookById(bookId);
        if (book == null) {
            System.out.println("Book not found.");
            return;
        }
        if (!book.isBorrowed()) {
            System.out.println("This book is not currently borrowed.");
            return;
        }

        book.returnBook();
        System.out.println("Book successfully returned: " + book.getTitle());
    }

    private static int getIntInput(String prompt) {
        while (true) {
            System.out.print(prompt);
            String input = scanner.nextLine().trim();
            try {
                return Integer.parseInt(input);
            } catch (NumberFormatException e) {
                System.out.println("Please enter a valid number.");
            }
        }
    }
}