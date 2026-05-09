package smartlibrarymanagementsystem;

import java.util.ArrayList;

// Book class for representing books in the library system
// This version adds a BookState field and simple methods to use it.
public class K2557703_Book {

    // Book fields for basic book details
    private String bookId;        // Unique identifier for the book
    private String title;         // Title of the book
    private String author;        // Author of the book
    private String category;      // Category or genre of the book
    private String isbn;          // ISBN number for the book
    private int borrowCount = 0;  // Initialize borrowCount to 0 in the field declaration

    // Field to store the availability status of the book (Available, Borrowed, Reserved)
    private String availabilityStatus;

    // List to store the borrowed history of the book
    private java.util.List<String> borrowedHistory;

    // --- New field: state object for managing the book's state ---
    private K2557703_BookState state;  // The current state of the book (Available, Borrowed, Reserved)

    // Constructor using the builder pattern to initialize the book object
    private K2557703_Book(BookBuilder builder) {
        this.bookId = builder.bookId;           
        this.title = builder.title;
        this.author = builder.author;
        this.category = builder.category;
        this.isbn = builder.isbn;
        this.availabilityStatus = "Available";  // Initially, the book is available
        this.borrowedHistory = new ArrayList<>();  // Empty borrowed history
        this.state = new K2557703_AvailableState(); // Initially, the book's state is available
    }

    // Existing getters for book details
    public String getBookId() { return bookId; }
    public String getTitle() { return title; }
    public String getAuthor() { return author; }
    public String getAvailabilityStatus() { return availabilityStatus; }

    // Setter for availabilityStatus to change the status (Available, Borrowed, Reserved)
    public void setAvailabilityStatus(String status) { this.availabilityStatus = status; }

    // Setters for other book details
    public void setTitle(String title) {
        this.title = title;
    }

    public void setAuthor(String author) {
        this.author = author;
    }

    public void setCategory(String category) {
        this.category = category;
    }

    public void setISBN(String isbn) {
        this.isbn = isbn;
    }

    // Getter and setter for borrowCount
    public int getBorrowCount() {
        return borrowCount;
    }

    public void setBorrowCount(int borrowCount) {
        this.borrowCount = borrowCount;
    }

    // Method to increment the borrow count each time the book is borrowed
    public void incrementBorrowCount() {
        this.borrowCount++;
    }

    // Getter for borrowed history
    public java.util.List<String> getBorrowedHistory() { 
        return borrowedHistory; 
    }
    
    // Method to add a record to the borrowed history
    public void addHistory(String record) { 
        borrowedHistory.add(record); 
    }

    // --- New: state accessors ---
    // Method to get the current state of the book
    public K2557703_BookState getState() {
        return state;
    }

    // Getter for category
    public String getCategory() {
        return category;
    }

    // Method to set the book's state and synchronize with availability status
    public void setState(K2557703_BookState state) {
        this.state = state;
        // Synchronize availability status with the current state (e.g., Available, Borrowed, Reserved)
        this.availabilityStatus = state.getStateName();
    }

    // Helper methods to change state using the book's current state
    // These methods delegate the operations to the current state of the book
    public void borrowByState() {
        // Check if the book is available before borrowing
        if ("Available".equals(this.availabilityStatus)) {
            state.borrow(this);  // Delegate the borrow operation to the current state
        } else {
            System.out.println("Book cannot be borrowed, it's already " + availabilityStatus);  // If not available
        }
    }

    // Method to handle book return using the current state
    public void returnByState() {
        state.returnBook(this);  // Delegate the return operation to the current state
    }

    // Method to handle book reservation using the current state
    public void reserveByState() {
        state.reserve(this);  // Delegate the reservation operation to the current state
    }

    // Builder pattern for creating a book object
    public static class BookBuilder {
        private String bookId;
        private String title;
        private String author;
        private String category;
        private String isbn;

        // Constructor for initializing a book with ID and title
        public BookBuilder(String bookId, String title) {
            this.bookId = bookId;
            this.title = title;
        }

        // Setter methods for optional fields
        public BookBuilder setAuthor(String author) { this.author = author; return this; }
        public BookBuilder setCategory(String category) { this.category = category; return this; }
        public BookBuilder setISBN(String isbn) { this.isbn = isbn; return this; }

        // Build method to create a K2557703_Book object
        public K2557703_Book build() {
            return new K2557703_Book(this);
        }
    }

    // Override the toString method to print book details
    @Override
    public String toString() {
        return bookId + " - " + title + " (" + availabilityStatus + ")";  // Format book details for printing
    }
}
