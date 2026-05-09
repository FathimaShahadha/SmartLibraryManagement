package smartlibrarymanagementsystem;

// Simple decorator that wraps a book
// This class is used as a base class for adding optional features (decorations) to a book.
public abstract class K2557703_BookDecorator  {

    // A reference to the original book that is being decorated
    protected K2557703_Book book;

    // Constructor that initializes the decorator with a book to be decorated
    public K2557703_BookDecorator(K2557703_Book book) {
        this.book = book;
    }

    // Abstract method to get the decorated title

    public abstract String getDecoratedTitle();

    // Override toString to include the original book's string representation
    @Override
    public String toString() {
        return book.toString();  // Calls the original book's toString method
    }
}
