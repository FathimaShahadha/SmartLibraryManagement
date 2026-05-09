package smartlibrarymanagementsystem;

// This class represents the "Borrowed" state of a book
public class K2557703_BorrowedState extends K2557703_BookState {

    @Override
    public void borrow(K2557703_Book book) {
        // Book is already borrowed, so it cannot be borrowed again
        System.out.println("The book is already borrowed and cannot be borrowed again until returned.");

        // Optionally, offer the user to reserve the book instead
        System.out.println("Would you like to reserve it instead? (Yes/No)");

        
    }

    @Override
    public void returnBook(K2557703_Book book) {
        // When the book is returned, change the state to Available and update the availability status
        book.setState(new K2557703_AvailableState());
        book.setAvailabilityStatus("Available");
    }

    @Override
    public void reserve(K2557703_Book book) {
        // When a user reserves a borrowed book, it goes to the Reserved state

        book.setState(new K2557703_ReservedState());
        book.setAvailabilityStatus("Reserved");
    }

    @Override
    public String getStateName() {
        // Return the name of the current state ("Borrowed")
        return "Borrowed";
    }
}
