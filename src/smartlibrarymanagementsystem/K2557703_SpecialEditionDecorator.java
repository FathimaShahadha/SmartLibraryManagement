package smartlibrarymanagementsystem;

public class K2557703_SpecialEditionDecorator extends K2557703_BookDecorator {

    // Constructor to initialize the decorator with the given book
    public K2557703_SpecialEditionDecorator(K2557703_Book book) {
        super(book);  // Call the superclass constructor
    }

    // Method to add "[SPECIAL EDITION]" label to the book title
    @Override
    public String getDecoratedTitle() {
        return "[SPECIAL EDITION] " + book.getTitle();  // Prepend the label to the book's title
    }

    // Method to print the book details with the special edition label
    @Override
    public String toString() {
        return book.getBookId() + " - " + getDecoratedTitle() + " (" + book.getAvailabilityStatus() + ")"; 
        // Return the book's details, including the decorated title
    }
}
