package smartlibrarymanagementsystem;

public class K2557703_BorrowCommand implements K2557703_Command {

    private K2557703_LibraryService service; // Library service for borrowing
    private String userId; // User ID who is borrowing the book
    private String bookId; // Book ID being borrowed

    // Constructor to initialize the borrow command
    public K2557703_BorrowCommand(K2557703_LibraryService service, String userId, String bookId) {
        this.service = service; // Assign library service
        this.userId = userId; // Assign user ID
        this.bookId = bookId; // Assign book ID
    }

    // Executes the borrow action
    @Override
    public void execute() {
        service.borrowBook(userId, bookId);  // Borrow the book
    }

    // Undoes the borrow action (return the book)
    @Override
    public void undo() {
        service.returnBook(bookId);  // Return the book
        System.out.println("Undo successful: Book returned."); // Confirmation message
    }
}

