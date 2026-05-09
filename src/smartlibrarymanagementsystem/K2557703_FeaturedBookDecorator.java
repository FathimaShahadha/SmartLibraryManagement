package smartlibrarymanagementsystem;

public class K2557703_FeaturedBookDecorator extends K2557703_BookDecorator {

    // Constructor that wraps a book to decorate it as "Featured"
    public K2557703_FeaturedBookDecorator(K2557703_Book book) {
        super(book); // Call the parent constructor to initialize the book
    }

    // Method to add the "[FEATURED]" label to the book's title
    @Override
    public String getDecoratedTitle() {
        return "[FEATURED] " + book.getTitle(); // Add "[FEATURED]" prefix to the title
    }

    // Override toString to represent the book with the decorated title
    @Override
    public String toString() {
        return book.getBookId() + " - " + getDecoratedTitle() + " (" + book.getAvailabilityStatus() + ")"; 
        // Return a formatted string with book ID, decorated title, and availability status
    }
}
