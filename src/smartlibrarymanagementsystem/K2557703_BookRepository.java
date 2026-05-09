package smartlibrarymanagementsystem;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class K2557703_BookRepository {

    // This will store all books using the book ID as the key
    private Map<String, K2557703_Book> books;

    public K2557703_BookRepository() {
        books = new HashMap<>(); // Initialize the HashMap
    }

    // Add a new book to the repository
    public void addBook(K2557703_Book book) {
        if (books.containsKey(book.getBookId())) {
            System.out.println("Book with ID " + book.getBookId() + " already exists.");
        } else {
            books.put(book.getBookId(), book); // Store the book using its book ID
            System.out.println("Book added: " + book.getTitle());
        }
    }

    // Remove a book by ID
    public void removeBook(String bookId) {
        if (books.containsKey(bookId)) {
            books.remove(bookId); // Remove the book using its ID
            System.out.println("Book with ID " + bookId + " removed.");
        } else {
            System.out.println("No book found with ID: " + bookId);
        }
    }

    // Find a book by its ID
    public K2557703_Book findById(String bookId) {
        return books.get(bookId); // Return the book associated with this ID
    }
    
    // Get all books as a list
    public List<K2557703_Book> getAllBooks() {
        return new ArrayList<>(books.values());
    }

    // Search for books by title
    public List<K2557703_Book> searchByTitle(String title) {
        List<K2557703_Book> result = new ArrayList<>();
        
        for (K2557703_Book book : books.values()) {
            if (book.getTitle().toLowerCase().contains(title.toLowerCase())) {
                result.add(book);
            }
        }
        
        return result;
    }
}
