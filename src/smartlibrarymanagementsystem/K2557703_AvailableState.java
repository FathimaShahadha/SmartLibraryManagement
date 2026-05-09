/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package smartlibrarymanagementsystem;

// This class represents the "Available" state of a book
public class K2557703_AvailableState extends K2557703_BookState {

    // This method handles the borrowing of the book
    @Override
    public void borrow(K2557703_Book book) {
        book.setState(new K2557703_BorrowedState());  // Change the book state to "Borrowed"
        book.setAvailabilityStatus("Borrowed");  // Update the availability status to "Borrowed"
    }

    // This method handles the return of the book
    // When the book is returned, it becomes available again
    @Override
    public void returnBook(K2557703_Book book) {
        book.setAvailabilityStatus("Available");  // Set the availability status to "Available"
        book.setState(this);  // Keep the state as "Available"
    }

    // This method handles the reservation of the book
    // When the book is reserved, its state changes to "Reserved" and availability status is updated
    @Override
    public void reserve(K2557703_Book book) {
        book.setState(new K2557703_ReservedState());  // Change the book state to "Reserved"
        book.setAvailabilityStatus("Reserved");  // Update the availability status to "Reserved"
    }

    // This method returns the name of the state (in this case, "Available")
    @Override
    public String getStateName() {
        return "Available";  // Return the name of the current state
    }
}
