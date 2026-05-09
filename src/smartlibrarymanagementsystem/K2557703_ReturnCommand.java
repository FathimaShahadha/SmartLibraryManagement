package smartlibrarymanagementsystem;

public class K2557703_ReturnCommand implements K2557703_Command {

    private K2557703_LibraryService service;  // The service that handles library operations
    private String userId;  // ID of the user who is returning the book
    private String bookId;  // ID of the book being returned

    // Constructor to initialize the service, userId, and bookId
    public K2557703_ReturnCommand(K2557703_LibraryService service, String userId, String bookId) {
        this.service = service;
        this.userId = userId;
        this.bookId = bookId;
    }

    // Method to execute the return operation
    @Override
    public void execute() {
        service.returnBook(bookId);  // Call the service to return the book
        System.out.println("Book returned successfully.");  // Notify that the return was successful
    }

    // Method to undo the return operation (i.e., re-borrow the book)
    @Override
    public void undo() {
        // Call the service to borrow the book again (undo the return)
        service.borrowBook(userId, bookId);
        System.out.println("Undo successful: Book borrowed again.");  // Notify that the book has been borrowed again
    }
}
