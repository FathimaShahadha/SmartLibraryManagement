package smartlibrarymanagementsystem;

public class K2557703_RecommendedBookDecorator extends K2557703_BookDecorator {

    // Constructor to decorate the book with the "Recommended" label
    public K2557703_RecommendedBookDecorator(K2557703_Book book) {
        super(book);  // Call the parent constructor to wrap the book
    }

    // Add "[RECOMMENDED]" to the book's title to indicate it's recommended
    @Override
    public String getDecoratedTitle() {
        return "[RECOMMENDED] " + book.getTitle();  // Prefix book title with "[RECOMMENDED]"
    }

    // Override toString to display decorated book information
    @Override
    public String toString() {
        return book.getBookId() + " - " + getDecoratedTitle() + " (" + book.getAvailabilityStatus() + ")";
        // Return book ID, decorated title, and availability status
    }
}
