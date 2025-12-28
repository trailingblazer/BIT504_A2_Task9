// BIT504 - YourName - YourStudentID - Assessment 2
package library;  // ← change if needed

public class Book {
    private String id;
    private String isbn;
    private String title;
    private String author;
    private String publicationDate;
    private String genre;
    private int ageRating;
    private boolean borrowed;
    private String borrowedByMemberId; // null = available

    // Constructor
    public Book(String id, String isbn, String title, String author,
                String publicationDate, String genre, int ageRating) {
        this.id = id;
        this.isbn = isbn;
        this.title = title;
        this.author = author;
        this.publicationDate = publicationDate;
        this.genre = genre;
        this.ageRating = ageRating;
        this.borrowed = false;
        this.borrowedByMemberId = null;
    }

    // Getters
    public String getId() { return id; }
    public String getIsbn() { return isbn; }
    public String getTitle() { return title; }
    public String getAuthor() { return author; }
    public String getPublicationDate() { return publicationDate; }
    public String getGenre() { return genre; }
    public int getAgeRating() { return ageRating; }
    public boolean isBorrowed() { return borrowed; }
    public String getBorrowedByMemberId() { return borrowedByMemberId; }

    // Methods for borrowing/returning
    public void borrow(String memberId) {
        this.borrowed = true;
        this.borrowedByMemberId = memberId;
    }

    public void returnBook() {
        this.borrowed = false;
        this.borrowedByMemberId = null;
    }

    @Override
    public String toString() {
        String status = borrowed ? " (Borrowed by Member ID: " + borrowedByMemberId + ")" : " (Available)";
        return "ID: " + id + " | " + title + " by " + author +
               " | Genre: " + genre + " | Age Rating: " + ageRating + status;
    }
}