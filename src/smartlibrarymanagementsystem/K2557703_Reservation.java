package smartlibrarymanagementsystem;

import java.time.LocalDate;

// ------------------------------------------------------------
// This class is used to store ONE reservation made by a user.
// If a book is already borrowed, users can reserve it.
// When the book is returned, the user will be notified.
// ------------------------------------------------------------
public class K2557703_Reservation {

    // ------------------------------
    // Attributes (Encapsulation)
    // ------------------------------

    private String reservationId;   // unique ID for this reservation
    private K2557703_User user;     // the user who reserved the book
    private K2557703_Book book;     // the book that is being reserved
    private LocalDate reservationDate;  // when the reservation was made
    private boolean notified;       // true if user was notified when book became available

    // ------------------------------
    // Constructor
    // ------------------------------
    public K2557703_Reservation(String reservationId,
                                K2557703_User user,
                                K2557703_Book book,
                                LocalDate reservationDate) {

        // basic beginner-level assignments
        this.reservationId = reservationId;  // Assign unique reservation ID
        this.user = user;  // Assign the user who made the reservation
        this.book = book;  // Assign the book being reserved
        this.reservationDate = reservationDate;  // Set the reservation date
        this.notified = false;  // At first, the user is NOT notified about availability
    }

    // ------------------------------
    // Getters & Setters (Encapsulation)
    // ------------------------------

    public String getReservationId() {
        return reservationId;  // Return the reservation ID
    }

    public K2557703_User getUser() {
        return user;  // Return the user who made the reservation
    }

    public K2557703_Book getBook() {
        return book;  // Return the book being reserved
    }

    public LocalDate getReservationDate() {
        return reservationDate;  // Return the date when the reservation was made
    }

    public boolean isNotified() {
        return notified;  // Check if the user has been notified
    }

    public void setNotified(boolean notified) {
        this.notified = notified;  // Set the notification status for the user
    }

    // ------------------------------
    // Helpful printing message
    // ------------------------------
    @Override
    public String toString() {
        return "Reservation: " + reservationId +
               " | Book: " + book.getTitle() +  // Display book title
               " | User: " + user.getName() +  // Display user name
               " | Reserved on: " + reservationDate +  // Display reservation date
               " | Notified: " + notified;  // Show if the user has been notified
    }
}
