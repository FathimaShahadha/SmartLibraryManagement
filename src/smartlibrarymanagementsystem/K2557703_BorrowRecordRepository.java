package smartlibrarymanagementsystem;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class K2557703_BorrowRecordRepository {

    // This will store all borrow records in a list
    private List<K2557703_BorrowRecord> borrowRecords;
    // simple counter to create small record IDs like R1, R2, R3
    public static int counter = 1;

    
    // Declare the 'records' collection as a Map to store borrow records by their transaction ID
    private Map<String, K2557703_BorrowRecord> records;

    // Constructor to initialize the Map and List
    public K2557703_BorrowRecordRepository() {
        this.records = new HashMap<>();  // Initialize the records Map
        this.borrowRecords = new ArrayList<>(); // Initialize the borrowRecords List
    }

    // Add a new borrow record to the list
    public void addRecord(K2557703_BorrowRecord borrowRecord) {
        borrowRecords.add(borrowRecord); // Add the borrow record to the list
        records.put(borrowRecord.getTransactionId(), borrowRecord); // Also add it to the records map by transaction ID
    }

    // Get all borrow records (you can modify this method to get active or completed records)
    public List<K2557703_BorrowRecord> getAllRecords() {
        return borrowRecords; // Return all borrow records
    }

    // Find an active borrow record by user and book
    public K2557703_BorrowRecord getActiveBorrowByUser(K2557703_User user, K2557703_Book book) {
        // Iterate over all borrow records
        for (K2557703_BorrowRecord record : borrowRecords) {
            // Check if the record matches the user, book, and is not returned yet
            if (record.getUser().equals(user) && record.getBook().equals(book) && record.getReturnDate() == null) {
                return record; // Return the active borrow record (not returned yet)
            }
        }
        return null; // No active borrow record found
    }
    
    // Find active borrow record by userId and bookId
    public K2557703_BorrowRecord getActiveRecord(String userId, String bookId) {
        // Iterate over all borrow records
        for (K2557703_BorrowRecord record : borrowRecords) {
            // Check if the record matches the userId, bookId, and is not returned yet
            if (record.getUser().getUserId().equals(userId)
                    && record.getBook().getBookId().equals(bookId)
                    && record.getReturnDate() == null) {
                return record; // Return the active borrow record
            }
        }
        return null; // No active borrow record found
    }
    
    // Method to remove a record by its transaction ID
    public void removeRecord(String transactionId) {
        // Fetch the record from the collection (Map)
        K2557703_BorrowRecord record = records.get(transactionId); // Assuming `records` is a Map

        if (record != null) {
            // If the record is found, remove it from the collection
            records.remove(transactionId); // Remove from the Map

            // Also remove from the borrowRecords list
            borrowRecords.remove(record); // Remove from the list

            System.out.println("Record with ID " + transactionId + " removed.");
        } else {
            // If the record is not found, print a message
            System.out.println("Record not found for transaction ID " + transactionId);
        }
    }
    
    
        public K2557703_BorrowRecord findByBookId(String bookId) {

    // Loop through all records stored in the Map
    for (K2557703_BorrowRecord record : records.values()) {

        // Check only active records (not returned)
        if (record.getBook().getBookId().equals(bookId) &&
            record.getReturnDate() == null) {

            return record;   // Found the active borrow record
        }
    }

    return null;   // No active record found
}


        
    
    
}
