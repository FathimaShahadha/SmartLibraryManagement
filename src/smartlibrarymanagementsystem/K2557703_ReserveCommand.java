package smartlibrarymanagementsystem;

public class K2557703_ReserveCommand implements K2557703_Command {
    private K2557703_LibraryService service;   // Reference to the LibraryService to perform operations
    private String userId;                     // The ID of the user who is reserving the book
    private String bookId;                     // The ID of the book being reserved
    private String reservationId;              // Store reservation ID to manage undo operation

    // Constructor that initializes the service, userId, and bookId
    public K2557703_ReserveCommand(K2557703_LibraryService service, String userId, String bookId) {
        this.service = service;
        this.userId = userId;
        this.bookId = bookId;
    }

    // Execute method that reserves the book
    @Override
    public void execute() {
        // Reserve the book and store the reservation ID
        reservationId = service.reserveBook(userId, bookId);  
        System.out.println("Book reserved successfully.");  // Confirmation message
    }

    // Undo method to cancel the reservation if needed
    @Override
    public void undo() {
        if (reservationId != null) {
            // Cancel the reservation using the reservation ID
            service.cancelReservation(reservationId);
            System.out.println("Undo successful: Reservation cancelled.");  // Confirmation message
        } else {
            // Handle the case when there is no reservation to undo
            System.out.println("Nothing to undo: No reservation found.");
        }
    }
}
