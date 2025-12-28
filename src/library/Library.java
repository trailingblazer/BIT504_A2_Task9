// BIT504 - YourName - YourStudentID - Assessment 2
package library;

import java.io.BufferedReader;
import java.io.FileReader;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Library {
    private static Library instance;

    private List<Member> members;
    private List<Book> books;
    private Scanner scanner;

    // Private constructor - loads files
    private Library() {
        members = new ArrayList<>();
        books = new ArrayList<>();
        scanner = new Scanner(System.in);
        loadMembers();
        loadBooks();
    }

    // Singleton access
    public static Library getInstance() {
        if (instance == null) {
            instance = new Library();
        }
        return instance;
    }

    public List<Member> getMembers() { return members; }
    public List<Book> getBooks() { return books; }
    public Scanner getScanner() { return scanner; }

    private void loadMembers() {
        try (BufferedReader br = new BufferedReader(new FileReader("members.txt"))) {
            String line;
            while ((line = br.readLine()) != null) {
                String[] parts = line.split(",");
                if (parts.length == 4) {
                    members.add(new Member(parts[0].trim(), parts[1].trim(),
                            parts[2].trim(), Integer.parseInt(parts[3].trim())));
                }
            }
        } catch (Exception e) {
            System.out.println("Error loading members.txt: " + e.getMessage());
        }
    }

    private void loadBooks() {
        try (BufferedReader br = new BufferedReader(new FileReader("books.txt"))) {
            String line;
            while ((line = br.readLine()) != null) {
                String[] parts = line.split(",");
                if (parts.length == 7) {
                    books.add(new Book(parts[0].trim(), parts[1].trim(), parts[2].trim(),
                            parts[3].trim(), parts[4].trim(), parts[5].trim(),
                            Integer.parseInt(parts[6].trim())));
                }
            }
        } catch (Exception e) {
            System.out.println("Error loading books.txt: " + e.getMessage());
        }
    }

    // Helper methods
    public Book findBookById(String id) {
        for (Book b : books) {
            if (b.getId().equalsIgnoreCase(id)) return b;
        }
        return null;
    }

    public Member findMemberById(String id) {
        for (Member m : members) {
            if (m.getId().equalsIgnoreCase(id)) return m;
        }
        return null;
    }

    public void addNewMember() {
        System.out.print("Enter First Name: ");
        String first = scanner.nextLine().trim();
        System.out.print("Enter Last Name: ");
        String last = scanner.nextLine().trim();
        System.out.print("Enter Age: ");
        int age = Integer.parseInt(scanner.nextLine().trim());

        String newId = String.valueOf(members.size() + 1);
        Member newMember = new Member(newId, first, last, age);
        members.add(newMember);
        System.out.println("New member added: " + newMember);
    }

    public void addNewBook() {
        System.out.print("Enter ISBN: ");
        String isbn = scanner.nextLine().trim();
        System.out.print("Enter Title: ");
        String title = scanner.nextLine().trim();
        System.out.print("Enter Author: ");
        String author = scanner.nextLine().trim();
        System.out.print("Enter Publication Date (YYYY-MM-DD): ");
        String date = scanner.nextLine().trim();
        System.out.print("Enter Genre: ");
        String genre = scanner.nextLine().trim();
        System.out.print("Enter Age Rating: ");
        int rating = Integer.parseInt(scanner.nextLine().trim());

        String newId = String.valueOf(books.size() + 1);
        Book newBook = new Book(newId, isbn, title, author, date, genre, rating);
        books.add(newBook);
        System.out.println("New book added: " + newBook);
    }
}