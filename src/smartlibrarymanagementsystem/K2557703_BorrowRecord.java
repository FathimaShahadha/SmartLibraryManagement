package smartlibrarymanagementsystem;

import java.time.LocalDate;

// This class is used to store ONE borrow action.
// Every time a user borrows a book, one object of this class is created.

public class K2557703_BorrowRecord {

    // ------------------------------
    // Attributes (Encapsulation)
    // ------------------------------

    private String transactionId;      // Unique ID for each borrow
    private K2557703_User user;        // Who borrowed
    private K2557703_Book book;        // Which book was borrowed
    private LocalDate borrowDate;      // When the book was borrowed
    private LocalDate dueDate;         // When the user must return it
    private LocalDate returnDate;      // When user actually returned (null if not returned yet)

    // ------------------------------
    // Constructor 
    // ------------------------------
    public K2557703_BorrowRecord(String transactionId, 
                                      K2557703_User user, 
                                      K2557703_Book book, 
                                      LocalDate borrowDate, 
                                      LocalDate dueDate) {

        // Simple beginner-level assignments
        this.transactionId = transactionId; // Set unique transaction ID
        this.user = user; // Set the user who borrowed the book
        this.book = book; // Set the borrowed book
        this.borrowDate = borrowDate; // Set borrow date
        this.dueDate = dueDate; // Set due date
        this.returnDate = null; // Not returned yet
    }

    // ------------------------------
    // Getters & Setters (Encapsulation)
    // ------------------------------
    public String getTransactionId() {
        return transactionId; // Return the transaction ID
    }

    public K2557703_User getUser() {
        return user; // Return the user who borrowed the book
    }

    public K2557703_Book getBook() {
        return book; // Return the borrowed book
    }

    public LocalDate getBorrowDate() {
        return borrowDate; // Return the date the book was borrowed
    }

    public LocalDate getDueDate() {
        return dueDate; // Return the due date for return
    }

    public LocalDate getReturnDate() {
        return returnDate; // Return the return date (null if not yet returned)
    }

    public void setReturnDate(LocalDate returnDate) {
        this.returnDate = returnDate; // Set the return date
    }

    // ------------------------------
    // Method to check overdue
    // ------------------------------
    public boolean isOverdue() {
        if (returnDate == null) {
            // If still not returned, compare current date with due date
            return LocalDate.now().isAfter(dueDate); // Return true if overdue
        } else {
            // If returned, check if return date is later than due date
            return returnDate.isAfter(dueDate); // Return true if overdue
        }
    }

    // ------------------------------
    // Helpful print text
    // ------------------------------
    @Override
    public String toString() {
        return "BorrowTransaction: " + transactionId 
                + " | Book: " + book.getTitle() // Include book title
                + " | User: " + user.getName()  // Include user name
                + " | Due: " + dueDate; // Include due date
    }
}
