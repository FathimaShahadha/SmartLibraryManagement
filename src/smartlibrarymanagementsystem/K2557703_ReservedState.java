package smartlibrarymanagementsystem;

// Book is reserved
public class K2557703_ReservedState extends K2557703_BookState {

    // Method to handle borrowing the book while it's reserved
    @Override
    public void borrow(K2557703_Book book) {
        // If the book is reserved, it can be borrowed by the reserved user
        book.setState(new K2557703_BorrowedState());  // Change the state to Borrowed
        book.setAvailabilityStatus("Borrowed");     // Update the availability status to Borrowed
    }

    // Method to handle returning the book while it's reserved
    @Override
    public void returnBook(K2557703_Book book) {
        // If the book is returned while it's reserved, it stays in the reserved state
        book.setAvailabilityStatus("Reserved");  // Set the book status to Reserved
        book.setState(this);  // Keep the book in Reserved state
    }

    // Method to reserve the book, but it's already reserved, so do nothing
    @Override
    public void reserve(K2557703_Book book) {
        // The book is already reserved, so no action is needed
    }

    // Method to get the name of the current state (Reserved)
    @Override
    public String getStateName() {
        return "Reserved";  // Return "Reserved" as the state name
    }
}
