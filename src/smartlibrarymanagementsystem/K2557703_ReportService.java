package smartlibrarymanagementsystem;

import java.util.*;
import java.time.LocalDate;

// Simple reports using repositories
public class K2557703_ReportService {

    private K2557703_BookRepository bookRepo;  // Repository for books
    private K2557703_UserRepository userRepo;  // Repository for users
    private K2557703_BorrowRecordRepository recordRepo;  // Repository for borrow records

    // Constructor to initialize the repositories
    public K2557703_ReportService(K2557703_BookRepository bookRepo,
                                  K2557703_UserRepository userRepo,
                                  K2557703_BorrowRecordRepository recordRepo) {
        this.bookRepo = bookRepo;  // Assign the book repository
        this.userRepo = userRepo;  // Assign the user repository
        this.recordRepo = recordRepo;  // Assign the borrow record repository
    }

    // Method to get the most borrowed books (simple frequency count)
    public List<String> mostBorrowedBooks(int topN) {
        Map<String, Integer> count = new HashMap<>();  // Map to store book borrow count
        // Iterate through all borrow records and count how many times each book was borrowed
        for (K2557703_BorrowRecord r : recordRepo.getAllRecords()) {
            String id = r.getBook().getBookId();
            count.put(id, count.getOrDefault(id, 0) + 1);  // Increment the borrow count for each book
        }
        
        // Sort the books by the most borrowed
        List<Map.Entry<String, Integer>> list = new ArrayList<>(count.entrySet());
        list.sort((a, b) -> b.getValue() - a.getValue());  // Sort by the count (in descending order)
        
        List<String> result = new ArrayList<>();  // List to store the top borrowed books
        for (int i = 0; i < Math.min(topN, list.size()); i++) {  // Get topN books
            String bookId = list.get(i).getKey();
            K2557703_Book book = bookRepo.findById(bookId);  // Fetch book details
            result.add(book.toString() + " | Borrowed: " + list.get(i).getValue());  // Add to result
        }
        return result;
    }

    // Method to get active borrowers (users who have borrowed books)
    public List<String> activeBorrowers() {
        List<String> result = new ArrayList<>();
        // Iterate through all users and check if they have borrowed books
        for (K2557703_User u : userRepo.getAllUsers()) {
            if (u.getBorrowedBooks().size() > 0) {  // If the user has borrowed books
                result.add(u.getUserId() + " - " + u.getName() + " | Borrowed: " + u.getBorrowedBooks().size());
            }
        }
        return result;  // Return the list of active borrowers
    }

    // Method to get overdue books (books that are overdue and not yet returned)
    public List<String> overdueBooks() {
        List<String> result = new ArrayList<>();
        // Iterate through all borrow records and find overdue books
        for (K2557703_BorrowRecord r : recordRepo.getAllRecords()) {
            if (r.isOverdue() && r.getReturnDate() == null) {  // If the book is overdue and not returned
                result.add(r.toString());  // Add the record to the result
            }
        }
        return result;  // Return the list of overdue books
    }
}
