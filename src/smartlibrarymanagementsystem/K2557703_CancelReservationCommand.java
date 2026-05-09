package smartlibrarymanagementsystem;

public class K2557703_CancelReservationCommand implements K2557703_Command {

    private K2557703_LibraryService service;  // Service to interact with the library system
    private String reservationId;  // Unique ID of the reservation to cancel
    private String bookId;  // Book ID to help with re-reservation if needed

    // Constructor to initialize the service, reservationId, and bookId
    public K2557703_CancelReservationCommand(K2557703_LibraryService service, String reservationId, String bookId) {
        this.service = service;
        this.reservationId = reservationId;
        this.bookId = bookId;
    }

    @Override
    public void execute() {
        // This method cancels the reservation by calling the service
        service.cancelReservation(reservationId);  // Cancel the reservation using the reservationId
        System.out.println("Reservation cancelled.");  // Inform the user that the reservation was cancelled
    }

    @Override
    public void undo() {
        // Undo the cancellation by re-reserving the book (if the reservationId exists)
        if (reservationId != null) {
            service.reserveBook(reservationId, bookId);  // Re-reserve the book using the reservationId
            System.out.println("Undo successful: Reservation restored.");  // Inform the user that the reservation was restored
        } else {
            // If no reservationId exists, there is nothing to undo
            System.out.println("Nothing to undo: No reservation found.");
        }
    }
}
